package hearth.kindlings.avroderivation

import hearth.MacroSuite
import hearth.kindlings.avroderivation.annotations.{avroNamespace, avroProp}
import org.apache.avro.{Schema, SchemaBuilder}
import org.apache.avro.generic.{GenericData, GenericRecord}

import scala.collection.immutable.ListMap

// kubuszok/kindlings#432
final case class RiTags(tags: Map[String, String])
final case class RiSpacedTags(@avroNamespace("other.ns") tags: Map[String, String])

// kubuszok/kindlings#439 (5): a user generic instance completed with a derived dependency
final case class RiPageItem(x: Int)
final case class RiPage[A](items: List[A])
object RiPage {
  implicit def pageEncoder[A](implicit e: AvroEncoder[A]): AvroEncoder[RiPage[A]] = new AvroEncoder[RiPage[A]] {
    val schema: Schema = Schema.createArray(e.schema)
    def encode(p: RiPage[A]): Any = {
      val items = new java.util.ArrayList[Any]
      p.items.foreach(item => items.add(e.encode(item)))
      items
    }
  }
}
final case class RiPageHolder(p: RiPage[RiPageItem])

// kubuszok/kindlings#436
final case class RiItem(a: String, b: String)
object RiItem {
  implicit val schemaFor: AvroSchemaFor[RiItem] = new AvroSchemaFor[RiItem] {
    val schema: Schema =
      SchemaBuilder.record("RiItemV2").namespace("demo").fields().requiredString("b").requiredString("a").endRecord()
  }
}
final case class RiOrder(item: RiItem)
final case class RiMaybeOrder(item: Option[RiItem])
final case class RiItems(items: List[RiItem])

// kubuszok/kindlings#430
@avroProp("adjust-to-utc", "true") final case class RiUtcInstant(value: java.time.Instant) extends AnyVal
final case class RiEvent(at: RiUtcInstant)
@avroProp("x", "y") final case class RiWrappedRecord(value: RiPlain) extends AnyVal
final case class RiPlain(a: Int)

@avroProp("k", "list") final case class RiTagList(value: List[Int]) extends AnyVal
@avroProp("k", "map") final case class RiTagMap(value: Map[String, Int]) extends AnyVal
final case class RiTagged(list: RiTagList, map: RiTagMap)

final case class RiPart(a: String, b: String)
object RiPart {
  implicit val schemaFor: AvroSchemaFor[RiPart] = new AvroSchemaFor[RiPart] {
    val schema: Schema = SchemaBuilder.record("RiPartV2").fields().requiredString("a").endRecord()
  }
}
final case class RiWithPart(part: RiPart)
final case class RiAliased(a: String)
object RiAliased {
  implicit val schemaFor: AvroSchemaFor[RiAliased] = new AvroSchemaFor[RiAliased] {
    val schema: Schema =
      SchemaBuilder
        .record("RiAliasedV2")
        .fields()
        .name("renamed")
        .aliases("a")
        .`type`()
        .stringType()
        .noDefault()
        .endRecord()
  }
}
final case class RiWithAliased(aliased: RiAliased)

// kubuszok/kindlings#429
final case class RiStamped(at: java.time.Instant)
final case class RiStampedNested(
    maybe: Option[java.time.Instant],
    list: List[java.time.Instant],
    map: Map[String, java.time.Instant]
)

object RiMicros {
  implicit val config: AvroConfig = AvroConfig.default.withInstantPrecision(TimestampPrecision.Micros)
  val decoder: AvroDecoder[RiStamped] = AvroDecoder.derived[RiStamped]
  val nestedDecoder: AvroDecoder[RiStampedNested] = AvroDecoder.derived[RiStampedNested]
}

// kubuszok/kindlings#434
final case class RiStreet(name: String)
final case class RiAddress(street: RiStreet)
final case class RiCustomer(id: String, address: RiAddress)

final class AvroReportedIssuesSpec extends MacroSuite {

  implicit private val config: AvroConfig = AvroConfig.default

  private val pairs = List("zone" -> "1", "id" -> "2", "kind" -> "3", "size" -> "4", "color" -> "5", "name" -> "6")

  test("#432: map entries are written in the Scala map's order, also with @avroNamespace and from a user encoder") {
    val listMap = ListMap(pairs*)
    val expected = listMap.keys.toList
    def keysOf(encoded: Any): List[String] = {
      val record = encoded.asInstanceOf[GenericRecord]
      val map = record.get("tags").asInstanceOf[java.util.Map[Any, Any]]
      val keys = List.newBuilder[String]
      map.keySet().forEach(key => keys += key.toString)
      keys.result()
    }
    keysOf(AvroEncoder.derived[RiTags].encode(RiTags(listMap))) ==> expected
    keysOf(AvroEncoder.derived[RiSpacedTags].encode(RiSpacedTags(listMap))) ==> expected

    locally {
      implicit val ordered: AvroEncoder[Map[String, String]] = new AvroEncoder[Map[String, String]] {
        val schema: Schema = Schema.createMap(Schema.create(Schema.Type.STRING))
        def encode(value: Map[String, String]): Any = {
          val out = new java.util.LinkedHashMap[String, Any]()
          value.toList.reverse.foreach { case (k, v) => out.put(k, v) }
          out
        }
      }
      keysOf(AvroEncoder.derived[RiSpacedTags].encode(RiSpacedTags(listMap))) ==> expected.reverse
    }
  }

  test("#436: a nested record with a user AvroSchemaFor is built against that schema, its fields put by name") {
    val encoder = AvroEncoder.derived[RiOrder]
    val record = encoder.encode(RiOrder(RiItem("A", "B"))).asInstanceOf[GenericRecord]
    val item = record.get("item").asInstanceOf[GenericRecord]
    item.getSchema.getFullName ==> "demo.RiItemV2"
    item.get("a") ==> "A"
    item.get("b") ==> "B"
    AvroIO.fromBinary[RiOrder](AvroIO.toBinary(RiOrder(RiItem("A", "B")))(encoder))(AvroDecoder.derived[RiOrder]) ==>
      RiOrder(RiItem("A", "B"))

    val maybe = AvroEncoder.derived[RiMaybeOrder]
    AvroIO.fromBinary[RiMaybeOrder](AvroIO.toBinary(RiMaybeOrder(Some(RiItem("A", "B"))))(maybe))(
      AvroDecoder.derived[RiMaybeOrder]
    ) ==> RiMaybeOrder(Some(RiItem("A", "B")))

    val items = AvroEncoder.derived[RiItems]
    AvroIO.fromBinary[RiItems](AvroIO.toBinary(RiItems(List(RiItem("A", "B"))))(items))(
      AvroDecoder.derived[RiItems]
    ) ==> RiItems(List(RiItem("A", "B")))
  }

  test("#430: @avroProp on a value class is added to a copy of the wrapped type's schema") {
    val field = AvroSchemaFor.schemaOf[RiEvent].getField("at").schema
    field.getProp("adjust-to-utc") ==> "true"
    field.getLogicalType.getName ==> "timestamp-millis"
    // the wrapped type's own schema is not changed
    assert(AvroSchemaFor.schemaOf[java.time.Instant].getProp("adjust-to-utc") == null)
  }

  test("#430: @avroProp on a value class wrapping a record is an error, not dropped") {
    val error = intercept[IllegalArgumentException](AvroSchemaFor.schemaOf[RiWrappedRecord])
    assert(error.getMessage.contains("Put @avroProp on the wrapped type instead"), error.getMessage)
  }

  test("#430: @avroProp on a value class wrapping an array or a map") {
    val schema = AvroSchemaFor.schemaOf[RiTagged]
    schema.getField("list").schema.getProp("k") ==> "list"
    schema.getField("list").schema.getType ==> Schema.Type.ARRAY
    schema.getField("map").schema.getProp("k") ==> "map"
    schema.getField("map").schema.getType ==> Schema.Type.MAP
  }

  test("#436: a field missing from the user schema is an error; a field is found by an alias") {
    val error = intercept[org.apache.avro.AvroRuntimeException](
      AvroEncoder.derived[RiWithPart].encode(RiWithPart(RiPart("A", "B")))
    )
    assert(error.getMessage.contains("RiPart is not in the schema of the AvroSchemaFor"), error.getMessage)
    val aliased = AvroEncoder.derived[RiWithAliased].encode(RiWithAliased(RiAliased("A"))).asInstanceOf[GenericRecord]
    aliased.get("aliased").asInstanceOf[GenericRecord].get("renamed") ==> "A"
  }

  test("#429: the time-unit check looks into options, lists and maps") {
    val at = java.time.Instant.parse("2026-01-02T03:04:05.123Z")
    val file = AvroIO.toDataFile(List(RiStampedNested(Some(at), List(at), Map("k" -> at))))(
      AvroEncoder.derived[RiStampedNested]
    )
    val error = intercept[org.apache.avro.AvroTypeException](AvroIO.fromDataFile(file)(RiMicros.nestedDecoder))
    List("RiStampedNested.maybe:", "RiStampedNested.list[]:", "RiStampedNested.map{}:").foreach { path =>
      assert(error.getMessage.contains(path), error.getMessage)
    }
  }

  test("#429: fromDataFile rejects data written with other time units than the decoder reads") {
    val file = AvroIO.toDataFile(List(RiStamped(java.time.Instant.parse("2026-01-02T03:04:05.123Z"))))(
      AvroEncoder.derived[RiStamped]
    )
    val error = intercept[org.apache.avro.AvroTypeException](AvroIO.fromDataFile(file)(RiMicros.decoder))
    assert(
      error.getMessage.contains("RiStamped.at: written as timestamp-millis, read as timestamp-micros"),
      error.getMessage
    )
    AvroIO.fromDataFile(file)(AvroDecoder.derived[RiStamped]).map(_.at.toString) ==> List("2026-01-02T03:04:05.123Z")
  }

  test("#434: a decoding error names the path of the field it was raised in") {
    val decoder = AvroDecoder.derived[RiCustomer]
    val customer = new GenericData.Record(decoder.schema)
    val address = new GenericData.Record(decoder.schema.getField("address").schema)
    val street = new GenericData.Record(address.getSchema.getField("street").schema)
    street.put("name", null)
    address.put("street", street)
    customer.put("id", "c-1")
    customer.put("address", address)
    val error = intercept[AvroFieldDecodingException](decoder.decode(customer))
    error.getMessage ==> "RiCustomer.address.street.name: Cannot decode null as STRING"
    error.path ==> "RiCustomer.address.street.name"
    assert(error.isInstanceOf[org.apache.avro.AvroTypeException])
  }

  test("#439: a field's user generic instance is used with the instance of its type argument in scope") {
    implicit val item: AvroEncoder[RiPageItem] = AvroEncoder.derived[RiPageItem]
    val encoder = AvroEncoder.derived[RiPageHolder]
    encoder.schema.getField("p").schema.getType ==> Schema.Type.ARRAY
    val record = encoder.encode(RiPageHolder(RiPage(List(RiPageItem(1))))).asInstanceOf[GenericRecord]
    record.get("p").asInstanceOf[java.util.List[?]].size ==> 1
  }

  test("#439: a field's user generic instance is completed with the derived instance of its type argument") {
    val encoder = AvroEncoder.derived[RiPageHolder]
    encoder.schema.getField("p").schema.getType ==> Schema.Type.ARRAY
    val record = encoder.encode(RiPageHolder(RiPage(List(RiPageItem(1))))).asInstanceOf[GenericRecord]
    record.get("p").asInstanceOf[java.util.List[?]].size ==> 1
  }
}
