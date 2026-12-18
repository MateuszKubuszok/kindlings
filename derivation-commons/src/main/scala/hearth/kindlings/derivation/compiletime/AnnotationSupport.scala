package hearth.kindlings.derivation.compiletime

import hearth.MacroCommons
import hearth.std.*

/** Cross-platform access to annotations on constructor parameters and types, plus literal extraction from annotation
  * trees.
  *
  * As of Hearth issue #283, this is implemented entirely on top of Hearth's typed cross-platform annotation API
  * (`Parameter#annotationsOfType` / `Type#annotationsOfType` for `<:<` lookup, and
  * `Annotations.decodedConstructorArguments` for literal extraction). No platform-specific code is required — the
  * former `AnnotationSupportScala2` / `AnnotationSupportScala3` halves are obsolete.
  */
trait AnnotationSupport { this: MacroCommons & StdExtensions =>

  // ----- Lookup (was abstract / platform-specific; now shared via Hearth's typed annotation API) -----

  protected def findAnnotationOfType[Ann: Type](param: Parameter): Option[Expr[Ann]] =
    param.annotationsOfType[Ann].headOption

  protected def findTypeAnnotationOfType[Ann: Type, A: Type]: Option[Expr[Ann]] =
    Type[A].annotationsOfType[Ann].headOption

  protected def findAllAnnotationsOfType[Ann: Type](param: Parameter): List[Expr[Ann]] =
    param.annotationsOfType[Ann]

  protected def findAllTypeAnnotationsOfType[Ann: Type, A: Type]: List[Expr[Ann]] =
    Type[A].annotationsOfType[Ann]

  /** Collect ALL annotations on a parameter (regardless of type), as untyped spliceable expressions.
    *
    * Backed by Hearth's typed cross-platform `Parameter#annotations` (`List[Expr_??]`); each existential expression is
    * lowered to an [[UntypedExpr]] so callers can re-type it (e.g. `asTyped[Any]`) and splice it into generated code.
    */
  protected def allParamAnnotations(param: Parameter): List[UntypedExpr] =
    param.annotations.map(_.asUntyped)

  /** Collect ALL annotations on a type (regardless of type), as untyped spliceable expressions.
    *
    * Backed by Hearth's typed cross-platform `Type#annotations` (`List[Expr_??]`); each existential expression is
    * lowered to an [[UntypedExpr]] so callers can re-type it (e.g. `asTyped[Any]`) and splice it into generated code.
    */
  protected def allTypeAnnotations[A: Type]: List[UntypedExpr] =
    Type[A].annotations.map(_.asUntyped)

  // ----- Literal extraction from annotation constructor arguments (shared) -----

  /** The values of the annotation's constructor arguments, evaluated at compile time.
    *
    * An argument which cannot be evaluated (e.g. a `val` of the module being compiled) is an error, thrown as
    * [[AnnotationSupport.AnnotationArgumentNotEvaluated]] (which `MIO` turns into a failed derivation): returning
    * `None` would make the annotation look absent, and the derivation would silently ignore it
    * (kubuszok/kindlings#437).
    */
  private def decodedArgs[Ann](annotation: Expr[Ann]): List[Any] = {
    val args = Annotations.decodedConstructorArguments(annotation).getOrElse(Nil)
    args.collect { case Left(error) => error } match {
      case Nil    => args.collect { case Right(value) => value }
      case errors => throw new AnnotationSupport.AnnotationArgumentNotEvaluated(annotation.plainPrint, errors)
    }
  }

  protected def extractStringLiteralFromAnnotation[Ann](annotation: Expr[Ann]): Option[String] =
    decodedArgs(annotation) match {
      case List(value: String) => Some(value)
      case _                   => None
    }

  protected def extractIntLiteralFromAnnotation[Ann](annotation: Expr[Ann]): Option[Int] =
    decodedArgs(annotation) match {
      case List(value: Int) => Some(value)
      case _                => None
    }

  protected def extractTwoStringLiteralsFromAnnotation[Ann](annotation: Expr[Ann]): Option[(String, String)] =
    decodedArgs(annotation) match {
      case List(v1: String, v2: String) => Some((v1, v2))
      case _                            => None
    }

  protected def extractTwoIntLiteralsFromAnnotation[Ann](annotation: Expr[Ann]): Option[(Int, Int)] =
    decodedArgs(annotation) match {
      case List(v1: Int, v2: Int) => Some((v1, v2))
      case _                      => None
    }

  // ----- Public API (signatures unchanged; call sites unaffected) -----

  final def hasAnnotationType[Ann: Type](param: Parameter): Boolean =
    findAnnotationOfType[Ann](param).isDefined

  final def hasTypeAnnotation[Ann: Type, A: Type]: Boolean =
    findTypeAnnotationOfType[Ann, A].isDefined

  final def getAnnotationStringArg[Ann: Type](param: Parameter): Option[String] =
    findAnnotationOfType[Ann](param).flatMap(extractStringLiteralFromAnnotation)

  final def getAnnotationIntArg[Ann: Type](param: Parameter): Option[Int] =
    findAnnotationOfType[Ann](param).flatMap(extractIntLiteralFromAnnotation)

  final def getTypeAnnotationStringArg[Ann: Type, A: Type]: Option[String] =
    findTypeAnnotationOfType[Ann, A].flatMap(extractStringLiteralFromAnnotation)

  final def getTypeAnnotationIntArg[Ann: Type, A: Type]: Option[Int] =
    findTypeAnnotationOfType[Ann, A].flatMap(extractIntLiteralFromAnnotation)

  final def getAllAnnotationStringArgs[Ann: Type](param: Parameter): List[String] =
    findAllAnnotationsOfType[Ann](param).flatMap(extractStringLiteralFromAnnotation)

  final def getAllTypeAnnotationStringArgs[Ann: Type, A: Type]: List[String] =
    findAllTypeAnnotationsOfType[Ann, A].flatMap(extractStringLiteralFromAnnotation)

  final def getAnnotationTwoIntArgs[Ann: Type](param: Parameter): Option[(Int, Int)] =
    findAnnotationOfType[Ann](param).flatMap(extractTwoIntLiteralsFromAnnotation)

  final def getAllAnnotationTwoStringArgs[Ann: Type](param: Parameter): List[(String, String)] =
    findAllAnnotationsOfType[Ann](param).flatMap(extractTwoStringLiteralsFromAnnotation)

  final def getAllTypeAnnotationTwoStringArgs[Ann: Type, A: Type]: List[(String, String)] =
    findAllTypeAnnotationsOfType[Ann, A].flatMap(extractTwoStringLiteralsFromAnnotation)
}

object AnnotationSupport {

  /** An annotation whose argument cannot be evaluated at compile time: the derivation cannot honour it. */
  final class AnnotationArgumentNotEvaluated(annotation: String, errors: List[String])
      extends RuntimeException(
        s"The arguments of $annotation could not be evaluated at compile time, so the annotation cannot be used: " +
          s"${errors.mkString("; ")}. Use a literal, or a constant from a module compiled before this one."
      )
      with scala.util.control.NoStackTrace
}
