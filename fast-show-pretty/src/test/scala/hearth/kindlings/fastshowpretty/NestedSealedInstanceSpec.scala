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
}
