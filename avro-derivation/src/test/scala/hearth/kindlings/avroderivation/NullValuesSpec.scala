package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.AvroTypeException
import org.apache.avro.generic.GenericData

sealed trait NvColor
object NvColor {
  case object Red extends NvColor
  case object Green extends NvColor
}
final case class NvOrder(id: String, color: NvColor)
final case class NvUuid(id: java.util.UUID)
final case class NvInstant(at: java.time.Instant)
final case class NvLiteral(zero: 0)

/** A field whose value is `null` (or absent from the record's schema) is rejected with an `AvroTypeException`, as a
  * `null` `String` is - not a `NullPointerException`, nor a silent default such as 0 for a timestamp
  * (kubuszok/kindlings#434).
  */
final class NullValuesSpec extends MacroSuite {

  implicit private val config: AvroConfig = AvroConfig.default

  private def recordOf[A](decoder: AvroDecoder[A])(fields: (String, Any)*): GenericData.Record = {
    val record = new GenericData.Record(decoder.schema)
    fields.foreach { case (name, value) => record.put(name, value) }
    record
  }

  private def rejects[A](decoder: AvroDecoder[A], record: GenericData.Record, avroType: String): Unit = {
    val error = intercept[AvroTypeException](decoder.decode(record))
    assert(error.getMessage.contains(s"Cannot decode null as $avroType"), error.getMessage)
  }

  test("an enum-like sealed trait field: null and absent") {
    val decoder = AvroDecoder.derived[NvOrder]
    rejects(decoder, recordOf(decoder)("id" -> "o-1", "color" -> null), "ENUM")
    val noColor = org.apache.avro.SchemaBuilder.record("NvOrder").fields().requiredString("id").endRecord()
    val absent = new GenericData.Record(noColor)
    absent.put("id", "o-1")
    rejects(decoder, absent, "ENUM")
  }

  test("a UUID field") {
    val decoder = AvroDecoder.derived[NvUuid]
    rejects(decoder, recordOf(decoder)("id" -> null), "STRING (UUID)")
  }

  test("a timestamp field is not decoded as the epoch") {
    val decoder = AvroDecoder.derived[NvInstant]
    rejects(decoder, recordOf(decoder)("at" -> null), "LONG")
  }

  test("a literal 0 field is not decoded from null") {
    val decoder = AvroDecoder.derived[NvLiteral]
    rejects(decoder, recordOf(decoder)("zero" -> null), "INT")
  }
}
