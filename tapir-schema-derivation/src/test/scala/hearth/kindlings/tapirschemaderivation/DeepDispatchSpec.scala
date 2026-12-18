package hearth.kindlings.tapirschemaderivation

import hearth.MacroSuite

/** Deriving for a sealed trait with 201 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("the schema is a coproduct of all subtypes") {
    implicit val config: hearth.kindlings.circederivation.Configuration =
      hearth.kindlings.circederivation.Configuration.default
    KindlingsSchema.derived[DeepDispatch].schema.schemaType match {
      case sttp.tapir.SchemaType.SCoproduct(subtypes, _) => subtypes.size ==> 201
      case other                                         => fail(s"expected a coproduct, got $other")
    }
  }
}
