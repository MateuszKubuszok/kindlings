package hearth.kindlings.circederivation

import hearth.MacroSuite
import io.circe.{Encoder, Json}

sealed trait ShIndexed[A]
final case class ShInt(n: Int) extends ShIndexed[Int]
final case class ShString(s: String) extends ShIndexed[String]

sealed trait ShSameNames
final case class ShGreen(a: Int) extends ShSameNames
object ShNested {
  final case class ShGreen(b: Int) extends ShSameNames
}

sealed trait ShWithClass
sealed class ShClass(val n: Int) extends ShWithClass
final case class ShClassChild(k: Int) extends ShClass(k)

sealed trait ShWithOwnClass
sealed class ShOwnClass(val n: Int) extends ShWithOwnClass
final case class ShOwnClassChild(k: Int) extends ShOwnClass(k)
object ShOwnClass {
  implicit val encoder: Encoder[ShOwnClass] = Encoder.encodeInt.contramap(_.n)
}

// (its subtype cannot be a case class)
sealed trait ShWithCaseClass
sealed case class ShBase(v: Int) extends ShWithCaseClass
object ShZero extends ShBase(0)

final class SealedHierarchyShapesSpec extends MacroSuite {

  test("subtypes which are impossible for the type arguments do not get in the way") {
    val encoder = KindlingsEncoder.derived[ShIndexed[Int]]
    val decoder = KindlingsDecoder.derived[ShIndexed[Int]]
    val json = Json.obj("ShInt" -> Json.obj("n" -> Json.fromInt(1)))
    encoder(ShInt(1)) ==> json
    decoder.decodeJson(json) ==> Right(ShInt(1))
    // a `ShString` would not be a `ShIndexed[Int]`
    assert(decoder.decodeJson(Json.obj("ShString" -> Json.obj("s" -> Json.fromString("a")))).isLeft)
  }

  test("all the subtypes sharing a simple name are encoded") {
    val encoder = KindlingsEncoder.derived[ShSameNames]
    encoder(ShGreen(1)) ==> Json.obj("ShGreen" -> Json.obj("a" -> Json.fromInt(1)))
    encoder(ShNested.ShGreen(1)) ==> Json.obj("ShGreen" -> Json.obj("b" -> Json.fromInt(1)))
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("KindlingsEncoder.derived[ShWithClass]").check(
      "hearth.kindlings.circederivation.ShClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }

  test("a decoder of a nested sealed class which is not abstract reads its subtypes") {
    val json = Json.obj("ShClassChild" -> Json.obj("k" -> Json.fromInt(1)))
    KindlingsDecoder.derived[ShWithClass].decodeJson(json) ==> Right(ShClassChild(1))
  }

  test("a nested sealed class which is not abstract can have its own instance") {
    val encoder = KindlingsEncoder.derived[ShWithOwnClass]
    encoder(new ShOwnClass(1)) ==> Json.obj("ShOwnClass" -> Json.fromInt(1))
    encoder(ShOwnClassChild(2)) ==> Json.obj("ShOwnClass" -> Json.fromInt(2))
  }

  test("a nested sealed case class is written as a case class, next to its subtypes") {
    val encoder = KindlingsEncoder.derived[ShWithCaseClass]
    val decoder = KindlingsDecoder.derived[ShWithCaseClass]
    val base: ShWithCaseClass = ShBase(1)
    val zero: ShWithCaseClass = ShZero
    encoder(base) ==> Json.obj("ShBase" -> Json.obj("v" -> Json.fromInt(1)))
    encoder(zero) ==> Json.obj("ShZero" -> Json.obj())
    decoder.decodeJson(encoder(base)) ==> Right(base)
    decoder.decodeJson(encoder(zero)).map(_ eq zero) ==> Right(true)
  }
}
