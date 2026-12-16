package hearth.kindlings.scalacheckderivation

import hearth.MacroSuite
import org.scalacheck.{Arbitrary, Cogen, Gen, Shrink}
import org.scalacheck.rng.Seed

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val arbitrary: Arbitrary[NsCustom] = Arbitrary(Gen.const(NsCustomA(-7)))
  implicit val cogen: Cogen[NsCustom] = Cogen[Int].contramap(_ => 0)
  implicit val shrink: Shrink[NsCustom] = Shrink.withLazyList(_ => LazyList(NsCustomB))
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

  private def samples[A](gen: Gen[A]): Set[A] =
    (1L to 300L).flatMap(seed => gen(Gen.Parameters.default, Seed(seed))).toSet

  test("Arbitrary") {
    val values = samples(DeriveArbitrary.derived[NsRoot].arbitrary)
    values.collect { case custom: NsCustom => custom: NsRoot } ==> Set[NsRoot](NsCustomA(-7))
    assert(values.exists(_.isInstanceOf[NsPlainA]))
    assert(values.exists(_.isInstanceOf[NsLeaf]))
  }

  test("Cogen") {
    val cogen = DeriveCogen.derived[NsRoot]
    def perturbed(value: NsRoot): Seed = cogen.perturb(Seed(1L), value)
    perturbed(NsCustomA(1)) ==> perturbed(NsCustomB)
    assert(perturbed(NsPlainA(1)) != perturbed(NsPlainA(2)))
  }

  test("Shrink") {
    val shrink = DeriveShrink.derived[NsRoot]
    shrink.shrink(NsCustomA(1)).toList ==> List(NsCustomB)
    assert(shrink.shrink(NsPlainA(8)).toList.nonEmpty)
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("DeriveCogen.derived[NsWithClass]").check(
      "hearth.kindlings.scalacheckderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
    compileErrors("DeriveShrink.derived[NsWithClass]").check(
      "hearth.kindlings.scalacheckderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }
}
