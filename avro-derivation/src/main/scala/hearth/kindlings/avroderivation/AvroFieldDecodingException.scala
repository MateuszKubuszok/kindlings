package hearth.kindlings.avroderivation

/** A value of a derived `AvroDecoder` could not be decoded: `record.fields`... is where (the Scala type of the
  * outermost record, then the fields down to the one that failed), `reason` is the original error's message and its
  * cause the original error. An `AvroTypeException`, as the errors of the leaf decoders are.
  */
final class AvroFieldDecodingException(
    val record: String,
    val fields: List[String],
    val reason: String,
    cause: Throwable
) extends org.apache.avro.AvroTypeException(s"$record.${fields.mkString(".")}: $reason") {
  if (cause != null) { val _ = initCause(cause) }

  /** `Order.address.street` */
  def path: String = s"$record.${fields.mkString(".")}"
}
