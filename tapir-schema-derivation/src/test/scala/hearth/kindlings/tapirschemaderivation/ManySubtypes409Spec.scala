package hearth.kindlings.tapirschemaderivation

import hearth.MacroSuite
import sttp.tapir.SchemaType

/** Issue #409: one cached `lazy val` per subtype, all read by the root schema, used to exceed the JVM's 254 parameters.
  */
final class ManySubtypes409Spec extends MacroSuite {

  private def subtypeCount(schema: sttp.tapir.Schema[?]): Int = schema.schemaType match {
    case SchemaType.SCoproduct(subtypes, _) => subtypes.size
    case other                              => fail(s"expected a coproduct, got $other")
  }

  test("256 case objects") {
    subtypeCount(ManyObjectsSchema409Instance.schema) ==> 256
  }

  test("128 case objects and 128 empty case classes") {
    subtypeCount(ManyMixedSchema409Instance.schema) ==> 256
  }
}
