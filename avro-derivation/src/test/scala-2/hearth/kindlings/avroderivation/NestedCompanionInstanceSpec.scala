package hearth.kindlings.avroderivation

import hearth.MacroSuite

// The outer derivation comes first in the file, so on Scala 2 the companion's untyped instance below is type checked
// while the outer `AvroEncoder.derived` is being expanded (its implicit search needs the companion's type).
object NciInstances {
  implicit val config: AvroConfig = AvroConfig.default
  val outerEncoder: AvroEncoder[NciOuter] = AvroEncoder.derived[NciOuter]
}

final case class NciOuter(inner: NciInner)
final case class NciInner(x: Int)
object NciInner {
  implicit private val config: AvroConfig = AvroConfig.default
  @scala.annotation.nowarn("msg=should have explicit type|Implicit definition")
  implicit val enc = AvroEncoder.derived[NciInner]
}

/** Scala 2 only: Scala 3 requires the type of an implicit definition.
  *
  * A companion's instance written as `AvroEncoder.derived[...]` (here without a type annotation) is a definition of its
  * own, not a derivation nested in another one: it must compile when type checked during another derivation.
  */
final class NestedCompanionInstanceSpec extends MacroSuite {
  test("an outer derivation uses the companion's instance") {
    NciInstances.outerEncoder.schema.getField("inner").schema.getName ==> "NciInner"
  }
}
