# Hearth (Scala 2): a member's annotations are empty until its signature is completed

Found while adding `@avroField` (kubuszok/kindlings#431). **Status: fixed in kubuszok/hearth#480** (Hearth
`0.4.6-63-gdc5786aa-SNAPSHOT` and later); the Kindlings workaround described below was removed.

On Scala 2, `UntypedMethod.annotations` / `annotationTypes` (and so `Method.annotations`) read `symbol.annotations`
without completing the symbol first. The annotations of a `def`/`val` in a class body are entered by the namer when the
member's signature is completed, so for a class defined in a file that the compiler type checks *after* the file
expanding the macro, the members report no annotations:

```scala
// AFile.scala (type checked first)
object Instances {
  val encoder = AvroEncoder.derived[Order] // the macro lists Order's methods and their annotations
}

// BFile.scala
case class Order(qty: Int, unitPrice: Int) {
  @avroField def total: Int = qty * unitPrice // reported without annotations unless `total`'s info is completed
}
```

In avro-derivation the schema (read first) missed the field while the encoder (which resolved the method's type before
reading it) saw it, so the encoder wrote past the end of the record (`ArrayIndexOutOfBoundsException` in
`GenericData.Record.put`). Seen only after a clean build (`test-jvm-2_13` on a fresh server): incremental compilation
had `Order` compiled already.

Former workaround in Kindlings (`SchemaForMacrosImpl.computedFieldsOf`): convert the candidate methods to typed ones and
resolve their signature (`arity`) before reading `annotationTypes`. The regression test is
`AvroBytecodeSizeSpec` (`AvroRuntimeNameInstances.orderEncoder`, derived in a file sorted before the one defining
`CfOrder`), which failed on a clean Scala 2.13 build without the workaround
before the Hearth fix and is kept as the regression test.

Hearth fix (#480): complete the symbol (`symbol.info` / `initialize`) in the Scala 2 `annotations` and
`annotationTypes` of `UntypedMethod` (and of parameters, if they have the same problem).
