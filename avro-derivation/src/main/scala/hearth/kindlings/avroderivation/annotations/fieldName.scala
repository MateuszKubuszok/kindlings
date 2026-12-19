package hearth.kindlings.avroderivation.annotations

import scala.annotation.StaticAnnotation
import scala.annotation.meta.{getter, param}

// `@param @getter`: on a `val` of a class body (an `@avroField`) the annotation is put on its getter on Scala 2, instead
// of on its private field, where the derivation does not see it; on a constructor parameter it stays on the parameter.
@param @getter
final class fieldName(val name: String) extends StaticAnnotation
