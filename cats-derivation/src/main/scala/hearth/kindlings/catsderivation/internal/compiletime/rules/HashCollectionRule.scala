package hearth.kindlings.catsderivation.internal.compiletime
package rules

import hearth.MacroCommons
import hearth.fp.effect.*
import hearth.fp.syntax.*
import hearth.std.*

/** A collection field hashed element by element (it is not a sealed hierarchy: `::` has a `private[scala]` field, which
  * a derivation never reads).
  */
@scala.annotation.nowarn("msg=is never used")
trait HashCollectionRuleImpl {
  this: HashMacrosImpl & MacroCommons & StdExtensions =>

  object HashCollectionRule extends HashDerivationRule("Hash as collection") {
    def apply[A: HashCtx]: MIO[Rule.Applicability[Expr[Int]]] =
      Type[A] match {
        case IsCollection(isCollectionExist) =>
          import isCollectionExist.Underlying as Item
          implicit val IntType: Type[Int] = HashTypes.Int
          val xs = isCollectionExist.value.asIterable(hctx.value)
          LambdaBuilder
            .of1[Item]("item")
            .traverse(item => deriveHashRecursively[Item](using hctx.nest(item)))
            .map { builder =>
              val item = builder.build[Int]
              Rule.matched(Expr.quote {
                hearth.kindlings.catsderivation.internal.runtime.CollectionRuntime
                  .hash(Expr.splice(xs), Expr.splice(item))
              })
            }
        case _ =>
          MIO.pure(Rule.yielded(s"${Type[A].prettyPrint} is not a collection"))
      }
  }
}
