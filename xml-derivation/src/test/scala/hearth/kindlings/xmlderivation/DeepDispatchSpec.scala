package hearth.kindlings.xmlderivation

import hearth.MacroSuite

/** Deriving for a sealed trait with 801 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M), also in a warm sbt server.
  *
  * Its derivations take a few seconds, so the module's tests compile with a longer derivation timeout (build.sbt).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("every kind of subtype survives an encode/decode round trip") {
    List[DeepDispatch](DeepDispatch.K1(1), DeepDispatch.O1, DeepDispatch.O400, DeepDispatch.O800).foreach { value =>
      KindlingsXmlDecoder.fromXmlString[DeepDispatch](KindlingsXmlEncoder.toXmlString(value, "p")) ==> Right(value)
    }
  }
}
