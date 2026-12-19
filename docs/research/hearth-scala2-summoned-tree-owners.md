# Scala 2: a summoned tree containing a nested macro expansion keeps the owners of the implicit search

Status: worked around in Kindlings (avro), not fixed in Hearth.

## Symptom

```scala
final case class GuItem(x: Int)
final case class GuPage[A](items: List[A])
object GuPage {
  implicit def pageEncoder[A](implicit e: AvroEncoder[A]): AvroEncoder[GuPage[A]] = ...
}
final case class GuHolder(p: GuPage[GuItem])

AvroEncoder.derived[GuHolder]   // also AvroSchemaFor.derived[GuHolder]
// Scala 2.13: Error while emitting ...: key not found: value sch
//             (or: key not found: lazy value encodeSchema_GuItem$macro$1$lzy)
```

Scala 3 compiles it. Kindlings 0.4.1 crashes the same way.

## What happens

1. The outer derivation summons `AvroEncoder[GuPage[GuItem]]` (Hearth `summonExprIgnoring`, i.e.
   `c.inferImplicitValue`). The compiler picks `GuPage.pageEncoder` and resolves its `AvroEncoder[GuItem]` with the
   implicit `AvroEncoder.derived[GuItem]` macro, so the found tree is
   `pageEncoder[GuItem]({ lazy val outerCfg = ...; lazy val encodeSchema_GuItem = ...; def encode_GuItem(...) = ...;
   { val sch = encodeSchema_GuItem; encoderInstanceWithSchema(sch, ...) } })`: a typed tree with local definitions
   whose symbols are owned by the owner of the implicit search (the definition containing the outer macro call, e.g.
   `val schema = AvroSchemaFor.derived[GuHolder]`).
2. The outer derivation splices that tree into its own code: inside the right-hand side of its cached
   `lazy val schema_GuHolder` (the schema), or of a cached instance `lazy val`. On Scala 2.13 a lazy val's right-hand
   side becomes a separate `lzycompute` method, but the nested `val sch` / `lazy val encodeSchema_GuItem` still name
   the old owner.
3. GenBCode looks the local up among the locals of the method it emits, does not find it, and crashes ("key not
   found"). Removing the local `val sch` only moves the crash to the next local of the nested expansion.

The same shape in ubjson (`UBJsonValueCodec`), diff (`Diff`) and fast-show-pretty (`FastShowPretty`), also with nested
expansions that have top-level `lazy val`s (a cached user instance of a field) and the user instance cached in a
`lazy val` of the outer instance, compiled on 2.13 and used the user's instance (checked with throwaway probes, not kept)
- so not every placement crashes; the avro one (inside a lazy val nested in an argument block) does.

## Possible Hearth fix (not implemented)

When a Scala 2 `Expr` produced by an implicit search (or any typed tree with definitions) is spliced into a quote, its
definitions should be re-owned to the owner at the splice site, e.g. `c.internal.changeOwner(tree,
c.internal.enclosingOwner, newOwner)` once the final tree is typechecked, or a pass in `runToExprOrFail` that fixes the
owners of definitions whose owner is the macro's enclosing owner but which sit under another definition. The splice
site's owner is not known while quoting (quotes are untyped until the final typecheck), so this needs a post-typecheck
pass.

## Kindlings workaround

`avro-derivation/src/main/scala-2/.../NotNestedInAvroDerivation.scala`: on Scala 2.13 the implicit `derived` macros of
`AvroEncoder`, `AvroDecoder` and `AvroSchemaFor` abort when another avro derivation is open (`c.openMacros`), so the
search for the user's instance fails and the rules complete it with `UserInstances.completeUserInstance` and instances
the outer derivation derives into its own cache (as circe and jsoniter-scala do, whose user instances need upstream type
classes). Reproducer: `avro-derivation/src/test/scala/hearth/kindlings/avroderivation/GenericUserInstanceSpec.scala`
(remove the `abortWhenNestedInAvroDerivation` calls to see the crash again).
