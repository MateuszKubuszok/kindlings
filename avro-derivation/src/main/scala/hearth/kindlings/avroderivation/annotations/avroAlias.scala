package hearth.kindlings.avroderivation.annotations

import scala.annotation.StaticAnnotation
import scala.annotation.meta.{getter, param}

// `@param @getter`: on a `val` of a class body (an `@avroField`) the annotation is put on its getter on Scala 2, instead
// of on its private field, where the derivation does not see it; on a constructor parameter it stays on the parameter.
/** Adds an alias to the Avro schema for schema evolution. Can be applied to both types (record-level) and fields.
  * Multiple `@avroAlias` annotations can be stacked on the same target.
  *
  * Example: `@avroAlias("OldName") case class NewName(...)`
  */
@param @getter
final class avroAlias(val alias: String) extends StaticAnnotation
