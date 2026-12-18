package hearth.kindlings.avroderivation

// Derived in a file of its own: the Scala 3 typer needs stack proportional to the size of what it type checks (the
// repository builds with -Xss4M), and a file holds one big derivation per type class at most.

object ManyEmptyClasses409Instances {
  val schemaFor: AvroSchemaFor[ManyEmptyClasses409] = AvroSchemaFor.derived[ManyEmptyClasses409]
  val encoder: AvroEncoder[ManyEmptyClasses409] = AvroEncoder.derived[ManyEmptyClasses409]
  val decoder: AvroDecoder[ManyEmptyClasses409] = AvroDecoder.derived[ManyEmptyClasses409]
}
