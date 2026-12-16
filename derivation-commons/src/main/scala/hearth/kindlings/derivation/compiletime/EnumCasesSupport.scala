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

  /** The subtypes (with their simple names) that `cases` consist of.
    *
    * In the order of the children, while `cases` are in the order in which they have to be matched, which for a union
    * type is a different one. Instances of an expanded non-abstract sealed class, which are none of its subtypes, are
    * left out: there is no name which they could be written under.
    */
  final protected def subtypesOf[A](enumm: Enum[A], cases: Enum.Cases[A]): List[(String, ??<:[A])] = {
    val subtypes = cases.toList.flatMap(_.subtypes.toList).filterNot(_.isRemainder).map(s => (s.name, s.tpe))
    if (!enumm.tpe.isUnionType) subtypes
    else {
      val members = enumm.directChildren.values.toVector
      subtypes.sortBy { case (_, subtype) => members.indexWhere(subtype.Underlying <:< _.Underlying) }
    }
  }

  /** The subtypes left after expanding every nested sealed type, whatever instances it has - or, if one of them is an
    * abstract type which is not sealed (so the hierarchy has no known set of leaves), only [[directSubtypesOf]].
    */
  final protected def leafSubtypesOf[A](enumm: Enum[A]): List[(String, ??<:[A])] =
    if (enumm.exhaustiveChildren.isEmpty) directSubtypesOf(enumm)
    else
      subtypesOf(enumm, enumCasesOf(enumm).expandAll).flatMap { case leaf @ (_, subtype) =>
        import subtype.Underlying as Subtype
        // `expandAll` leaves Java enums as they are (one can be nested only in a union type).
        val isNestedJavaEnum = Type[Subtype].isJavaEnum && SingletonValue.unapply(Type[Subtype]).isEmpty
        if (!isNestedJavaEnum) List(leaf)
        else
          Enum.parse[Subtype].toOption.fold(List(leaf)) { javaEnum =>
            directSubtypesOf(javaEnum).map { case (name, constant) =>
              (name, constant.Underlying.asInstanceOf[Type[A]].as_??<:[A])
            }
          }
      }

  /** Whether `C` is a nested sealed type which `Enum.Cases.expandWhere` could expand. */
  final protected def isNestedSum[C: Type]: Boolean =
    Type[C].isSealed && !Type[C].isObject && !Type[C].isVal && !Type[C].isJavaEnum && !Type[C].isEnumeration &&
      SingletonValue.unapply(Type[C]).isEmpty && Enum.parse[C].toOption.isDefined

  /** All the direct children, in an order which is the same in every build.
    *
    * A child which is also a subtype of another one (`case class C() extends Root with Nested`) is listed on its own, so
    * that it can be read under its own name, although `Enum.cases` leave it to the other one.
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

  /** `Enum.matchOn` for `cases` which are not grouped: `handle` gets the name of the subtype and the value typed as it.
    *
    * An instance of an expanded non-abstract sealed class, which is none of its subtypes, is a `MatchError` (see
    * [[subtypesOf]]).
    */
  final protected def matchOnSubtypes[A, B: Type](enumm: Enum[A], value: Expr[A], cases: Enum.Cases[A])(
      handle: (String, Expr_??<:[A]) => MIO[Expr[B]]
  ): MIO[Option[Expr[B]]] =
    enumm.matchOn[MIO, B](value, cases)(handleSubtype(enumm, handle))

  /** As [[matchOnSubtypes]], but reports the errors of all the subtypes instead of only the first one. */
  final protected def parMatchOnSubtypes[A, B: Type](enumm: Enum[A], value: Expr[A], cases: Enum.Cases[A])(
      handle: (String, Expr_??<:[A]) => MIO[Expr[B]]
  ): MIO[Option[Expr[B]]] =
    enumm.parMatchOn[MIO, B](value, cases)(handleSubtype(enumm, handle))

  private def handleSubtype[A, B: Type](
      enumm: Enum[A],
      handle: (String, Expr_??<:[A]) => MIO[Expr[B]]
  ): Enum.Matched[A] => MIO[Expr[B]] = {
    // `withCasesFor` names the cases on its own, which might be a different name than the one of the child.
    lazy val children = directSubtypesOf(enumm)
    def nameOf(subtype: Enum.Case.Subtype[A]): String =
      if (children.exists(_._1 == subtype.name)) subtype.name
      else children.find(_._2.Underlying =:= subtype.tpe.Underlying).fold(subtype.name)(_._1)

    (matched: Enum.Matched[A]) =>
      matched match {
        case Enum.Matched.Subtype(subtype, value) if subtype.isRemainder =>
          import value.{Underlying as Remainder, value as remainder}
          MIO.pure(matchError[Remainder, B](remainder))
        case Enum.Matched.Subtype(subtype, value) => handle(nameOf(subtype), value)
        case Enum.Matched.Group(group, _)         =>
          MIO.fail(new IllegalArgumentException(s"Expected a case for each subtype, got a group: $group"))
      }
  }

  private def matchError[Remainder: Type, B: Type](value: Expr[Remainder]): Expr[B] =
    Expr.quote[B](throw new MatchError(Expr.splice(value)))
}
