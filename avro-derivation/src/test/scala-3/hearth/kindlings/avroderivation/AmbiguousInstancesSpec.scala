package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.Schema

/** A field type with a user's encoder and a user's decoder: both are an `AvroSchemaFor` (kubuszok/kindlings#435). */
object SeparateCodecs {
  final case class Tag(value: String)
  final case class Event(tag: Tag, n: Int)

  given AvroEncoder[Tag] = new AvroEncoder[Tag] {
    val schema: Schema = Schema.create(Schema.Type.STRING)
    def encode(a: Tag): Any = a.value
  }
  given AvroDecoder[Tag] = new AvroDecoder[Tag] {
    val schema: Schema = Schema.create(Schema.Type.STRING)
    def decode(v: Any): Tag = Tag(v.toString)
  }

  val encoder: AvroEncoder[Event] = AvroEncoder.derived[Event]
  val decoder: AvroDecoder[Event] = AvroDecoder.derived[Event]
  val schema: Schema = AvroSchemaFor.derived[Event].schema
}

/** Scala 3 only: on Scala 2 the compiler itself reports an ambiguous implicit found by a macro's search (even a silent
  * one) as "ambiguous implicit values", which fails the compilation before the derivation can, and which `compileErrors`
  * cannot capture.
  */
final class AmbiguousInstancesSpec extends MacroSuite {

  test("two user instances for a field fail the derivation instead of deriving the field (#435)") {
    compileErrors(
      """
      case class AmbTag(value: String)
      case class AmbEvent(tag: AmbTag)
      implicit val enc1: hearth.kindlings.avroderivation.AvroEncoder[AmbTag] =
        new hearth.kindlings.avroderivation.AvroEncoder[AmbTag] {
          val schema: org.apache.avro.Schema = org.apache.avro.Schema.create(org.apache.avro.Schema.Type.STRING)
          def encode(a: AmbTag): Any = a.value
        }
      implicit val enc2: hearth.kindlings.avroderivation.AvroEncoder[AmbTag] = enc1
      hearth.kindlings.avroderivation.AvroEncoder.derived[AmbEvent]
      """
    ).check(
      "is ambiguous",
      "Leave a single instance in scope"
    )
  }

  test("a user's encoder and decoder of a field give its schema, so the value round-trips (#435)") {
    import SeparateCodecs.*
    val fieldSchema = """{"name":"tag","type":"string"}"""
    assert(encoder.schema.toString.contains(fieldSchema), encoder.schema.toString)
    assert(decoder.schema.toString.contains(fieldSchema), decoder.schema.toString)
    assert(schema.toString.contains(fieldSchema), schema.toString)
    AvroIO.fromBinary[Event](AvroIO.toBinary(Event(Tag("a"), 1))(using encoder))(using decoder) ==> Event(Tag("a"), 1)
  }
}
