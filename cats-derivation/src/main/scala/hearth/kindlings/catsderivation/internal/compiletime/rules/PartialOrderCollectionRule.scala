package hearth.kindlings.catsderivation.internal.compiletime
package rules

import hearth.MacroCommons
import hearth.fp.effect.*
import hearth.fp.syntax.*
import hearth.std.*

/** A collection field compared element by element (it is not a sealed hierarchy: `::` has a `private[scala]` field,
  * which a derivation never reads).
  */
@scala.annotation.nowarn("msg=is never used")
trait PartialOrderCollectionRuleImpl {
  this: PartialOrderMacrosImpl & MacroCommons & StdExtensions =>

  object PartialOrderCollectionRule extends PartialOrderDerivationRule("PartialOrder as collection") {
    def apply[A: PartialOrderCtx]: MIO[Rule.Applicability[Expr[Double]]] =
      Type[A] match {
        case IsCollection(isCollectionExist) =>
          import isCollectionExist.Underlying as Item
          implicit val ResultType: Type[Double] = PartialOrderTypes.Double
          val xs = isCollectionExist.value.asIterable(poctx.x)
          val ys = isCollectionExist.value.asIterable(poctx.y)
          LambdaBuilder
            .of2[Item, Item]("ix", "iy")
            .traverse { case (ix, iy) =>
              derivePartialOrderRecursively[Item](using poctx.nest(ix, iy))
            }
            .map { builder =>
              val item = builder.build[Double]
              Rule.matched(Expr.quote {
                hearth.kindlings.catsderivation.internal.runtime.CollectionRuntime
                  .partialCompare(Expr.splice(xs), Expr.splice(ys), Expr.splice(item))
              })
            }
        case _ =>
          MIO.pure(Rule.yielded(s"${Type[A].prettyPrint} is not a collection"))
      }
  }
}
