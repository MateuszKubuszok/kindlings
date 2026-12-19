package hearth.kindlings.avroderivation

import org.apache.avro.generic.{GenericDatumReader, GenericDatumWriter}
import org.apache.avro.io.{DecoderFactory, EncoderFactory}

import java.io.ByteArrayOutputStream

object AvroIO {

  def toBinary[A](value: A)(implicit encoder: AvroEncoder[A]): Array[Byte] = {
    val schema = encoder.schema
    val avroValue = encoder.encode(value)
    val writer = new GenericDatumWriter[Any](schema)
    val baos = new ByteArrayOutputStream()
    val avroEncoder = EncoderFactory.get().binaryEncoder(baos, null)
    writer.write(avroValue, avroEncoder)
    avroEncoder.flush()
    baos.toByteArray
  }

  def fromBinary[A](bytes: Array[Byte])(implicit decoder: AvroDecoder[A]): A = {
    val schema = decoder.schema
    val reader = new GenericDatumReader[Any](schema)
    val avroDecoder = DecoderFactory.get().binaryDecoder(bytes, null)
    val avroValue = reader.read(null, avroDecoder)
    decoder.decode(avroValue)
  }

  def toJson[A](value: A)(implicit encoder: AvroEncoder[A]): String = {
    val schema = encoder.schema
    val avroValue = encoder.encode(value)
    val writer = new GenericDatumWriter[Any](schema)
    val baos = new ByteArrayOutputStream()
    val avroEncoder = EncoderFactory.get().jsonEncoder(schema, baos)
    writer.write(avroValue, avroEncoder)
    avroEncoder.flush()
    baos.toString("UTF-8")
  }

  def fromJson[A](json: String)(implicit decoder: AvroDecoder[A]): A = {
    val schema = decoder.schema
    val reader = new GenericDatumReader[Any](schema)
    val avroDecoder = DecoderFactory.get().jsonDecoder(schema, json)
    val avroValue = reader.read(null, avroDecoder)
    decoder.decode(avroValue)
  }

  /** Writes `values` as an Avro object container file (the "data" format: the schema in the header, then the records),
    * optionally compressed with `codec` (e.g. `CodecFactory.deflateCodec(6)`).
    */
  def toDataFile[A](
      values: Iterable[A],
      codec: org.apache.avro.file.CodecFactory = org.apache.avro.file.CodecFactory.nullCodec()
  )(implicit encoder: AvroEncoder[A]): Array[Byte] = {
    val schema = encoder.schema
    val baos = new ByteArrayOutputStream()
    val writer = new org.apache.avro.file.DataFileWriter[Any](new GenericDatumWriter[Any](schema))
    writer.setCodec(codec)
    writer.create(schema, baos)
    try values.foreach(value => writer.append(encoder.encode(value)))
    finally writer.close()
    baos.toByteArray
  }

  /** Reads every record of an Avro object container file: the data is read with the schema it was written with (from
    * the file's header) and resolved to the decoder's schema.
    */
  def fromDataFile[A](bytes: Array[Byte])(implicit decoder: AvroDecoder[A]): List[A] = {
    val reader = new GenericDatumReader[Any]()
    reader.setExpected(decoder.schema)
    val stream = new org.apache.avro.file.DataFileStream[Any](new java.io.ByteArrayInputStream(bytes), reader)
    try {
      checkTimeUnits(stream.getSchema, decoder.schema)
      val builder = List.newBuilder[A]
      while (stream.hasNext) builder += decoder.decode(stream.next())
      builder.result()
    } finally stream.close()
  }

  /** Avro's schema resolution ignores logical types, so a `timestamp-millis` value read as `timestamp-micros` (or the
    * other way round, or a `time-millis` read as `time-micros`) is a valid read of a wrong value: a date in 1970 or in
    * the year 57974. Where the writer's schema is known, such a pair is an error instead (kubuszok/kindlings#429).
    */
  private def checkTimeUnits(writer: org.apache.avro.Schema, reader: org.apache.avro.Schema): Unit = {
    import org.apache.avro.Schema
    import scala.jdk.CollectionConverters.*
    val timeUnits = Set(
      "timestamp-millis",
      "timestamp-micros",
      "timestamp-nanos",
      "local-timestamp-millis",
      "local-timestamp-micros",
      "local-timestamp-nanos",
      "time-millis",
      "time-micros"
    )
    def unit(schema: Schema): Option[String] =
      Option(schema.getLogicalType).map(_.getName).filter(timeUnits)
    val mismatches = List.newBuilder[String]
    val seen = new java.util.IdentityHashMap[Schema, java.util.IdentityHashMap[Schema, Unit]]()
    def visit(w: Schema, r: Schema, path: String): Unit = {
      val readers = seen.computeIfAbsent(w, _ => new java.util.IdentityHashMap[Schema, Unit]())
      if (!readers.containsKey(r)) {
        val _ = readers.put(r, ())
        (r.getType, w.getType) match {
          case (Schema.Type.UNION, _) =>
            val writerBranches = if (w.getType == Schema.Type.UNION) w.getTypes.asScala.toList else List(w)
            writerBranches.foreach { wb =>
              r.getTypes.asScala.find(rb => rb.getType == wb.getType && rb.getFullName == wb.getFullName).foreach { rb =>
                visit(wb, rb, path)
              }
            }
          case (_, Schema.Type.UNION) =>
            w.getTypes.asScala.find(_.getType == r.getType).foreach(wb => visit(wb, r, path))
          case (Schema.Type.RECORD, Schema.Type.RECORD) =>
            r.getFields.asScala.foreach { rf =>
              val wf = Option(w.getField(rf.name)).orElse(rf.aliases.asScala.iterator.map(w.getField).find(_ != null))
              wf.foreach(f => visit(f.schema, rf.schema, s"$path.${rf.name}"))
            }
          case (Schema.Type.ARRAY, Schema.Type.ARRAY) => visit(w.getElementType, r.getElementType, s"$path[]")
          case (Schema.Type.MAP, Schema.Type.MAP)     => visit(w.getValueType, r.getValueType, s"$path{}")
          case _                                      =>
            (unit(w), unit(r)) match {
              case (Some(written), Some(read)) if written != read =>
                mismatches += s"$path: written as $written, read as $read"
              case _ => ()
            }
        }
      }
    }
    visit(writer, reader, reader.getName)
    mismatches.result() match {
      case Nil    => ()
      case errors =>
        throw new org.apache.avro.AvroTypeException(
          "The data was written with other time units than the decoder reads, and Avro does not convert them " +
            s"(the values would be wrong): ${errors.mkString("; ")}. Derive the decoder with the writer's precision " +
            "(AvroConfig.withInstantPrecision / withLocalDateTimePrecision)."
        )
    }
  }
}
