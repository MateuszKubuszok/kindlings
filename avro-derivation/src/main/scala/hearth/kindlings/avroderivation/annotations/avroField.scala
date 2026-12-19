package hearth.kindlings.avroderivation.annotations

import scala.annotation.StaticAnnotation
import scala.annotation.meta.getter

/** Adds a computed, encode-only field to the derived record: put it on a parameterless `def` or `val` of the class
  * body.
  *
  * {{{
  * case class Order(id: String, qty: Int, unitPrice: Int) {
  *   @avroField def total: Int = qty * unitPrice
  * }
  * }}}
  *
  * The schema gets the field after the constructor's fields (in declaration order), named like a constructor field
  * (`@fieldName`, else the member's name through `AvroConfig.transformFieldNames`) and with the schema of its type;
  * `@avroDoc`, `@avroDefault`, `@avroProp` and `@avroAlias` on the member apply to the field. The encoder writes the
  * member's value; the decoder ignores the field (a record is read by field names).
  *
  * The member must have no parameters and no type parameters, must not return `Unit`, and must be accessible where the
  * encoder is derived.
  */
@getter
final class avroField extends StaticAnnotation
