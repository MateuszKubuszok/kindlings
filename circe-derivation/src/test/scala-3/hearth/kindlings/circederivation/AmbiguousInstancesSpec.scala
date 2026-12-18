package hearth.kindlings.circederivation

import hearth.MacroSuite

/** Scala 3 only: on Scala 2 the compiler itself reports an ambiguous implicit found by a macro's search (even a silent
  * one) as "ambiguous implicit values", which fails the compilation before the derivation can, and which `compileErrors`
  * cannot capture.
  */
final class AmbiguousInstancesSpec extends MacroSuite {

  test("two user instances for a field fail the derivation instead of deriving the field (#435)") {
    compileErrors(
      """
      case class AmbTag(value: String)
      case class AmbEvent(tag: AmbTag)
      implicit val enc1: io.circe.Encoder[AmbTag] = io.circe.Encoder.encodeString.contramap(_.value)
      implicit val enc2: io.circe.Encoder[AmbTag] = io.circe.Encoder.encodeString.contramap(_.value.reverse)
      hearth.kindlings.circederivation.KindlingsEncoder.derived[AmbEvent]
      """
    ).check(
      "is ambiguous",
      "Leave a single instance in scope"
    )
  }
}
