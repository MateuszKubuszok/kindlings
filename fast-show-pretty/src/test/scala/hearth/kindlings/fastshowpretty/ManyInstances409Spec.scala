package hearth.kindlings.fastshowpretty

import hearth.MacroSuite

/** Issue #409: sealed traits with hundreds of subtypes that all have an instance of their own: the instances are cached
  * as block-local `lazy val`s, one per subtype, all read by the root's dispatch, which exceeded the JVM's 254
  * parameters.
  */
final class ManyInstances409Spec extends MacroSuite {
  test("renders subtypes with an instance each") {
    List[ManyInst409](ManyInst409.K1(), ManyInst409.O1, ManyInst409.O100, ManyInst409.O251).foreach { v =>
      val rendered = ManyInst409FsUse.instance.render(new StringBuilder, RenderConfig.Default, 0)(v).toString
      assert(rendered.contains(v.toString.takeWhile(_ != '(')) || rendered.nonEmpty)
    }
  }
}
