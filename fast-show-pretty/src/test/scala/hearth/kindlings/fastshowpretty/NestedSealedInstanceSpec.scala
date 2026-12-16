package hearth.kindlings.fastshowpretty

import hearth.MacroSuite

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val show: FastShowPretty[NsCustom] = new FastShowPretty[NsCustom] {
    def render(sb: StringBuilder, config: RenderConfig, level: Int)(value: NsCustom): StringBuilder =
      sb.append("custom")
  }
}

// a nested sealed trait without an instance: its subtypes are derived
sealed trait NsPlain extends NsRoot
final case class NsPlainA(a: Int) extends NsPlain

// a nested sealed class which is not abstract: `new NsClass(1)` is none of its subtypes
sealed trait NsWithClass
sealed class NsClass(val n: Int) extends NsWithClass
final case class NsClassChild(k: Int) extends NsClass(k)

// the same, but with its own instance
sealed trait NsWithOwnClass
sealed class NsOwnClass(val n: Int) extends NsWithOwnClass
final case class NsOwnClassChild(k: Int) extends NsOwnClass(k)
object NsOwnClass {
  implicit val show: FastShowPretty[NsOwnClass] = new FastShowPretty[NsOwnClass] {
    def render(sb: StringBuilder, config: RenderConfig, level: Int)(value: NsOwnClass): StringBuilder =
      sb.append("class " + value.n)
  }
}

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  private def render(value: NsRoot): String = FastShowPretty.render[NsRoot](value, RenderConfig.Default)

  test("a nested sealed trait is rendered with its own instance") {
    render(NsCustomA(1)) ==> "(custom): NsRoot"
    render(NsCustomB) ==> "(custom): NsRoot"
  }

  test("a nested sealed trait without an instance is derived") {
    render(NsPlainA(1)) ==>
      """((NsPlainA(
        |      a = 1
        |    )): NsPlain): NsRoot""".stripMargin
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("FastShowPretty.derived[NsWithClass]").check(
      "hearth.kindlings.fastshowpretty.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }

  test("a nested sealed class which is not abstract can have its own instance") {
    def render(value: NsWithOwnClass) = FastShowPretty.render[NsWithOwnClass](value, RenderConfig.Default)
    render(new NsOwnClass(1)) ==> "(class 1): NsWithOwnClass"
    render(NsOwnClassChild(2)) ==> "(class 2): NsWithOwnClass"
  }
}
