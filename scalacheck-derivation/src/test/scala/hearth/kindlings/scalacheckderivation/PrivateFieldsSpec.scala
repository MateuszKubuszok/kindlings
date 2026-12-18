package hearth.kindlings.scalacheckderivation

import hearth.MacroSuite
import org.scalacheck.{Cogen, Shrink}

final case class ScPrivateFields(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object ScPrivateFields {
  val cogen: Cogen[ScPrivateFields] = DeriveCogen.derived[ScPrivateFields]
  val shrink: Shrink[ScPrivateFields] = DeriveShrink.derived[ScPrivateFields]
}
final case class ScPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, Cogen perturbs with private val constructor fields") {
    val cogen = ScPrivateFields.cogen
    val seed = org.scalacheck.rng.Seed(12345L)
    assert(
      cogen.perturb(seed, ScPrivateFields(1, "two", c = true)) != cogen.perturb(
        seed,
        ScPrivateFields(1, "three", c = true)
      )
    )
    assert(
      cogen.perturb(seed, ScPrivateFields(1, "two", c = true)) != cogen.perturb(
        seed,
        ScPrivateFields(1, "two", c = false)
      )
    )
  }

  test("derived in the companion object, Shrink keeps private val constructor fields in their places") {
    val shrunk = ScPrivateFields.shrink.shrink(ScPrivateFields(0, "two", c = false)).toList
    assert(shrunk.nonEmpty)
    // only `b` can shrink (`a` = 0 and `c` = false are minimal): every candidate keeps them, and shrinks `b`
    assert(shrunk.forall(s => s.a == 0 && !s.c && s.bValue != "two" && s.bValue.length <= 3), shrunk.toString)
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.scalacheckderivation.DeriveCogen.derived[hearth.kindlings.scalacheckderivation.ScPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.scalacheckderivation.ScPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.scalacheckderivation.ScPrivateOutside or its companion object, or provide the instance yourself"
    )
  }

  test("Shrink of a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.scalacheckderivation.DeriveShrink.derived[hearth.kindlings.scalacheckderivation.ScPrivateOutside]"
    ).check("the field `b` of hearth.kindlings.scalacheckderivation.ScPrivateOutside is private")
  }
}
