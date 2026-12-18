package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.Schema
import scala.jdk.CollectionConverters.*

/** Issue #409: sealed traits with hundreds of subtypes (the schema, encoder and decoder of each are derived in the
  * `many*409*Instance*.scala` files). They used to fail to compile with "Platform restriction: a parameter list's
  * length cannot exceed 254", because the root schema read one block-local `lazy val` per subtype.
  */
final class ManySubtypesSpec extends MacroSuite {

  group("300 case objects") {

    test("are an ENUM schema") {
      val schema = ManyObjects409Instances.schemaFor.schema
      schema.getType ==> Schema.Type.ENUM
      schema.getEnumSymbols.size ==> 300
    }

    test("round-trip through binary Avro") {
      val values: List[ManyObjects409] = List(ManyObjects409.O1, ManyObjects409.O130, ManyObjects409.O300)
      values.foreach { value =>
        AvroIO.fromBinary(AvroIO.toBinary(value)(ManyObjects409Instances.encoder))(
          ManyObjects409Instances.decoder
        ) ==> value
      }
    }
  }

  group("130 empty case classes") {

    test("are a union of 130 records") {
      val schema = ManyEmptyClasses409Instances.schemaFor.schema
      schema.getType ==> Schema.Type.UNION
      schema.getTypes.asScala.map(_.getName).toSet ==> (1 to 130).map(i => s"K$i").toSet
      schema.getTypes.size ==> 130
    }

    test("round-trip through binary Avro") {
      val values: List[ManyEmptyClasses409] =
        List(ManyEmptyClasses409.K1(), ManyEmptyClasses409.K65(), ManyEmptyClasses409.K130())
      values.foreach { value =>
        AvroIO.fromBinary(AvroIO.toBinary(value)(ManyEmptyClasses409Instances.encoder))(
          ManyEmptyClasses409Instances.decoder
        ) ==> value
      }
    }
  }

  group("217 case objects and 72 empty case classes (the issue's shape)") {

    test("are a union of 289 empty records") {
      val schema = ManyMixed409SchemaInstance.schemaFor.schema
      schema.getType ==> Schema.Type.UNION
      schema.getTypes.size ==> 289
      schema.getTypes.asScala.forall(_.getFields.isEmpty) ==> true
      schema.getTypes.asScala.map(_.getName).toSet ==>
        ((1 to 217).map(i => s"O$i") ++ (1 to 72).map(i => s"K$i")).toSet
    }

    test("round-trip through binary Avro") {
      val values: List[ManyMixed409] = List(
        ManyMixed409.O1,
        ManyMixed409.O217,
        ManyMixed409.K1(),
        ManyMixed409.K36(),
        ManyMixed409.K72()
      )
      values.foreach { value =>
        AvroIO.fromBinary(AvroIO.toBinary(value)(ManyMixed409EncoderInstance.encoder))(
          ManyMixed409DecoderInstance.decoder
        ) ==> value
      }
    }

    test("the encoder's records are those of the schema") {
      val schema = ManyMixed409SchemaInstance.schemaFor.schema
      val record = ManyMixed409EncoderInstance.encoder.encode(ManyMixed409.K72())
      schema.getTypes.asScala
        .map(_.getFullName)
        .contains(
          record.asInstanceOf[org.apache.avro.generic.GenericRecord].getSchema.getFullName
        ) ==> true
    }
  }

  // The dispatch over 289 subtypes is 8-16 KB (about 28-57 B per subtype; Scala 2.13 emits more), above HotSpot's JIT limit
  // (BytecodeSizes.HugeMethodLimit): only the JVM's hard limit of 64 KB is checked here.
  test("no method of the instances derived for 289 subtypes comes near the JVM's method size limit") {
    List(
      ManyMixed409SchemaInstance.getClass,
      ManyMixed409EncoderInstance.getClass,
      ManyMixed409DecoderInstance.getClass
    ).foreach { cls =>
      val sizes = BytecodeSizes.methodSizes(cls)
      assert(sizes.map(_._3).sum > 1000, s"expected the derived instances' code, got: $sizes")
      val big = sizes.filter(_._3 > 60000)
      assert(big.isEmpty, s"methods larger than 60000 B (the JVM limit is 65535): ${big.mkString(", ")}")
    }
  }
}
