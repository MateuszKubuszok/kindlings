package hearth.kindlings.avroderivation

import hearth.MacroSuite

/** Deriving for a sealed trait with 101 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("every kind of subtype survives an encode/decode round trip") {
    val encoder = AvroEncoder.derived[DeepDispatch]
    val decoder = AvroDecoder.derived[DeepDispatch]
    List[DeepDispatch](DeepDispatch.K1(1), DeepDispatch.O1, DeepDispatch.O50, DeepDispatch.O100).foreach { value =>
      decoder.decode(encoder.encode(value)) ==> value
    }
  }
}
