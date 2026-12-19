package hearth.kindlings.derivation.compiletime

import hearth.MacroCommons

import scala.collection.immutable.ListMap

/** The values of the fields of a case class, for derivations which read every field (encoders, `Show`,
  * `Eq`/`Order`/`Hash`, `Semigroup`, `Functor`, `Cogen`, diffs, ...).
  *
  * A derivation reads only the fields which the code where it is expanded can access: a `private val` constructor
  * parameter of `case class C(a: Int, private val b: String)` is readable when the instance is derived inside `C` or
  * its companion object, and nowhere else. Elsewhere the derivation fails with an error naming the field and saying
  * where to derive the instance instead. It never reads such a field around its visibility (with
  * `Product.productElement`, or Hearth's `caseFieldValuesAt(instance, Anywhere)`), and never leaves it out: the encoder
  * would then write something else than the decoder reads.
  *
  * Mixed in through [[DerivationPolicy]], which every derivation macro bundle has.
  */
trait CaseFieldValuesSupport { this: MacroCommons =>

  /** `caseClass.caseFieldValuesAt(instance)`: every case field, read where the macro expands.
    *
    * Aborts the macro expansion with [[inaccessibleCaseFieldsReason]] when a case field is not accessible there. An
    * abort, not a failed `MIO`: field reads also run inside nested splices (polymorphic derivations), where a thrown
    * exception would reach the compiler as "exception during macro expansion", and on Scala 2 turn an implicit search
    * which merely tried a derivation (e.g. `Reducible[List]`) into a hard error instead of "not found".
    */
  protected def allCaseFieldValuesAt[A](caseClass: CaseClass[A], instance: Expr[A]): ListMap[String, Expr_??] = {
    inaccessibleCaseFieldsReason(caseClass).foreach { reason =>
      Environment.reportErrorAndAbort(s"Cannot derive the instance: $reason")
    }
    caseClass.caseFieldValuesAt(instance)
  }

  /** Why the case fields of `caseClass` cannot be read where the macro expands, or `None` if they all can.
    *
    * For derivations which read the fields some other way (e.g. at runtime through `Product`) and still have to refuse
    * the ones the user's code could not read.
    */
  protected def inaccessibleCaseFieldsReason[A](caseClass: CaseClass[A]): Option[String] = {
    implicit val A: Type[A] = caseClass.tpe
    val inaccessible = caseClass.caseFields.filterNot(_.isAvailable(AtCallSite))
    if (inaccessible.isEmpty) None
    else {
      val typeName = Type.plainPrint[A]
      val fields = inaccessible.map(field => declaredFieldName(field.name)).distinct
      val (visibility, where) = accessOf[A](inaccessible.head, typeName)
      val names = fields.map(name => s"`$name`").mkString(", ")
      val (fieldWord, isWord) = if (fields.sizeIs == 1) ("field", "is") else ("fields", "are")
      Some(
        s"the $fieldWord $names of $typeName $isWord $visibility, so not accessible where the instance is derived, " +
          s"and a derivation never reads a field around its visibility. Derive the instance $where, or provide the " +
          "instance yourself"
      )
    }
  }

  /** Why `member` (a method of `A` the derivation calls on an instance, e.g. a computed field) cannot be called where
    * the macro expands, or `None` if it can. `what` names the member for the user (e.g. "computed field").
    */
  protected def inaccessibleMemberReason[A: Type](member: Method, what: String): Option[String] =
    if (member.isAvailable(AtCallSite)) None
    else {
      val typeName = Type.plainPrint[A]
      val (visibility, where) = accessOf[A](member, typeName)
      Some(
        s"the $what `${member.name}` of $typeName is $visibility, so not accessible where the instance is derived, " +
          s"and a derivation never reads a member around its visibility. Derive the instance $where, or provide the " +
          "instance yourself"
      )
    }

  /** For polymorphic derivations (`Functor[F]`, ...) whose field reads run inside nested splices, where a failure
    * cannot be reported: aborts the macro expansion, before deriving anything, when `A` (e.g. `F[Any]`) or one of its
    * (transitive) subtypes is a case class with a field not accessible here.
    */
  protected def enforceAccessibleCaseFieldsOrAbort[A: Type]: Unit = {
    // Collections are derived as collections, not as sealed hierarchies (`::` has a `private[scala]` field).
    val IterableOnceT: Type[IterableOnce[Any]] = Type.of[IterableOnce[Any]]
    def reasonFor[T: Type](seen: Set[String]): Option[String] =
      if (Type[T] <:< IterableOnceT) None
      else
        CaseClass.parse[T].toOption.flatMap(inaccessibleCaseFieldsReason(_)).orElse {
          Type
            .directChildrenList[T]
            .toList
            .flatten
            .iterator
            .flatMap { case (_, child) =>
              import child.Underlying as Child
              val key = Type.plainPrint[Child]
              if (seen(key)) None else reasonFor[Child](seen + key)
            }
            .nextOption()
        }
    reasonFor[A](Set(Type.plainPrint[A])).foreach { reason =>
      Environment.reportErrorAndAbort(s"Cannot derive the instance: $reason")
    }
  }

  /** [[enforceAccessibleCaseFieldsOrAbort]] for `F[Any]`. */
  protected def enforceAccessibleCaseFieldsOfOrAbort[F[_]](ctor: Type.Ctor1[F]): Unit = {
    implicit val AnyT: Type[Any] = Type.of[Any]
    enforceAccessibleCaseFieldsOrAbort(using ctor.apply[Any])
  }

  /** [[enforceAccessibleCaseFieldsOrAbort]] for `F[Any, Any]`. */
  protected def enforceAccessibleCaseFieldsOfOrAbort2[F[_, _]](ctor: Type.Ctor2[F]): Unit = {
    implicit val AnyT: Type[Any] = Type.of[Any]
    enforceAccessibleCaseFieldsOrAbort(using ctor.apply[Any, Any])
  }

  /** On Scala 2 the case accessor of a non-public case field `b` is the synthetic `b$access$N`. */
  private def declaredFieldName(name: String): String = name.indexOf("$access$") match {
    case -1    => name
    case index => name.substring(0, index)
  }

  /** The field's visibility, and where it is accessible. The declared `val` decides: on Scala 2 the case accessor of a
    * non-public field is a public synthetic method.
    */
  private def accessOf[A: Type](caseField: Method, typeName: String): (String, String) = {
    val declared = Type[A].unsortedMethodsNamed(declaredFieldName(caseField.name)).headOption.getOrElse(caseField)
    (declared.privateWithin, declared.protectedWithin) match {
      case (Some(scope), _)          => (s"private[$scope]", s"inside `$scope`")
      case (_, Some(scope))          => (s"protected[$scope]", s"inside `$scope`")
      case _ if declared.isProtected => ("protected", s"inside $typeName or its companion object")
      case _                         => ("private", s"inside $typeName or its companion object")
    }
  }
}
object CaseFieldValuesSupport {

  /** A case field the derivation cannot read where it is expanded. */
  final class InaccessibleCaseField(reason: String)
      extends RuntimeException(s"Cannot derive the instance: $reason")
      with scala.util.control.NoStackTrace
}
