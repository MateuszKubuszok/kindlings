package hearth.kindlings.avroderivation.annotations

import scala.annotation.StaticAnnotation
import scala.annotation.meta.{getter, param}

// `@param @getter`: on a `val` of a class body (an `@avroField`) the annotation is put on its getter on Scala 2, instead
// of on its private field, where the derivation does not see it; on a constructor parameter it stays on the parameter.
/** Adds a custom key-value property to the Avro schema. Can be applied to both types (record-level) and fields.
  * Multiple `@avroProp` annotations can be stacked on the same target.
  *
  * Example: `@avroProp("logicalType", "phone-number") phoneNumber: String`
  */
@param @getter
final class avroProp(val key: String, val value: String) extends StaticAnnotation
