package hearth.kindlings.avroderivation

// Derived in a file of its own: the Scala 3 typer needs stack proportional to the size of what it type checks (the
// repository builds with -Xss4M), and a file holds one big derivation per type class at most.

object ManyObjects409Instances {
  val schemaFor: AvroSchemaFor[ManyObjects409] = AvroSchemaFor.derived[ManyObjects409]
  val encoder: AvroEncoder[ManyObjects409] = AvroEncoder.derived[ManyObjects409]
  val decoder: AvroDecoder[ManyObjects409] = AvroDecoder.derived[ManyObjects409]
}
