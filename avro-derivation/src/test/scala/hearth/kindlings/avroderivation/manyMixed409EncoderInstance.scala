package hearth.kindlings.avroderivation

// Derived in a file of its own: the Scala 3 typer needs stack proportional to the size of what it type checks (the
// repository builds with -Xss4M), and a file holds one big derivation per type class at most.

object ManyMixed409EncoderInstance {
  val encoder: AvroEncoder[ManyMixed409] = AvroEncoder.derived[ManyMixed409]
}
