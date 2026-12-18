package hearth.kindlings.sconfigderivation

import hearth.MacroSuite

/** Deriving for a sealed trait with 601 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("every kind of subtype survives a write/read round trip") {
    val writer = ConfigWriter.derived[DeepDispatch]
    val reader = ConfigReader.derived[DeepDispatch]
    List[DeepDispatch](DeepDispatch.K1(1), DeepDispatch.O1, DeepDispatch.O300, DeepDispatch.O600).foreach { value =>
      reader.from(writer.to(value)) ==> Right(value)
    }
  }
}
