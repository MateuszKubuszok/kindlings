package hearth.kindlings.tapirschemaderivation

import hearth.MacroSuite

/** Issue #409: sealed traits with hundreds of subtypes that all have an instance of their own: the instances are cached
  * as block-local `lazy val`s, one per subtype, all read by the root's dispatch, which exceeded the JVM's 254
  * parameters.
  */
final class ManyInstances409Spec extends MacroSuite {
  test("the schema is a coproduct of all subtypes") {
    ManyInst409ScUse.instance.schemaType match {
      case sttp.tapir.SchemaType.SCoproduct(subtypes, _) => subtypes.size ==> 252
      case other                                         => fail(s"expected a coproduct, got $other")
    }
  }
}
