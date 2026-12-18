package hearth.kindlings.fastshowpretty

import hearth.MacroSuite

final case class FspPrivate(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object FspPrivate {
  val show: FastShowPretty[FspPrivate] = FastShowPretty.derived[FspPrivate]
}
final case class FspPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, private val constructor fields are rendered, as by toString") {
    FspPrivate.show.render(new StringBuilder, RenderConfig.Compact, 0)(FspPrivate(1, "two", c = true)).toString ==>
      "FspPrivate(\na = 1,\nb = \"two\",\nc = true\n)"
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.fastshowpretty.FastShowPretty.derived[hearth.kindlings.fastshowpretty.FspPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.fastshowpretty.FspPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.fastshowpretty.FspPrivateOutside or its companion object, or provide the instance yourself"
    )
  }
}
