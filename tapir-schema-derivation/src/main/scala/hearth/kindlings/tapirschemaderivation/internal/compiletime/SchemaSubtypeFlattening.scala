package hearth.kindlings.tapirschemaderivation.internal.compiletime

import hearth.MacroCommons
import hearth.std.*

import hearth.kindlings.jsonschemaconfigs.JsonSchemaConfigs
import hearth.kindlings.derivation.compiletime.EnumCasesSupport

/** The subtypes of a sum as a JSON library that flattens nested sealed hierarchies writes them (see
  * `JsonSchemaConfig.flattensNestedSubtypes`): the leaves, except that an intermediate sealed hierarchy with its own
  * instance in the JSON library (`JsonSchemaConfig.nestedSubtypeInstance`) is kept as one subtype - or, when that
  * instance turns out (at runtime) to be one the library derived for that sum, replaced by its own subtypes again.
  */
trait SchemaSubtypeFlattening extends EnumCasesSupport {
  this: MacroCommons & StdExtensions & JsonSchemaConfigs =>

  sealed trait SubtypeEntry
  object SubtypeEntry {

    /** A subtype written under its own (short) `name`. */
    final case class Leaf(name: String, tpe: ??) extends SubtypeEntry

    /** An intermediate sum with its own instance: one subtype named `name`, or (when `flattened` is `true` at runtime)
      * its `entries`.
      */
    final case class Intermediate(name: String, tpe: ??, flattened: Expr[Boolean], entries: List[SubtypeEntry])
        extends SubtypeEntry
  }

  /** Whether the JSON library flattens the nested sealed hierarchies of `A` (not Enumerations, Java enums or unions).
    */
  protected def flattensNestedSubtypesOf[A: Type](jsonCfg: JsonSchemaConfig): Boolean =
    jsonCfg.flattensNestedSubtypes && !Type[A].isEnumeration && !Type[A].isJavaEnum && !Type.isUnionType[A]

  /** All the leaves of `A` (short names). */
  protected def subtypeLeaves[A: Type](e: Enum[A]): List[(String, ??)] =
    subtypesOf(enumCasesOf(e).expandAll).map { case (name, leaf) => (name, leaf.Underlying.as_??) }

  /** The subtypes of `A` as written by the JSON library (see [[SchemaSubtypeFlattening]]). */
  protected def flattenedSubtypes[A: Type](e: Enum[A], jsonCfg: JsonSchemaConfig): List[SubtypeEntry] = {
    val instances = scala.collection.mutable.Map.empty[String, Option[Expr[Boolean]]]
    def instanceOf(tpe: ??): Option[Expr[Boolean]] =
      instances.getOrElseUpdate(tpe.Underlying.plainPrint, jsonCfg.nestedSubtypeInstance(tpe))
    def entriesOf[B](enumm: Enum[B]): List[SubtypeEntry] =
      enumCasesOf(enumm)
        .expandWhere(nested => instanceOf(nested.Underlying.as_??).isEmpty)
        .toList
        .flatMap(_.subtypes.toList)
        .filterNot(_.isRemainder)
        .map { subtype =>
          import subtype.tpe.Underlying as Subtype
          val tpe = Type[Subtype].as_??
          (if (subtype.canBeExpanded) instanceOf(tpe) else None) match {
            case Some(flattened) =>
              val entries = Enum.parse[Subtype].toOption.fold(List.empty[SubtypeEntry])(entriesOf(_))
              SubtypeEntry.Intermediate(subtype.name, tpe, flattened, entries)
            case None => SubtypeEntry.Leaf(subtype.name, tpe)
          }
        }
    entriesOf(e)
  }
}
