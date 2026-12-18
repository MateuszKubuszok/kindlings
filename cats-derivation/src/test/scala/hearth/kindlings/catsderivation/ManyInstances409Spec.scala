package hearth.kindlings.catsderivation

import hearth.MacroSuite

/** Issue #409: sealed traits with hundreds of subtypes that all have an instance of their own: the instances are cached
  * as block-local `lazy val`s, one per subtype, all read by the root's dispatch, which exceeded the JVM's 254
  * parameters.
  */
final class ManyInstances409Spec extends MacroSuite {
  test("Show and Hash of subtypes with an instance each") {
    List[ManyInst409](ManyInst409.K1(), ManyInst409.O1, ManyInst409.O100, ManyInst409.O259).foreach { v =>
      assert(ManyInst409ShUse.instance.show(v).nonEmpty)
      ManyInst409HaUse.instance.eqv(v, v) ==> true
      ManyInst409HaUse.instance.hash(v) ==> ManyInst409HaUse.instance.hash(v)
    }
    ManyInst409HaUse.instance.eqv(ManyInst409.O1, ManyInst409.O2) ==> false
  }
}
