package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.generic.{GenericData, GenericRecord}
import scala.jdk.CollectionConverters.*

/** Issue #409, the reporter's shape: `derives AvroDecoder` / `derives AvroEncoder` on a case class and 251 case objects
  * (252 subtypes, each with an instance of its own), compiled with the repository's default stack.
  */
final class Michal409Spec extends MacroSuite {

  test("decoder: every kind of subtype is read from its record") {
    val decoder = summon[AvroDecoder[Michal409Dec]]
    val schema = decoder.schema
    def record(name: String): GenericRecord =
      new GenericData.Record(schema.getTypes.asScala.find(_.getName == name).get)
    decoder.decode(record("K1")) ==> Michal409Dec.K1()
    decoder.decode(record("O1")) ==> Michal409Dec.O1
    decoder.decode(record("O251")) ==> Michal409Dec.O251
  }

  test("encoder: every kind of subtype is a record of the union") {
    val encoder = summon[AvroEncoder[Michal409Enc]]
    val names = encoder.schema.getTypes.asScala.map(_.getName).toSet
    names.size ==> 252
    List[Michal409Enc](Michal409Enc.K1(), Michal409Enc.O1, Michal409Enc.O251).foreach { value =>
      names.contains(encoder.encode(value).asInstanceOf[GenericRecord].getSchema.getName) ==> true
    }
  }
}
