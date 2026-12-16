package hearth.kindlings.circederivation

import hearth.MacroSuite
import io.circe.Json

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

final class SealedHierarchyShapesSpec extends MacroSuite {

  test("subtypes which are impossible for the type arguments do not get in the way") {
    val encoder = KindlingsEncoder.derived[ShIndexed[Int]]
    val decoder = KindlingsDecoder.derived[ShIndexed[Int]]
    val json = Json.obj("ShInt" -> Json.obj("n" -> Json.fromInt(1)))
    encoder(ShInt(1)) ==> json
    decoder.decodeJson(json) ==> Right(ShInt(1))
  }

  test("all the subtypes sharing a simple name are encoded") {
    val encoder = KindlingsEncoder.derived[ShSameNames]
    encoder(ShGreen(1)) ==> Json.obj("ShGreen" -> Json.obj("a" -> Json.fromInt(1)))
    encoder(ShNested.ShGreen(1)) ==> Json.obj("ShGreen" -> Json.obj("b" -> Json.fromInt(1)))
  }

  test("a nested sealed class which is not abstract is flattened, its own instances are not supported") {
    val encoder = KindlingsEncoder.derived[ShWithClass]
    encoder(ShClassChild(1)) ==> Json.obj("ShClassChild" -> Json.obj("k" -> Json.fromInt(1)))
    val _ = intercept[MatchError](encoder(new ShClass(1)))
  }
}
