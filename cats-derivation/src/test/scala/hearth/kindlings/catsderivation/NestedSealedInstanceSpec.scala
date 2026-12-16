package hearth.kindlings.catsderivation

import cats.{Order, PartialOrder, Show}
import cats.kernel.Hash
import hearth.MacroSuite
import hearth.kindlings.catsderivation.extensions.*

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val show: Show[NsCustom] = Show.show(_ => "custom")
  implicit val orderAndHash: Order[NsCustom] with Hash[NsCustom] = new Order[NsCustom] with Hash[NsCustom] {
    def compare(left: NsCustom, right: NsCustom): Int = 0
    override def eqv(left: NsCustom, right: NsCustom): Boolean = true
    def hash(value: NsCustom): Int = 42
  }
}

// a nested sealed trait without an instance: its subtypes are derived
sealed trait NsPlain extends NsRoot
final case class NsPlainA(a: Int) extends NsPlain

// a nested sealed class which is not abstract: `new NsClass(1)` is none of its subtypes
sealed trait NsWithClass
sealed class NsClass(val n: Int) extends NsWithClass
final case class NsClassChild(k: Int) extends NsClass(k)

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  private val customA: NsRoot = NsCustomA(1)
  private val customB: NsRoot = NsCustomB
  private def plain(a: Int): NsRoot = NsPlainA(a)

  test("Show") {
    val show = Show.derived[NsRoot]
    show.show(customA) ==> "custom"
    show.show(customB) ==> "custom"
    show.show(plain(1)) ==> "NsPlainA(a = 1)"
  }

  test("Hash") {
    val hash = Hash.derived[NsRoot]
    hash.hash(customA) ==> 42
    hash.hash(customB) ==> 42
    hash.eqv(customA, customB) ==> true
    hash.eqv(plain(1), plain(2)) ==> false
  }

  test("Order") {
    val order = Order.derived[NsRoot]
    order.compare(customA, customB) ==> 0
    order.compare(plain(1), plain(2)) ==> -1
  }

  test("PartialOrder") {
    val order = PartialOrder.derived[NsRoot]
    order.partialCompare(customA, customB) ==> 0.0
    order.partialCompare(plain(1), plain(2)) ==> -1.0
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("Show.derived[NsWithClass]").check(
      "hearth.kindlings.catsderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
    compileErrors("Order.derived[NsWithClass]").check(
      "hearth.kindlings.catsderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
    compileErrors("Hash.derived[NsWithClass]").check(
      "hearth.kindlings.catsderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
    compileErrors("PartialOrder.derived[NsWithClass]").check(
      "hearth.kindlings.catsderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }
}
