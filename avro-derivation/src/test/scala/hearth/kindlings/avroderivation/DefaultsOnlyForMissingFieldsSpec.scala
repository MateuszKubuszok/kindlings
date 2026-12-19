package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.SchemaBuilder
import org.apache.avro.generic.GenericData
import org.apache.avro.util.Utf8

final case class DmItem(qty: Int)
final case class DmEvent(id: String, count: Int = 7, item: DmItem = DmItem(1))

object DmStrict {
  implicit val config: AvroConfig = AvroConfig.default.withDefaultsOnlyForMissingFields
  val decoder: AvroDecoder[DmEvent] = AvroDecoder.derived[DmEvent]
}
object DmLenient {
  implicit val config: AvroConfig = AvroConfig.default
  val decoder: AvroDecoder[DmEvent] = AvroDecoder.derived[DmEvent]
}

/** `withDefaultsOnlyForMissingFields`: a field's Scala default is used only when the record has no such field, not when
  * its value cannot be decoded (kubuszok/kindlings#433).
  */
final class DefaultsOnlyForMissingFieldsSpec extends MacroSuite {

  private def record(count: Any, qty: Any): GenericData.Record = {
    val schema = DmLenient.decoder.schema
    val item = new GenericData.Record(schema.getField("item").schema)
    item.put("qty", qty)
    val event = new GenericData.Record(schema)
    event.put("id", new Utf8("e1"))
    event.put("count", count)
    event.put("item", item)
    event
  }

  test("by default (as avro4s) an undecodable value decodes to the default") {
    DmLenient.decoder.decode(record(new Utf8("oops"), 5)) ==> DmEvent("e1", 7, DmItem(5))
    DmLenient.decoder.decode(record(3, new Utf8("oops"))) ==> DmEvent("e1", 3, DmItem(1))
  }

  test("withDefaultsOnlyForMissingFields: an undecodable value fails, naming the field") {
    val count = intercept[AvroFieldDecodingException](DmStrict.decoder.decode(record(null, 5)))
    count.getMessage ==> "DmEvent.count: Cannot decode null as INT"
    val nested = intercept[AvroFieldDecodingException](DmStrict.decoder.decode(record(3, new Utf8("oops"))))
    nested.path ==> "DmEvent.item.qty"
  }

  test("withDefaultsOnlyForMissingFields: a missing field still decodes to the default") {
    val old = SchemaBuilder.record("DmEvent").fields().requiredString("id").endRecord()
    val event = new GenericData.Record(old)
    event.put("id", new Utf8("e1"))
    DmStrict.decoder.decode(event) ==> DmEvent("e1", 7, DmItem(1))
  }

  test("the setting survives copy, and is part of equality") {
    assert(AvroConfig.default.withDefaultsOnlyForMissingFields.withNamespace("x").defaultsOnlyForMissingFields)
    assert(AvroConfig.default.withDefaultsOnlyForMissingFields != AvroConfig.default)
    AvroConfig.default.withDefaultsOnlyForMissingFields.hashCode ==>
      AvroConfig.default.withDefaultsOnlyForMissingFields.hashCode
    assert(AvroConfig.default.withDefaultsOnlyForMissingFields.toString.endsWith(",defaultsOnlyForMissingFields=true)"))
    val both = AvroConfig.default.withRoundingMode(java.math.RoundingMode.HALF_UP).withDefaultsOnlyForMissingFields
    assert(both.toString.endsWith(",roundingMode=HALF_UP,defaultsOnlyForMissingFields=true)"), both.toString)
    assert(!AvroConfig.default.toString.contains("defaultsOnlyForMissingFields"))
  }
}
