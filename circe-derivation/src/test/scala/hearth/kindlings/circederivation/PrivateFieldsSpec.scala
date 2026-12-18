package hearth.kindlings.circederivation

import hearth.MacroSuite
import io.circe.Json

final case class CircePrivate(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object CircePrivate {
  val encoder: io.circe.Encoder[CircePrivate] = KindlingsEncoder.derived[CircePrivate]
}
final case class CircePrivateOutside(a: Int, private val b: String)
final case class CirceProtectedOutside(a: Int, protected val b: String)
object CirceScope {
  final case class CirceScopedOutside(a: Int, private[CirceScope] val b: String)
}

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, private val constructor fields are encoded and decoded, as circe-generic") {
    val value = CircePrivate(1, "two", c = true)
    val json = Json.obj("a" -> Json.fromInt(1), "b" -> Json.fromString("two"), "c" -> Json.True)
    CircePrivate.encoder(value) ==> json
    KindlingsDecoder.decode[CircePrivate](json) ==> Right(value)
    KindlingsDecoder.decode[CircePrivate](json).map(_.bValue) ==> Right("two")
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.circederivation.KindlingsEncoder.derived[hearth.kindlings.circederivation.CircePrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.circederivation.CircePrivateOutside is private",
      "Derive the instance inside hearth.kindlings.circederivation.CircePrivateOutside or its companion object, or provide the instance yourself"
    )
  }

  test("a protected constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.circederivation.KindlingsEncoder.derived[hearth.kindlings.circederivation.CirceProtectedOutside]"
    ).check(
      "the field `b` of hearth.kindlings.circederivation.CirceProtectedOutside is protected",
      "Derive the instance inside hearth.kindlings.circederivation.CirceProtectedOutside or its companion object"
    )
  }

  test("a qualified private constructor field is a compile error outside of its scope") {
    compileErrors(
      "hearth.kindlings.circederivation.KindlingsEncoder.derived[hearth.kindlings.circederivation.CirceScope.CirceScopedOutside]"
    ).check(
      "the field `b` of hearth.kindlings.circederivation.CirceScope.CirceScopedOutside is private[",
      "Derive the instance inside `"
    )
  }
}
