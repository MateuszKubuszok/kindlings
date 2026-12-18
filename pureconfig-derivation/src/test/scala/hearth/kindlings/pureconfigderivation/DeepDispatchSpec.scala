package hearth.kindlings.pureconfigderivation

import hearth.MacroSuite
import pureconfig.ConfigCursor

/** Deriving for a sealed trait with 151 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("every kind of subtype survives a write/read round trip") {
    val writer = KindlingsConfigWriter.derived[DeepDispatch]
    val reader = KindlingsConfigReader.derived[DeepDispatch]
    List[DeepDispatch](DeepDispatch.K1(1), DeepDispatch.O1, DeepDispatch.O75, DeepDispatch.O150).foreach { value =>
      reader.from(ConfigCursor(writer.to(value), Nil)) ==> Right(value)
    }
  }
}
