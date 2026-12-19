package hearth.kindlings.avroderivation

import hearth.MacroSuite
import org.apache.avro.Schema
import org.apache.avro.generic.GenericRecord

final case class GuItem(x: Int)
final case class GuPage[A](items: List[A])
object GuPage {
  implicit def pageEncoder[A](implicit e: AvroEncoder[A]): AvroEncoder[GuPage[A]] = new AvroEncoder[GuPage[A]] {
    val schema: Schema = Schema.createArray(e.schema)
    def encode(p: GuPage[A]): Any = {
      val items = new java.util.ArrayList[Any]
      p.items.foreach(item => items.add(e.encode(item)))
      items
    }
  }
}
final case class GuHolder(p: GuPage[GuItem])

// a separate type for the decoder: with an encoder and a decoder of one type in scope, Scala 2 itself reports the
// schema search as ambiguous
final case class GuDecPage[A](items: List[A])
object GuDecPage {
  implicit def pageDecoder[A](implicit d: AvroDecoder[A]): AvroDecoder[GuDecPage[A]] = new AvroDecoder[GuDecPage[A]] {
    val schema: Schema = Schema.createArray(d.schema)
    def decode(value: Any): GuDecPage[A] = {
      val items = List.newBuilder[A]
      value.asInstanceOf[java.util.Collection[Any]].forEach(item => items += d.decode(item))
      GuDecPage(items.result())
    }
  }
}
final case class GuDecHolder(p: GuDecPage[GuItem])

// a user generic schema
final case class GuSchemaPage[A](items: List[A])
object GuSchemaPage {
  implicit def pageSchema[A](implicit s: AvroSchemaFor[A]): AvroSchemaFor[GuSchemaPage[A]] =
    new AvroSchemaFor[GuSchemaPage[A]] {
      val schema: Schema = Schema.createArray(s.schema)
    }
}
final case class GuSchemaHolder(p: GuSchemaPage[GuItem])

// both a user generic encoder and decoder of one type
final case class GuBothPage[A](items: List[A])
object GuBothPage {
  implicit def bothEncoder[A](implicit e: AvroEncoder[A]): AvroEncoder[GuBothPage[A]] =
    new AvroEncoder[GuBothPage[A]] {
      val schema: Schema = Schema.createArray(e.schema)
      def encode(p: GuBothPage[A]): Any = {
        val items = new java.util.ArrayList[Any]
        p.items.foreach(item => items.add(e.encode(item)))
        items
      }
    }
  implicit def bothDecoder[A](implicit d: AvroDecoder[A]): AvroDecoder[GuBothPage[A]] =
    new AvroDecoder[GuBothPage[A]] {
      val schema: Schema = Schema.createArray(d.schema)
      def decode(value: Any): GuBothPage[A] = {
        val items = List.newBuilder[A]
        value.asInstanceOf[java.util.Collection[Any]].forEach(item => items += d.decode(item))
        GuBothPage(items.result())
      }
    }
}
final case class GuBothHolder(p: GuBothPage[GuItem], ints: GuBothPage[Int])

// a recursive type whose recursion goes through the user's generic instance
final case class GuTree(value: Int, children: GuPage[GuTree])

/** A field whose type has a user generic instance needing a derived dependency (`AvroEncoder[GuPage[A]]` with
  * `AvroEncoder[GuItem]` derived): the user instance is completed with the derived one (kubuszok/kindlings#439 (5)). On
  * Scala 2.13 this crashed the compiler's back end ("key not found: value sch"); the nested `derived` is now not
  * expanded there and the instance is completed by the outer derivation (also for decoders and schemas).
  */
final class GenericUserInstanceSpec extends MacroSuite {

  implicit private val config: AvroConfig = AvroConfig.default

  test("the user generic encoder is completed with the derived encoder of its type argument") {
    val encoder = AvroEncoder.derived[GuHolder]
    encoder.schema.getField("p").schema.getType ==> Schema.Type.ARRAY
    val record = encoder.encode(GuHolder(GuPage(List(GuItem(1))))).asInstanceOf[GenericRecord]
    record.get("p").asInstanceOf[java.util.List[?]].size ==> 1
  }

  test("the user generic decoder is completed with the derived decoder of its type argument") {
    val decoder = AvroDecoder.derived[GuDecHolder]
    decoder.schema.getField("p").schema.getType ==> Schema.Type.ARRAY
    val itemSchema = decoder.schema.getField("p").schema.getElementType
    val items = new java.util.ArrayList[Any]
    List(1, 2).foreach { x =>
      val item = new org.apache.avro.generic.GenericData.Record(itemSchema)
      item.put("x", x)
      items.add(item)
    }
    val record = new org.apache.avro.generic.GenericData.Record(decoder.schema)
    record.put("p", items)
    decoder.decode(record) ==> GuDecHolder(GuDecPage(List(GuItem(1), GuItem(2))))
  }

  test("the user generic encoder of a primitive type argument is completed with the built-in encoder") {
    final case class Ints(p: GuPage[Int])
    val encoder = AvroEncoder.derived[Ints]
    encoder.schema.getField("p").schema.getElementType.getType ==> Schema.Type.INT
    val record = encoder.encode(Ints(GuPage(List(1, 2)))).asInstanceOf[GenericRecord]
    record.get("p").asInstanceOf[java.util.List[?]].size ==> 2
  }

  test("the schema of a user generic encoder is completed with the derived schema of its type argument") {
    val schema = AvroSchemaFor.derived[GuHolder].schema
    val field = schema.getField("p").schema
    field.getType ==> Schema.Type.ARRAY
    field.getElementType.getType ==> Schema.Type.RECORD
    field.getElementType.getField("x").schema.getType ==> Schema.Type.INT
  }

  test("the schema of a user generic decoder is completed with the derived schema of its type argument") {
    val schema = AvroSchemaFor.derived[GuDecHolder].schema
    schema.getField("p").schema.getElementType.getField("x").schema.getType ==> Schema.Type.INT
  }

  test("the user generic schema is completed with the derived schema of its type argument") {
    val schema = AvroSchemaFor.derived[GuSchemaHolder].schema
    schema.getField("p").schema.getElementType.getField("x").schema.getType ==> Schema.Type.INT
    AvroEncoder.derived[GuSchemaHolder].schema ==> schema
  }

  test("a user generic encoder and decoder of one type round-trip with derived type arguments") {
    val encoder = AvroEncoder.derived[GuBothHolder]
    val decoder = AvroDecoder.derived[GuBothHolder]
    encoder.schema ==> decoder.schema
    val value = GuBothHolder(GuBothPage(List(GuItem(1), GuItem(2))), GuBothPage(List(3)))
    decoder.decode(encoder.encode(value)) ==> value
  }

  test("a recursive type is passed to the user generic encoder by its own derived encoder") {
    val encoder = AvroEncoder.derived[GuTree]
    val record =
      encoder
        .encode(GuTree(1, GuPage(List(GuTree(2, GuPage(Nil)), GuTree(3, GuPage(Nil))))))
        .asInstanceOf[GenericRecord]
    val children = record.get("children").asInstanceOf[java.util.List[?]]
    children.size ==> 2
    children.get(1).asInstanceOf[GenericRecord].get("value") ==> 3
  }
}
