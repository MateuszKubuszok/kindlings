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

  /** `enumm.cases` in an order which is the same in every build.
    *
    * An expanded non-abstract sealed class can have instances which are none of its subtypes. If it is a case class,
    * they are handled like any other case class, under its own name (`Enum.Case.Subtype.isRemainder`). Derive it with
    * the rules for classes only: for the other ones it is still a sealed type, which would end up here again.
    */
  final protected def enumCasesOf[A](enumm: Enum[A]): Enum.Cases[A] =
    enumm
      .casesInOrder(stableOrderOf(enumm.tpe))
      .withRemainders(remainder =>
        if (isCaseClass(remainder)) Enum.RemainderPolicy.Handle else Enum.RemainderPolicy.Fail
      )

  private def isCaseClass(tpe: ??<:[?]): Boolean = CaseClass.parse(using tpe.Underlying).toOption.isDefined

  /** The subtypes that `cases` consist of, without the non-abstract sealed classes which are not supported: the code
    * which has no value to match on does not have to fail because of them.
    */
  final protected def supportedSubtypesOf[A](cases: Enum.Cases[A]): List[Enum.Case.Subtype[A]] =
    cases
      .withRemainders(remainder =>
        if (isCaseClass(remainder)) Enum.RemainderPolicy.Handle else Enum.RemainderPolicy.Skip
      )
      .subtypes

  /** [[supportedSubtypesOf]] with their simple names. */
  final protected def subtypesOf[A](cases: Enum.Cases[A]): List[(String, ??<:[A])] =
    supportedSubtypesOf(cases).map(subtype => (subtype.name, subtype.tpe))

  /** Whether `C` is in `cases` only because of the instances which are none of its subtypes. */
  final protected def isRemainderOf[A, C: Type](cases: Enum.Cases[A]): Boolean =
    cases.subtypes.exists(subtype => subtype.isRemainder && subtype.tpe.Underlying =:= Type[C])

  /** `enumm` with every nested sealed type expanded, whatever instances it has - unless one of the leaves is an
    * abstract type which is not sealed: the hierarchy has no known set of leaves then, so nothing is expanded.
    */
  final protected def leafCasesOf[A](enumm: Enum[A]): Enum.Cases[A] =
    if (enumm.exhaustiveChildren.isEmpty) directCasesOf(enumm) else enumCasesOf(enumm).expandAll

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
    * Fails when a value could be an instance of a non-abstract sealed class which is not supported. `None` when there
    * are no cases.
    */
  final protected def matchOnSubtypes[A, B: Type](enumm: Enum[A], value: Expr[A], cases: Enum.Cases[A])(
      handle: (Enum.Case.Subtype[A], Expr_??<:[A]) => MIO[Expr[B]]
  ): MIO[Option[Expr[B]]] =
    enumm.matchOn[MIO, B](value, cases)(handleSubtype(handle)).flatMap(matchedOrFailed(cases))

  /** As [[matchOnSubtypes]], but reports the errors of all the subtypes instead of only the first one. */
  final protected def parMatchOnSubtypes[A, B: Type](enumm: Enum[A], value: Expr[A], cases: Enum.Cases[A])(
      handle: (Enum.Case.Subtype[A], Expr_??<:[A]) => MIO[Expr[B]]
  ): MIO[Option[Expr[B]]] =
    enumm.parMatchOn[MIO, B](value, cases)(handleSubtype(handle)).flatMap(matchedOrFailed(cases))

  private def handleSubtype[A, B](
      handle: (Enum.Case.Subtype[A], Expr_??<:[A]) => MIO[Expr[B]]
  ): Enum.Matched[A] => MIO[Expr[B]] = {
    case Enum.Matched.Subtype(subtype, value) => handle(subtype, value)
    case Enum.Matched.Group(group, _)         =>
      MIO.fail(new IllegalArgumentException(s"Expected a case for each subtype, got a group: $group"))
  }

  private def matchedOrFailed[A, B](cases: Enum.Cases[A])(matched: Either[String, Expr[B]]): MIO[Option[Expr[B]]] =
    matched match {
      case Right(result)                   => MIO.pure(Some(result))
      case Left(_) if cases.toList.isEmpty => MIO.pure(None)
      case Left(reason)                    =>
        Log.error(reason) >> MIO.fail(new EnumCasesSupport.UnsupportedSealedClass(reason))
    }
}

object EnumCasesSupport {

  /** Thrown (via `MIO.fail`) instead of generating a `match` which would fail at runtime. */
  final class UnsupportedSealedClass(reason: String)
      extends RuntimeException(reason)
      with scala.util.control.NoStackTrace
}
