package hearth.kindlings.derivation.compiletime

import hearth.MacroCommons
import hearth.std.*

/** Cross-platform access to annotations on constructor parameters and types, plus reading their arguments.
  *
  * As of Hearth issue #283, this is implemented entirely on top of Hearth's typed cross-platform annotation API
  * (`Parameter#annotationsOfType` / `Type#annotationsOfType` for `<:<` lookup, and `Annotations.parse` for reading
  * arguments by parameter name). No platform-specific code is required — the former `AnnotationSupportScala2` /
  * `AnnotationSupportScala3` halves are obsolete.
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

  // ----- Reading annotation arguments by parameter name (shared) -----

  /** The argument of the annotation's constructor parameter `name`, as written or left to its default, evaluated at
    * compile time with Hearth's `Annotations.parse`, so named, reordered and default arguments are read correctly.
    *
    * `None` if the constructor the annotation calls has no such parameter (e.g. `@sensitiveData()`, a secondary
    * constructor without `reason`). An argument which cannot be read (e.g. a `val` of the module being compiled) is an
    * error, thrown as [[AnnotationSupport.AnnotationArgumentNotEvaluated]] (which `MIO` turns into a failed
    * derivation): returning `None` would make the annotation look absent, and the derivation would silently ignore it
    * (kubuszok/kindlings#437).
    */
  protected def annotationArgument[Ann, A: Type](annotation: Expr[Ann], name: String): Option[A] = {
    def fail(error: String): Nothing =
      throw new AnnotationSupport.AnnotationArgumentNotEvaluated(annotation.plainPrint, List(error))
    Annotations.parse(annotation) match {
      case Left(error)                                       => fail(error)
      case Right(parsed) if !parsed.arguments.contains(name) => None
      case Right(parsed)                                     =>
        parsed.argument[A](name).flatMap(_.valueOrDefault).fold(fail, Some(_))
    }
  }

  private def stringArgument[Ann](annotation: Expr[Ann], name: String): Option[String] = {
    implicit val StringT: Type[String] = Type.of[String]
    annotationArgument[Ann, String](annotation, name)
  }

  private def intArgument[Ann](annotation: Expr[Ann], name: String): Option[Int] = {
    implicit val IntT: Type[Int] = Type.of[Int]
    annotationArgument[Ann, Int](annotation, name)
  }

  private def twoStringArguments[Ann](annotation: Expr[Ann], first: String, second: String): Option[(String, String)] =
    for {
      v1 <- stringArgument(annotation, first)
      v2 <- stringArgument(annotation, second)
    } yield (v1, v2)

  // ----- Public API: `argument` (and `first`/`second`) are the annotation's constructor parameter names -----

  final def hasAnnotationType[Ann: Type](param: Parameter): Boolean =
    findAnnotationOfType[Ann](param).isDefined

  final def hasTypeAnnotation[Ann: Type, A: Type]: Boolean =
    findTypeAnnotationOfType[Ann, A].isDefined

  final def getAnnotationStringArg[Ann: Type](param: Parameter, argument: String): Option[String] =
    findAnnotationOfType[Ann](param).flatMap(stringArgument(_, argument))

  final def getAnnotationIntArg[Ann: Type](param: Parameter, argument: String): Option[Int] =
    findAnnotationOfType[Ann](param).flatMap(intArgument(_, argument))

  final def getTypeAnnotationStringArg[Ann: Type, A: Type](argument: String): Option[String] =
    findTypeAnnotationOfType[Ann, A].flatMap(stringArgument(_, argument))

  final def getTypeAnnotationIntArg[Ann: Type, A: Type](argument: String): Option[Int] =
    findTypeAnnotationOfType[Ann, A].flatMap(intArgument(_, argument))

  final def getAllAnnotationStringArgs[Ann: Type](param: Parameter, argument: String): List[String] =
    findAllAnnotationsOfType[Ann](param).flatMap(stringArgument(_, argument))

  final def getAllTypeAnnotationStringArgs[Ann: Type, A: Type](argument: String): List[String] =
    findAllTypeAnnotationsOfType[Ann, A].flatMap(stringArgument(_, argument))

  final def getAllAnnotationTwoStringArgs[Ann: Type](
      param: Parameter,
      first: String,
      second: String
  ): List[(String, String)] =
    findAllAnnotationsOfType[Ann](param).flatMap(twoStringArguments(_, first, second))

  final def getAllTypeAnnotationTwoStringArgs[Ann: Type, A: Type](
      first: String,
      second: String
  ): List[(String, String)] =
    findAllTypeAnnotationsOfType[Ann, A].flatMap(twoStringArguments(_, first, second))

  // ----- Annotations on methods (e.g. a `def`/`val` of a class body read as a computed field) -----

  final def hasMethodAnnotation[Ann: Type](method: Method): Boolean =
    method.annotationsOfType[Ann].nonEmpty

  final def getMethodAnnotationStringArg[Ann: Type](method: Method, argument: String): Option[String] =
    method.annotationsOfType[Ann].headOption.flatMap(stringArgument(_, argument))

  final def getAllMethodAnnotationStringArgs[Ann: Type](method: Method, argument: String): List[String] =
    method.annotationsOfType[Ann].flatMap(stringArgument(_, argument))

  final def getAllMethodAnnotationTwoStringArgs[Ann: Type](
      method: Method,
      first: String,
      second: String
  ): List[(String, String)] =
    method.annotationsOfType[Ann].flatMap(twoStringArguments(_, first, second))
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
