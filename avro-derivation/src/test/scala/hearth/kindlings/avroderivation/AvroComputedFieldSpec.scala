package hearth.kindlings.avroderivation

import hearth.MacroSuite
import hearth.kindlings.avroderivation.annotations.{avroAlias, avroDefault, avroDoc, avroField, avroProp, fieldName}
import org.apache.avro.Schema
import org.apache.avro.generic.GenericData
import org.apache.avro.util.Utf8

final case class CfItem(len: Int)

final case class CfOrder(id: String, qty: Int, unitPrice: Int) {
  @avroField def total: Int = qty * unitPrice
  @avroField @fieldName("label") @avroDoc("the label") @avroProp("k", "v") @avroAlias("lbl")
  def describe: String = s"$id x$qty"
  @avroField val maybe: Option[Int] = if (qty > 0) Some(qty) else None
  @avroField @avroDefault("0") lazy val doubled: Long = qty.toLong * 2
  @avroField def item: CfItem = CfItem(id.length)
  def notAField: Int = 1
}

final case class CfValAnnotations(a: Int) {
  @avroField @fieldName("renamed") @avroDoc("a val") val b: Int = a + 1
}

final case class CfEmpty() {
  @avroField def answer: Int = 42
}

final case class CfGeneric[A](value: A) {
  @avroField def values: List[A] = List(value, value)
}

final case class CfSnake(firstName: String) {
  @avroField def fullName: String = firstName + "!"
}

final case class CfPrivate(a: Int) {
  @avroField private def secret: Int = a + 1
}
object CfPrivate {
  val encoder: AvroEncoder[CfPrivate] = AvroEncoder.derived[CfPrivate]
}

final case class CfWithParams(a: Int) {
  @avroField def plus(x: Int): Int = a + x
}
final case class CfWithTypeParams(a: Int) {
  @avroField def poly[T]: Int = a
}
final case class CfReturningUnit(a: Int) {
  @avroField val nothing: Unit = ()
}
final case class CfClash(a: Int) {
  @avroField @fieldName("a") def b: Int = a
}

/** `@avroField`: computed, encode-only fields (kubuszok/kindlings#431). */
final class AvroComputedFieldSpec extends MacroSuite {

  private val order = CfOrder("o1", 3, 5)

  test("the schema gets the computed fields after the constructor fields, in declaration order") {
    val schema = AvroSchemaFor.schemaOf[CfOrder]
    val names = schema.getFields.toArray.toList.map(_.asInstanceOf[Schema.Field].name)
    names ==> List("id", "qty", "unitPrice", "total", "label", "maybe", "doubled", "item")
    schema.getField("total").schema.getType ==> Schema.Type.INT
    val label = schema.getField("label")
    label.doc ==> "the label"
    label.getProp("k") ==> "v"
    label.aliases.contains("lbl") ==> true
    schema.getField("maybe").schema.getType ==> Schema.Type.UNION
    schema.getField("doubled").defaultVal() ==> 0L
    schema.getField("item").schema.getName ==> "CfItem"
  }

  test("the encoder writes the computed values") {
    val record = AvroEncoder.encode(order).asInstanceOf[GenericData.Record]
    record.get("total") ==> 15
    record.get("label") ==> "o1 x3"
    record.get("maybe") ==> 3
    record.get("doubled") ==> 6L
    record.get("item").asInstanceOf[GenericData.Record].get("len") ==> 2
  }

  test("the decoder ignores the computed fields, and a round trip through bytes works") {
    val encoder = AvroEncoder.derived[CfOrder]
    val decoder = AvroDecoder.derived[CfOrder]
    encoder.schema ==> decoder.schema
    decoder.decode(encoder.encode(order)) ==> order
    val bytes = AvroIO.toBinary(order)(encoder)
    AvroIO.fromBinary[CfOrder](bytes)(decoder) ==> order
  }

  test("a decoder reads a record without the computed fields") {
    val decoder = AvroDecoder.derived[CfOrder]
    val old = org.apache.avro.SchemaBuilder
      .record("CfOrder")
      .fields()
      .requiredString("id")
      .requiredInt("qty")
      .requiredInt("unitPrice")
      .endRecord()
    val record = new GenericData.Record(old)
    record.put("id", new Utf8("o1"))
    record.put("qty", 3)
    record.put("unitPrice", 5)
    decoder.decode(record) ==> order
  }

  test("@fieldName and @avroDoc on a computed val") {
    val field = AvroSchemaFor.schemaOf[CfValAnnotations].getField("renamed")
    assert(field != null)
    field.doc ==> "a val"
  }

  test("a case class with only computed fields") {
    val encoder = AvroEncoder.derived[CfEmpty]
    encoder.schema.getFields.size ==> 1
    encoder.encode(CfEmpty()).asInstanceOf[GenericData.Record].get("answer") ==> 42
    AvroDecoder.derived[CfEmpty].decode(encoder.encode(CfEmpty())) ==> CfEmpty()
  }

  test("a generic case class's computed field uses the type argument") {
    val encoder = AvroEncoder.derived[CfGeneric[String]]
    encoder.schema.getField("values").schema.getElementType.getType ==> Schema.Type.STRING
    val record = encoder.encode(CfGeneric("a")).asInstanceOf[GenericData.Record]
    record.get("values").asInstanceOf[java.util.Collection[?]].size ==> 2
  }

  test("the computed field's name goes through transformFieldNames") {
    implicit val config: AvroConfig = AvroConfig.default.withSnakeCaseFieldNames
    val encoder = AvroEncoder.derived[CfSnake]
    encoder.encode(CfSnake("x")).asInstanceOf[GenericData.Record].get("full_name") ==> "x!"
  }

  test("a private computed field is read where it is accessible (the companion)") {
    CfPrivate.encoder.encode(CfPrivate(1)).asInstanceOf[GenericData.Record].get("secret") ==> 2
  }

  test("a private computed field, derived where it is not accessible: a clear error") {
    compileErrors(
      """
      hearth.kindlings.avroderivation.AvroEncoder.derived[hearth.kindlings.avroderivation.CfPrivate]
      """
    ).check(
      "computed field `secret` of hearth.kindlings.avroderivation.CfPrivate is private",
      "Derive the instance inside hearth.kindlings.avroderivation.CfPrivate or its companion object"
    )
  }

  test("@avroField on a member with parameters, type parameters or a Unit result, or with a field's name: errors") {
    compileErrors(
      """
      hearth.kindlings.avroderivation.AvroSchemaFor.schemaOf[hearth.kindlings.avroderivation.CfWithParams]
      """
    ).check("@avroField `plus` of", "has parameters")
    compileErrors(
      """
      hearth.kindlings.avroderivation.AvroSchemaFor.schemaOf[hearth.kindlings.avroderivation.CfWithTypeParams]
      """
    ).check("@avroField `poly` of", "has type parameters")
    compileErrors(
      """
      hearth.kindlings.avroderivation.AvroEncoder.derived[hearth.kindlings.avroderivation.CfReturningUnit]
      """
    ).check("@avroField `nothing` of", "returns Unit")
    compileErrors(
      """
      hearth.kindlings.avroderivation.AvroDecoder.derived[hearth.kindlings.avroderivation.CfClash]
      """
    ).check("@avroField `a` of", "has the name of a constructor field")
  }
}
