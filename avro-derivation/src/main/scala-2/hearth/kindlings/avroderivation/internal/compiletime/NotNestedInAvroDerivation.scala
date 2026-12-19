package hearth.kindlings.avroderivation
package internal.compiletime

import hearth.MacroCommonsScala2

/** Scala 2.13: the implicit `derived` macros are not expanded inside another Kindlings avro derivation.
  *
  * A derivation searches the user's instances of the types it meets. A user's generic instance (`implicit def
  * enc[A](implicit e: AvroEncoder[A]): AvroEncoder[Page[A]]`) would get its `AvroEncoder[Item]` from the implicit
  * `AvroEncoder.derived[Item]`, and the found tree would then contain that whole nested macro expansion, with its local
  * definitions (the `lazy val`s of its cache). Placed in the outer instance, these definitions keep the owner of the
  * implicit search, which crashes the compiler's back end ("Error while emitting ...: key not found: lazy value ...").
  *
  * So the nested expansion fails, the search for the user's instance with it, and the outer derivation completes the
  * user's instance with instances it derives itself, in its own cache (`UserInstances.completeUserInstance`), as for
  * circe and jsoniter-scala, whose user instances need the upstream type classes.
  */
private[compiletime] trait NotNestedInAvroDerivation { this: MacroCommonsScala2 =>

  protected def abortWhenNestedInAvroDerivation(macroName: String): Unit = {
    // The owners this expansion is typed in: a derivation nested in an outer one (an implicit argument the compiler
    // inserted while the outer one searched for an instance, or code the outer one type checks) is typed in the owner of
    // the outer one or in definitions within it. A `derived` written in the user's code that is type checked while
    // another derivation is open (e.g. a companion's untyped `implicit val enc = AvroEncoder.derived[A]`, whose type the
    // outer search needs) is typed in its own definition, outside of the outer one: it expands as usual.
    val owners: List[Any] = {
      def chain(symbol: c.Symbol): List[Any] =
        if (symbol == null || symbol == c.universe.NoSymbol) Nil else symbol :: chain(symbol.owner)
      chain(c.internal.enclosingOwner)
    }
    val nested = c.openMacros.exists { open =>
      (open.macroApplication ne c.macroApplication) && {
        val symbol = open.macroApplication.symbol
        symbol != null && symbol.fullName.startsWith("hearth.kindlings.avroderivation.") &&
        owners.contains(open.internal.enclosingOwner)
      }
    }
    if (nested)
      c.abort(
        c.enclosingPosition,
        s"$macroName is not expanded inside another Kindlings avro derivation on Scala 2.13: that derivation derives " +
          "the instance itself"
      )
  }
}
