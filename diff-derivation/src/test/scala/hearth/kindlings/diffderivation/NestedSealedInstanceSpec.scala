package hearth.kindlings.diffderivation

import hearth.MacroSuite

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val diff: Diff[NsCustom] = new Diff[NsCustom] {
    def prettyName: String = "custom"
    def plainName: String = "custom"
    def simpleName: String = "custom"
    def shortName: String = "custom"
    def diff(left: NsCustom, right: NsCustom): DiffResult = snapshot(left)
    def snapshot(value: NsCustom): DiffResult =
      DiffResult.Identical(prettyName, plainName, simpleName, shortName, "custom diff")
  }
}

// a nested sealed trait without an instance: its subtypes are derived
sealed trait NsPlain extends NsRoot
final case class NsPlainA(a: Int) extends NsPlain

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  private def render(left: NsRoot, right: NsRoot): String =
    DiffRenderer.render(Diff.derived[NsRoot].diff(left, right), RenderConfig.plain)

  test("a nested sealed trait is compared with its own instance") {
    render(NsCustomA(1), NsCustomB) ==> "NsRoot.NsCustom(...)"
  }

  test("a nested sealed trait without an instance is derived") {
    render(NsPlainA(1), NsPlainA(2)) ==>
      """NsRoot.NsPlain(
        |  NsPlain.NsPlainA(
        |    NsPlainA(
        |      a = 1 -> 2
        |    )
        |  )
        |)""".stripMargin
  }
}
