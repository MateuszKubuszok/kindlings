package hearth.kindlings.catsderivation

import hearth.MacroSuite

/** Scala 3 only: on Scala 2 the compiler itself reports an ambiguous implicit found by a macro's search (even a silent
  * one) as "ambiguous implicit values", which fails the compilation before the derivation can, and which
  * `compileErrors` cannot capture.
  */
final class AmbiguousInstancesSpec extends MacroSuite {

  test("two user instances for a field fail the derivation instead of deriving the field (#435)") {
    compileErrors(
      """
      import hearth.kindlings.catsderivation.extensions.*
      case class AmbTag(value: String)
      case class AmbEvent(tag: AmbTag)
      implicit val eq1: cats.kernel.Eq[AmbTag] = cats.kernel.Eq.by(_.value)
      implicit val eq2: cats.kernel.Eq[AmbTag] = cats.kernel.Eq.by(_.value.length)
      cats.kernel.Eq.derived[AmbEvent]
      """
    ).check(
      "is ambiguous",
      "Leave a single instance in scope"
    )
  }
}
