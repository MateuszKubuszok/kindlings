package hearth.kindlings.avroderivation.annotations

import scala.annotation.StaticAnnotation
import scala.annotation.meta.{getter, param}

// `@param @getter`: on a `val` of a class body (an `@avroField`) the annotation is put on its getter on Scala 2, instead
// of on its private field, where the derivation does not see it; on a constructor parameter it stays on the parameter.
/** Specifies a default value for an Avro field as a JSON string.
  *
  * The JSON string is parsed at runtime by the Avro library. Examples:
  *   - `@avroDefault("null")` for Option fields
  *   - `@avroDefault("0")` for Int fields
  *   - `@avroDefault("\"hello\"")` for String fields
  *   - `@avroDefault("[]")` for List fields
  */
@param @getter
final class avroDefault(val json: String) extends StaticAnnotation
