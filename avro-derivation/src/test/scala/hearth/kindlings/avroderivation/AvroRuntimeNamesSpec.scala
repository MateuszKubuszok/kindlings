package hearth.kindlings.avroderivation

import hearth.MacroSuite
import hearth.kindlings.avroderivation.annotations.{avroDoc, avroName}
import org.apache.avro.Schema
import org.apache.avro.generic.{GenericDatumReader, GenericDatumWriter, GenericRecord}
import org.apache.avro.io.{DecoderFactory, EncoderFactory}

import java.io.ByteArrayOutputStream

final case class RnPayload(customer: String)
final case class RnEnvelope[P](source: String, payload: P)
@avroDoc("a tree") final case class RnTree(value: Int, children: List[RnTree])
final case class RnHolder(inner: Option[RnInner], other: RnInner)
final case class RnInner(n: Int)
@avroName("Fixed") final case class RnAnnotated(n: Int)
final case class RnWithAnnotatedChild(child: RnAnnotated)

sealed trait RnShape
object RnShape {
  final case class Circle(radius: Int) extends RnShape
  final case class Square(side: Int) extends RnShape
  case object Empty extends RnShape
}
final case class RnDrawing(shapes: List[RnShape])

sealed trait RnColor
object RnColor {
  case object Red extends RnColor
  case object Green extends RnColor
}

case object RnSingleton

/** The configs are vals of the module being compiled, so (as in most user code) the macros read them at runtime. */
object RnConfigs {
  val orders: AvroConfig =
    AvroConfig.default.withNamespace("app.orders").withRecordName("orders_message").withRecordDoc("orders table")
  val refunds: AvroConfig = AvroConfig.default.withNamespace("app.refunds").withRecordName("refunds_message")
  val upper: AvroConfig = AvroConfig.default.withTransformTypeNames(_.toUpperCase)
  val renamedTree: AvroConfig = AvroConfig.default.withRecordName("Node").withRecordDoc("a renamed tree")
}
object RnOrders {
  implicit val config: AvroConfig = RnConfigs.orders
  val encoder: AvroEncoder[RnEnvelope[RnPayload]] = AvroEncoder.derived[RnEnvelope[RnPayload]]
  val decoder: AvroDecoder[RnEnvelope[RnPayload]] = AvroDecoder.derived[RnEnvelope[RnPayload]]
  val schemaFor: AvroSchemaFor[RnEnvelope[RnPayload]] = AvroSchemaFor.derived[RnEnvelope[RnPayload]]
  val singleton: Schema = AvroSchemaFor.schemaOf[RnSingleton.type]
}
object RnRefunds {
  implicit val config: AvroConfig = RnConfigs.refunds
  val encoder: AvroEncoder[RnEnvelope[RnPayload]] = AvroEncoder.derived[RnEnvelope[RnPayload]]
  val inner: Schema = AvroSchemaFor.schemaOf[RnInner]
  val annotated: Schema = AvroSchemaFor.schemaOf[RnAnnotated]
  val withAnnotatedChild: Schema = AvroSchemaFor.schemaOf[RnWithAnnotatedChild]
  val holderEncoder: AvroEncoder[RnHolder] = AvroEncoder.derived[RnHolder]
  val holderDecoder: AvroDecoder[RnHolder] = AvroDecoder.derived[RnHolder]
  val innerEncoder: AvroEncoder[RnInner] = AvroEncoder.derived[RnInner]
  val shapes: Schema = AvroSchemaFor.schemaOf[RnShape]
  val color: Schema = AvroSchemaFor.schemaOf[RnColor]
  val singleton: Schema = AvroSchemaFor.schemaOf[RnSingleton.type]
}
object RnTrees {
  implicit val config: AvroConfig = RnConfigs.renamedTree
  val encoder: AvroEncoder[RnTree] = AvroEncoder.derived[RnTree]
  val decoder: AvroDecoder[RnTree] = AvroDecoder.derived[RnTree]
  val schemaFor: AvroSchemaFor[RnTree] = AvroSchemaFor.derived[RnTree]
}
object RnUpper {
  implicit val config: AvroConfig = RnConfigs.upper
  val encoder: AvroEncoder[RnDrawing] = AvroEncoder.derived[RnDrawing]
  val decoder: AvroDecoder[RnDrawing] = AvroDecoder.derived[RnDrawing]
  val color: Schema = AvroSchemaFor.schemaOf[RnColor]
  val annotated: Schema = AvroSchemaFor.schemaOf[RnAnnotated]
}
object RnUpperRenamed {
  implicit val config: AvroConfig = RnConfigs.upper.withRecordName("inner")
  val inner: Schema = AvroSchemaFor.schemaOf[RnInner]
}

/** A config made only of library calls on constants, which the macros can evaluate at compile time. */
object RnSnakeTypes {
  implicit val config: AvroConfig = AvroConfig.default.withTransformTypeNames(AvroConfig.snakeCase)
  val encoder: AvroEncoder[RnShape] = AvroEncoder.derived[RnShape]
  val decoder: AvroDecoder[RnShape] = AvroDecoder.derived[RnShape]
}
object RnLiteral {
  implicit val config: AvroConfig = AvroConfig.default.withRecordName("literal").withRecordDoc("doc")
  val schema: Schema = AvroSchemaFor.schemaOf[RnTree]
}

/** `AvroConfig.withRecordName` / `withRecordDoc` / `withTransformTypeNames` (kubuszok/kindlings#431). */
final class AvroRuntimeNamesSpec extends MacroSuite {

  private def writeInUnion(schema: Schema, value: Any): Array[Byte] = {
    val union = Schema.createUnion(Schema.create(Schema.Type.NULL), schema)
    val out = new ByteArrayOutputStream
    val encoder = EncoderFactory.get.binaryEncoder(out, null)
    new GenericDatumWriter[Any](union).write(value, encoder)
    encoder.flush()
    out.toByteArray
  }

  private def readInUnion(schema: Schema, bytes: Array[Byte]): Any = {
    val union = Schema.createUnion(Schema.create(Schema.Type.NULL), schema)
    new GenericDatumReader[Any](union).read(null, DecoderFactory.get.binaryDecoder(bytes, null))
  }

  test("a generic envelope reused under two names chosen at runtime (the issue's use case)") {
    RnOrders.encoder.schema.getFullName ==> "app.orders.orders_message"
    RnOrders.encoder.schema.getDoc ==> "orders table"
    RnRefunds.encoder.schema.getFullName ==> "app.refunds.refunds_message"
    RnRefunds.encoder.schema.getDoc ==> null
    // the nested record keeps its name
    RnOrders.encoder.schema.getField("payload").schema.getFullName ==> "app.orders.RnPayload"
  }

  test("the encoded records carry the renamed schema, so they resolve inside a union of it") {
    val value = RnEnvelope("web", RnPayload("c1"))
    val record = RnOrders.encoder.encode(value).asInstanceOf[GenericRecord]
    record.getSchema ==> RnOrders.encoder.schema
    RnOrders.decoder.schema ==> RnOrders.encoder.schema
    val bytes = writeInUnion(RnOrders.encoder.schema, record)
    RnOrders.decoder.decode(readInUnion(RnOrders.decoder.schema, bytes)) ==> value
    AvroIO.fromBinary(AvroIO.toBinary(value)(RnOrders.encoder))(RnOrders.decoder) ==> value
  }

  test("AvroSchemaFor.derived and schemaOf rename the root record") {
    RnOrders.schemaFor.schema.getFullName ==> "app.orders.orders_message"
    RnRefunds.inner.getFullName ==> "app.refunds.refunds_message"
    RnLiteral.schema.getName ==> "literal"
    RnLiteral.schema.getDoc ==> "doc"
  }

  test("a recursive root: its references to itself use the new name") {
    val schema = RnTrees.encoder.schema
    schema.getName ==> "Node"
    schema.getDoc ==> "a renamed tree"
    schema.getField("children").schema.getElementType ==> schema
    val tree = RnTree(1, List(RnTree(2, Nil), RnTree(3, List(RnTree(4, Nil)))))
    val record = RnTrees.encoder.encode(tree).asInstanceOf[GenericRecord]
    val child = record.get("children").asInstanceOf[java.util.List[?]].get(0).asInstanceOf[GenericRecord]
    child.getSchema.getName ==> "Node"
    RnTrees.decoder.decode(readInUnion(RnTrees.decoder.schema, writeInUnion(schema, record))) ==> tree
    RnTrees.schemaFor.schema ==> schema
  }

  test("only the instance's own type is renamed, not the same type nested in another derived instance") {
    val schema = RnRefunds.holderEncoder.schema
    schema.getName ==> "refunds_message"
    schema.getField("other").schema.getName ==> "RnInner"
    schema.getField("inner").schema.getTypes.get(1).getName ==> "RnInner"
    val value = RnHolder(Some(RnInner(1)), RnInner(2))
    RnRefunds.holderDecoder.decode(RnRefunds.holderEncoder.encode(value)) ==> value
    RnRefunds.innerEncoder.schema.getName ==> "refunds_message"
  }

  test("withRecordName replaces @avroName of the root, not of nested types") {
    RnRefunds.annotated.getName ==> "refunds_message"
    AvroSchemaFor.schemaOf[RnAnnotated].getName ==> "Fixed"
    RnRefunds.withAnnotatedChild.getField("child").schema.getName ==> "Fixed"
  }

  test("a sealed trait root (a union) is not renamed; an enum root and a case object root are") {
    RnRefunds.shapes.getType ==> Schema.Type.UNION
    RnRefunds.shapes.getTypes.toArray.toList.map(_.asInstanceOf[Schema].getName).sorted ==>
      List("Circle", "Empty", "Square")
    RnRefunds.color.getName ==> "refunds_message"
    RnRefunds.singleton.getName ==> "refunds_message"
    RnOrders.singleton.getDoc ==> "orders table"
  }

  test("withTransformTypeNames: records, enums and the subtypes of a sealed trait, encoded and decoded by name") {
    RnUpper.encoder.schema.getName ==> "RNDRAWING"
    val shapes = RnUpper.encoder.schema.getField("shapes").schema.getElementType
    shapes.getTypes.toArray.toList.map(_.asInstanceOf[Schema].getName).sorted ==> List("CIRCLE", "EMPTY", "SQUARE")
    RnUpper.color.getName ==> "RNCOLOR"
    val drawing = RnDrawing(List(RnShape.Circle(1), RnShape.Square(2), RnShape.Empty))
    RnUpper.decoder.decode(RnUpper.encoder.encode(drawing)) ==> drawing
    AvroIO.fromBinary(AvroIO.toBinary(drawing)(RnUpper.encoder))(RnUpper.decoder) ==> drawing
    // @avroName and withRecordName are used as they are
    RnUpper.annotated.getName ==> "Fixed"
    RnUpperRenamed.inner.getName ==> "inner"
  }

  test("withTransformTypeNames with a config the macro can evaluate: a sealed trait decodes by the transformed names") {
    val square: RnShape = RnShape.Square(3)
    RnSnakeTypes.encoder.encode(square).asInstanceOf[GenericRecord].getSchema.getName ==> "square"
    RnSnakeTypes.decoder.decode(RnSnakeTypes.encoder.encode(square)) ==> square
  }

  test("the settings survive copy, and are part of equality, hashCode and toString") {
    val config = AvroConfig.default.withRecordName("n").withRecordDoc("d").withNamespace("x")
    config.recordName ==> Some("n")
    config.recordDoc ==> Some("d")
    AvroConfig.default.recordName ==> None
    assert(config != AvroConfig.default.withNamespace("x"))
    config.hashCode ==> AvroConfig.default.withRecordName("n").withRecordDoc("d").withNamespace("x").hashCode
    assert(config.toString.endsWith(",recordName=n,recordDoc=d)"), config.toString)
    val f: String => String = _.toUpperCase
    val transformed = AvroConfig.default.withTransformTypeNames(f).withSnakeCaseFieldNames
    assert(transformed.transformTypeNames eq f)
    assert(transformed == AvroConfig.default.withTransformTypeNames(f).withSnakeCaseFieldNames)
    AvroConfig.default.transformTypeNames("Name") ==> "Name"
    assert(!AvroConfig.default.toString.contains("recordName"))
  }
}
