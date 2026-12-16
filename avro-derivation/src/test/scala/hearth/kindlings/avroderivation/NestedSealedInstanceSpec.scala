package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.{Schema, SchemaBuilder}
import org.apache.avro.generic.{GenericData, GenericRecord}

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val codec: AvroEncoder[NsCustom] with AvroDecoder[NsCustom] with AvroSchemaFor[NsCustom] =
    new AvroEncoder[NsCustom] with AvroDecoder[NsCustom] with AvroSchemaFor[NsCustom] {
      val schema: Schema = SchemaBuilder.record("NsCustom").fields().requiredInt("code").endRecord()
      def encode(value: NsCustom): Any = {
        val record = new GenericData.Record(schema)
        record.put("code", value match { case NsCustomA(a) => a; case NsCustomB => 0 })
        record
      }
      def decode(value: Any): NsCustom = value.asInstanceOf[GenericRecord].get("code").asInstanceOf[Int] match {
        case 0 => NsCustomB
        case a => NsCustomA(a)
      }
    }
}

// a nested sealed class which is not abstract: `new NsClass(1)` is none of its subtypes
sealed trait NsWithClass
sealed class NsClass(val n: Int) extends NsWithClass
final case class NsClassChild(k: Int) extends NsClass(k)

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  private val schema = AvroSchemaFor.derived[NsRoot].schema
  private val encoder = AvroEncoder.derived[NsRoot]
  private val decoder = AvroDecoder.derived[NsRoot]

  test("the schema is a union with the schema of the nested sealed trait's own instance") {
    schema.getTypes.toArray.toList.map(_.toString.contains("\"name\":\"code\"")) ==> List(true, false)
  }

  test("a nested sealed trait is written and read with its own instance") {
    encoder.encode(NsCustomA(1)).toString ==> """{"code": 1}"""
    decoder.decode(encoder.encode(NsCustomA(1))) ==> NsCustomA(1)
    decoder.decode(encoder.encode(NsCustomB)) ==> NsCustomB
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("AvroEncoder.derived[NsWithClass]").check(
      "hearth.kindlings.avroderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }
}
