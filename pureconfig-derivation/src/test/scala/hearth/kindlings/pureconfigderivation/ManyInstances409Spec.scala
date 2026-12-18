package hearth.kindlings.pureconfigderivation

import hearth.MacroSuite
import pureconfig.ConfigCursor

/** Issue #409: sealed traits with hundreds of subtypes that all have an instance of their own: the instances are cached
  * as block-local `lazy val`s, one per subtype, all read by the root's dispatch, which exceeded the JVM's 254
  * parameters.
  */
final class ManyInstances409Spec extends MacroSuite {
  test("writer and reader round-trip") {
    List[ManyInst409](ManyInst409.K1(), ManyInst409.O1, ManyInst409.O100, ManyInst409.O259).foreach { v =>
      ManyInst409RdUse.instance.from(ConfigCursor(ManyInst409WrUse.instance.to(v), Nil)) ==> Right(v)
    }
  }
}
