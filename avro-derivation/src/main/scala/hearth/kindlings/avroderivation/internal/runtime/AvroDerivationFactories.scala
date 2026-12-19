package hearth.kindlings.avroderivation.internal.runtime

import hearth.kindlings.avroderivation.{AvroDecoder, AvroEncoder, AvroSchemaFor}
import org.apache.avro.Schema

object AvroDerivationFactories {

  def schemaForInstance[A](schemaVal: Schema): AvroSchemaFor[A] =
    new AvroSchemaFor[A] {
      val schema: Schema = schemaVal
    }

  def decoderInstance[A](schemaVal: Schema, decodeFn: Any => A): AvroDecoder[A] =
    new AvroDecoder[A] {
      val schema: Schema = schemaVal
      def decode(value: Any): A = decodeFn(value)
    }

  def decoderInstanceWithSchema[A](schemaVal: Schema, decodeFn: (Any, Schema) => A): AvroDecoder[A] =
    new AvroDecoder[A] {
      val schema: Schema = schemaVal
      def decode(value: Any): A = decodeFn(value, schemaVal)
    }

  def encoderInstance[A](schemaVal: Schema, encodeFn: A => Any): AvroEncoder[A] =
    new AvroEncoder[A] {
      val schema: Schema = schemaVal
      def encode(value: A): Any = encodeFn(value)
    }

  def encoderInstanceWithSchema[A](schemaVal: Schema, encodeFn: (A, Schema) => Any): AvroEncoder[A] =
    new AvroEncoder[A] {
      val schema: Schema = schemaVal
      def encode(value: A): Any = encodeFn(value, schemaVal)
    }

  /** An encoder with only a schema: what a schema derivation passes to a user's generic encoder (`implicit def
    * enc[A](implicit e: AvroEncoder[A]): AvroEncoder[Page[A]]`) to read the schema of that encoder.
    */
  def schemaOnlyEncoder[A](schemaVal: Schema): AvroEncoder[A] =
    new AvroEncoder[A] {
      val schema: Schema = schemaVal
      def encode(value: A): Any = throw new UnsupportedOperationException(
        s"This encoder of ${schemaVal.getFullName} only provides the schema to a user's instance whose schema is derived"
      )
    }

  /** A decoder with only a schema, see [[schemaOnlyEncoder]]. */
  def schemaOnlyDecoder[A](schemaVal: Schema): AvroDecoder[A] =
    new AvroDecoder[A] {
      val schema: Schema = schemaVal
      def decode(value: Any): A = throw new UnsupportedOperationException(
        s"This decoder of ${schemaVal.getFullName} only provides the schema to a user's instance whose schema is derived"
      )
    }
}
