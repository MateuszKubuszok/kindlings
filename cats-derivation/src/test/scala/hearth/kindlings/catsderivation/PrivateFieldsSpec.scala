package hearth.kindlings.catsderivation

import hearth.MacroSuite
import hearth.kindlings.catsderivation.extensions.*

final case class CatsPrivate(a: Int, private val b: String, c: Int) {
  def bValue: String = b
}

final case class CatsPrivateBox[A](a: A, private val b: String, c: A) {
  def bValue: String = b
}

object CatsPrivate {
  val show: cats.Show[CatsPrivate] = cats.Show.derived
  val eq: cats.kernel.Eq[CatsPrivate] = cats.kernel.Eq.derived
  val order: cats.kernel.Order[CatsPrivate] = cats.kernel.Order.derived
  val hash: cats.kernel.Hash[CatsPrivate] = cats.kernel.Hash.derived
  val semigroup: cats.kernel.Semigroup[CatsPrivate] = cats.kernel.Semigroup.derived
  val monoid: cats.kernel.Monoid[CatsPrivate] = cats.kernel.Monoid.derived
}
object CatsPrivateBox {
  val functor: cats.Functor[CatsPrivateBox] = cats.Functor.derived
  val foldable: cats.Foldable[CatsPrivateBox] = cats.Foldable.derived
  val traverse: cats.Traverse[CatsPrivateBox] = cats.Traverse.derived
}
final case class CatsPrivateBoxOutside[A](a: A, private val b: String)

final case class CatsPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  private val x = CatsPrivate(1, "two", 3)
  private val y = CatsPrivate(1, "zwei", 3)

  test("Show includes private val constructor fields, as kittens") {
    CatsPrivate.show.show(x) ==> "CatsPrivate(a = 1, b = two, c = 3)"
  }

  test("Eq, Order and Hash compare private val constructor fields") {
    CatsPrivate.eq.eqv(x, x) ==> true
    CatsPrivate.eq.eqv(x, y) ==> false
    assert(CatsPrivate.order.compare(x, y) < 0)
    assert(CatsPrivate.order.compare(CatsPrivate(1, "two", 3), CatsPrivate(1, "two", 4)) < 0)
    assert(CatsPrivate.hash.hash(x) != CatsPrivate.hash.hash(y))
  }

  test("Semigroup and Monoid combine private val constructor fields") {
    CatsPrivate.semigroup.combine(x, y) ==> CatsPrivate(2, "twozwei", 6)
    CatsPrivate.monoid.empty ==> CatsPrivate(0, "", 0)
  }

  test("Functor, Foldable and Traverse keep private val constructor fields in their places") {
    val box = CatsPrivateBox(1, "two", 3)
    CatsPrivateBox.functor.map(box)(_ * 10) ==> CatsPrivateBox(10, "two", 30)
    CatsPrivateBox.functor.map(box)(_ * 10).bValue ==> "two"
    CatsPrivateBox.foldable.foldLeft(box, 0)(_ + _) ==> 4
    CatsPrivateBox.traverse.traverse[Option, Int, Int](box)(i => Some(i + 1)) ==> Some(CatsPrivateBox(2, "two", 4))
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "cats.Show.derived[hearth.kindlings.catsderivation.CatsPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.catsderivation.CatsPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.catsderivation.CatsPrivateOutside or its companion object, or provide the instance yourself"
    )
  }

  test("a polymorphic derivation (Functor) of a private val constructor field is a compile error where not accessible") {
    compileErrors(
      "cats.Functor.derived[hearth.kindlings.catsderivation.CatsPrivateBoxOutside]"
    ).check(
      "the field `b` of hearth.kindlings.catsderivation.CatsPrivateBoxOutside[scala.Any] is private",
      "Derive the instance inside hearth.kindlings.catsderivation.CatsPrivateBoxOutside[scala.Any] or its companion object"
    )
  }
}
