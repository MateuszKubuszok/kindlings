package hearth.kindlings.derivation.compiletime

import hearth.MacroCommons
import hearth.fp.effect.*
import hearth.typed.ChildrenOrder

/** The subtypes of sealed hierarchies (and enums, union types) as the derivation modules handle them, on top of
  * Hearth's `Enum.Cases`.
  *
  *   - Modules which write a nested sealed type under its own name, with its subtypes inside, `match` on
  *     [[directCasesOf]] and list [[directSubtypesOf]] where there is no value to match on.
  *   - Modules which write the subtypes of a nested sealed type as if they were direct ones expand it, unless the user
  *     provided an instance for it: `enumCasesOf(enumm).expandWhere(nested => !hasUserInstance(nested))`, and list
  *     [[subtypesOf]]. `hasUserInstance` has to only summon the instance, ignoring the module's automatic derivation.
  *
  * Mixed in through [[DerivationPolicy]], which every derivation macro bundle has.
  */
trait EnumCasesSupport { this: MacroCommons =>

  /** An order of subtypes which is the same in every build.
    *
    * Scala 2 class files store the subtypes sorted by name, so their declaration order is known only when the sealed
    * type is compiled in the same run as the macro expansion. Anything observable that depends on the order (schema
    * symbols, the order in which subtypes are tried, names listed in errors, ...) would differ between a clean and an
    * incremental build, so on Scala 2 subtypes are sorted by name. On Scala 3 the declaration order is always known (it
    * is the order of `Mirror.SumOf`), and so is the order of Java enum constants on both.
    */
  private def stableOrderOf[A](A: Type[A]): ChildrenOrder =
    if (Environment.isScala3 || A.isJavaEnum || A.isEnumeration) ChildrenOrder.DeclarationWhenAvailable
    else ChildrenOrder.ByName

  /** `enumm.cases` in an order which is the same in every build. */
  final protected def enumCasesOf[A](enumm: Enum[A]): Enum.Cases[A] = enumm.casesInOrder(stableOrderOf(enumm.tpe))

  /** The subtypes (with their simple names) that `cases` consist of, except for [[remaindersOf]]. */
  final protected def subtypesOf[A](cases: Enum.Cases[A]): List[(String, ??<:[A])] =
    cases.toList.flatMap(_.subtypes.toList).filterNot(_.isRemainder).map(subtype => (subtype.name, subtype.tpe))

  /** The non-abstract sealed classes in `cases`: they can have instances which are none of their subtypes, so there is
    * neither a name which such an instance could be written under, nor an enum which it could be derived as.
    */
  final protected def remaindersOf[A](cases: Enum.Cases[A]): List[??<:[A]] =
    cases.toList.flatMap(_.subtypes.toList).filter(_.isRemainder).map(_.tpe)

  /** `enumm` with every nested sealed type expanded, whatever instances it has - unless one of the leaves is an
    * abstract type which is not sealed: the hierarchy has no known set of leaves then, so nothing is expanded.
    */
  final protected def leafCasesOf[A](enumm: Enum[A]): Enum.Cases[A] =
    if (enumm.exhaustiveChildren.isEmpty) enumCasesOf(enumm) else enumCasesOf(enumm).expandAll

  /** The subtypes in [[leafCasesOf]], or all of [[directSubtypesOf]] when nothing is expanded. */
  final protected def leafSubtypesOf[A](enumm: Enum[A]): List[(String, ??<:[A])] =
    if (enumm.exhaustiveChildren.isEmpty) directSubtypesOf(enumm) else subtypesOf(leafCasesOf(enumm))

  /** All the direct children, in an order which is the same in every build.
    *
    * A child which is also a subtype of another one (`case class C() extends Root with Nested`) is listed on its own,
    * so that it can be read under its own name, although `Enum.cases` leave it to the other one.
    */
  final protected def directSubtypesOf[A](enumm: Enum[A]): List[(String, ??<:[A])] =
    enumm.tpe.directChildrenInOrder(stableOrderOf(enumm.tpe)).getOrElse(Nil)

  /** The cases for [[directSubtypesOf]]: a child which is also a subtype of another one is written under its own name
    * when it is listed before that other one.
    */
  final protected def directCasesOf[A](enumm: Enum[A]): Enum.Cases[A] = {
    val children = directSubtypesOf(enumm).map(_._2)
    val listedBeforeSupertype = children.zipWithIndex.collect {
      case (child, index) if children.drop(index + 1).exists { other =>
            child.Underlying <:< other.Underlying && !(child.Underlying =:= other.Underlying)
          } =>
        child.Underlying.as_??
    }
    if (listedBeforeSupertype.isEmpty) enumCasesOf(enumm)
    else enumCasesOf(enumm).withCasesFor(listedBeforeSupertype)
  }

  /** `Enum.matchOn` for `cases` which are not grouped: `handle` gets the case and the value typed as its subtype.
    *
    * Fails when there are any [[remaindersOf]] `cases`.
    */
  final protected def matchOnSubtypes[A, B: Type](enumm: Enum[A], value: Expr[A], cases: Enum.Cases[A])(
      handle: (Enum.Case.Subtype[A], Expr_??<:[A]) => MIO[Expr[B]]
  ): MIO[Option[Expr[B]]] =
    enumm.matchOn[MIO, B](value, cases)(handleSubtype(handle))

  /** As [[matchOnSubtypes]], but reports the errors of all the subtypes instead of only the first one. */
  final protected def parMatchOnSubtypes[A, B: Type](enumm: Enum[A], value: Expr[A], cases: Enum.Cases[A])(
      handle: (Enum.Case.Subtype[A], Expr_??<:[A]) => MIO[Expr[B]]
  ): MIO[Option[Expr[B]]] =
    enumm.parMatchOn[MIO, B](value, cases)(handleSubtype(handle))

  private def handleSubtype[A, B](
      handle: (Enum.Case.Subtype[A], Expr_??<:[A]) => MIO[Expr[B]]
  ): Enum.Matched[A] => MIO[Expr[B]] = {
    case Enum.Matched.Subtype(subtype, _) if subtype.isRemainder =>
      failOnRemainder(subtype.tpe, "make it abstract, or provide an instance for it")
    case Enum.Matched.Subtype(subtype, value) => handle(subtype, value)
    case Enum.Matched.Group(group, _)         =>
      MIO.fail(new IllegalArgumentException(s"Expected a case for each subtype, got a group: $group"))
  }

  /** Fails the derivation, since a value could be an instance of one of [[remaindersOf]] the cases. */
  final protected def failOnRemainder[Out](remainder: ??<:[?], fix: String): MIO[Out] = {
    val err = new EnumCasesSupport.SealedClassIsNotAbstract(remainder.Underlying.prettyPrint, fix)
    Log.error(err.getMessage) >> MIO.fail(err)
  }
}

object EnumCasesSupport {

  /** Thrown (via `MIO.fail`) instead of generating a `match` which would fail at runtime. */
  final class SealedClassIsNotAbstract(typeName: String, fix: String)
      extends RuntimeException(
        s"The sealed class $typeName is not abstract, so a value can be an instance of $typeName itself rather than " +
          s"of one of its subtypes, and such an instance cannot be derived: $fix"
      )
      with scala.util.control.NoStackTrace
}
