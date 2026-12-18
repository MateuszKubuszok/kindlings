package hearth.kindlings.diffderivation

import hearth.MacroSuite

final case class DiffPrivate(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object DiffPrivate {
  val diff: Diff[DiffPrivate] = Diff.derived[DiffPrivate]
}
final case class DiffPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, private val constructor fields are compared") {
    val d = DiffPrivate.diff
    d.diff(DiffPrivate(1, "two", c = true), DiffPrivate(1, "two", c = true)).isIdentical ==> true
    d.diff(DiffPrivate(1, "two", c = true), DiffPrivate(1, "three", c = true)).isIdentical ==> false
    d.diff(DiffPrivate(1, "two", c = true), DiffPrivate(1, "two", c = false)).isIdentical ==> false
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.diffderivation.Diff.derived[hearth.kindlings.diffderivation.DiffPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.diffderivation.DiffPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.diffderivation.DiffPrivateOutside or its companion object, or provide the instance yourself"
    )
  }
}
