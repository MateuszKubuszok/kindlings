package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.generic.GenericData
import scala.jdk.CollectionConverters.*

/** Issue #409: sealed traits with hundreds of subtypes that all have an instance of their own: the instances are cached
  * as block-local `lazy val`s, one per subtype, all read by the root's dispatch, which exceeded the JVM's 254
  * parameters.
  */
final class ManyInstances409Spec extends MacroSuite {
  private def emptyRecord(schema: org.apache.avro.Schema, name: String) =
    new GenericData.Record(schema.getTypes.asScala.find(_.getName == name).get)

  test("encoder: every subtype is a record of the union") {
    val schema = ManyInst409EncEncUse.instance.schema
    List[ManyInst409Enc](ManyInst409Enc.K1(), ManyInst409Enc.O1, ManyInst409Enc.O100, ManyInst409Enc.O251).foreach {
      v =>
        val record = ManyInst409EncEncUse.instance.encode(v).asInstanceOf[org.apache.avro.generic.GenericRecord]
        assert(schema.getTypes.asScala.exists(_.getFullName == record.getSchema.getFullName))
    }
  }

  test("decoder: every subtype is read from its record") {
    val schema = ManyInst409DecDecUse.instance.schema
    ManyInst409DecDecUse.instance.decode(emptyRecord(schema, "K1")) ==> ManyInst409Dec.K1()
    ManyInst409DecDecUse.instance.decode(emptyRecord(schema, "O1")) ==> ManyInst409Dec.O1
    ManyInst409DecDecUse.instance.decode(emptyRecord(schema, "O100")) ==> ManyInst409Dec.O100
    ManyInst409DecDecUse.instance.decode(emptyRecord(schema, "O251")) ==> ManyInst409Dec.O251
  }
}
