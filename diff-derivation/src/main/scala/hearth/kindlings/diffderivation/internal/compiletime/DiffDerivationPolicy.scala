package hearth.kindlings.diffderivation.internal.compiletime

import hearth.MacroCommons

// $COVERAGE-OFF$
trait DiffDerivationPolicy extends hearth.kindlings.derivation.compiletime.DerivationPolicy { this: MacroCommons =>
  override protected def derivationOptInImportHint: String =
    "import hearth.kindlings.diffderivation.policy.allowDerivationForDiffDerivation"
  override protected def derivationOptInMarker: Option[Expr_??] = {
    implicit val AllowDerivationT: Type[hearth.kindlings.diffderivation.AllowDerivation] =
      Type.of[hearth.kindlings.diffderivation.AllowDerivation]
    Expr.summonImplicit[hearth.kindlings.diffderivation.AllowDerivation].toOption.map(_.as_??)
  }
}
// $COVERAGE-ON$
