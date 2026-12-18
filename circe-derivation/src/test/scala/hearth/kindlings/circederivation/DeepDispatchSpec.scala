package hearth.kindlings.circederivation

import hearth.MacroSuite

/** Deriving for a sealed trait with 601 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("every kind of subtype survives an encode/decode round trip") {
    val encoder = KindlingsEncoder.derived[DeepDispatch]
    val decoder = KindlingsDecoder.derived[DeepDispatch]
    List[DeepDispatch](DeepDispatch.K1(1), DeepDispatch.O1, DeepDispatch.O300, DeepDispatch.O600).foreach { value =>
      decoder.decodeJson(encoder(value)) ==> Right(value)
    }
  }
}
