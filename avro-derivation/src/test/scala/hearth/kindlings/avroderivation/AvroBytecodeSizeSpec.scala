package hearth.kindlings.avroderivation

import hearth.MacroSuite

/** Instances for a 100-field record with defaults, derived in a class of their own so their bytecode can be measured.
  */
object AvroWideInstances {
  val schemaFor: AvroSchemaFor[WideDefaults] = AvroSchemaFor.derived[WideDefaults]
  val encoder: AvroEncoder[WideDefaults] = AvroEncoder.derived[WideDefaults]
  val decoder: AvroDecoder[WideDefaults] = AvroDecoder.derived[WideDefaults]

  // `config` is a parameter: the macros cannot evaluate it and read it at runtime
  def encoderWith(config: AvroConfig): AvroEncoder[WideDefaults] = {
    implicit val runtimeConfig: AvroConfig = config
    AvroEncoder.derived[WideDefaults]
  }
  def decoderWith(config: AvroConfig): AvroDecoder[WideDefaults] = {
    implicit val runtimeConfig: AvroConfig = config
    AvroDecoder.derived[WideDefaults]
  }
}

/** Instances exercising the paths added for avro4s parity (see `AvroAvro4sParitySpec`): renamed ENUM symbols, fields
  * moved to another namespace, FIXED strings and value classes, fields read through `Product`.
  */
object AvroParityInstances {
  val shipEncoder: AvroEncoder[PaShip] = AvroEncoder.derived[PaShip]
  val shipDecoder: AvroDecoder[PaShip] = AvroDecoder.derived[PaShip]
  val namespacedEncoder: AvroEncoder[PaNamespaced] = AvroEncoder.derived[PaNamespaced]
  val namespacedDecoder: AvroDecoder[PaNamespaced] = AvroDecoder.derived[PaNamespaced]
  val fixedEncoder: AvroEncoder[PaFixedValues] = AvroEncoder.derived[PaFixedValues]
  val fixedDecoder: AvroDecoder[PaFixedValues] = AvroDecoder.derived[PaFixedValues]
  val privateEncoder: AvroEncoder[PaPrivate] = PaPrivate.encoder
  val privateDecoder: AvroDecoder[PaPrivate] = AvroDecoder.derived[PaPrivate]
}

/** A config which is a val of this module: the macros read it at runtime. */
object AvroRuntimeNameConfigs {
  implicit val prefixed: AvroConfig = AvroConfig.default.withTransformTypeNames("x_" + _)
  val emptyClassesDecoder: AvroDecoder[ManyEmptyClasses409] = AvroDecoder.derived[ManyEmptyClasses409]
}

/** Instances using the paths added for kubuszok/kindlings#431: computed fields, and names chosen at runtime (with the
  * config only known at runtime: the subtypes' derived names are matched against the record's name mapped back).
  */
object AvroRuntimeNameInstances {
  val orderEncoder: AvroEncoder[CfOrder] = AvroEncoder.derived[CfOrder]
  val orderDecoder: AvroDecoder[CfOrder] = AvroDecoder.derived[CfOrder]
  val emptyClassesDecoder: AvroDecoder[ManyEmptyClasses409] = AvroRuntimeNameConfigs.emptyClassesDecoder
  def treeEncoderWith(config: AvroConfig): AvroEncoder[RnTree] = {
    implicit val parameterConfig: AvroConfig = config
    AvroEncoder.derived[RnTree]
  }
}

/** Guards against generated methods too large to be JIT-compiled (see `docs/research/generated-code-audit-2026-11.md`).
  */
final class AvroBytecodeSizeSpec extends MacroSuite {

  test("no method of the instances derived for a 100-field record exceeds HotSpot's JIT limit") {
    val sizes = BytecodeSizes.methodSizes(AvroWideInstances.getClass)
    assert(sizes.map(_._3).sum > 10000, s"expected the derived instances' code, got: $sizes")
    val huge = sizes.filter(_._3 > BytecodeSizes.HugeMethodLimit)
    assert(huge.isEmpty, s"methods larger than ${BytecodeSizes.HugeMethodLimit} B: ${huge.mkString(", ")}")
  }

  test("no method of the instances using the avro4s-parity paths exceeds HotSpot's JIT limit") {
    val sizes = BytecodeSizes.methodSizes(AvroParityInstances.getClass)
    assert(sizes.map(_._3).sum > 1000, s"expected the derived instances' code, got: $sizes")
    val huge = sizes.filter(_._3 > BytecodeSizes.HugeMethodLimit)
    assert(huge.isEmpty, s"methods larger than ${BytecodeSizes.HugeMethodLimit} B: ${huge.mkString(", ")}")
  }

  test("no method of the instances with computed fields and runtime names exceeds HotSpot's JIT limit") {
    val sizes = BytecodeSizes.methodSizes(AvroRuntimeNameInstances.getClass) ++
      BytecodeSizes.methodSizes(AvroRuntimeNameConfigs.getClass)
    assert(sizes.map(_._3).sum > 1000, s"expected the derived instances' code, got: $sizes")
    // The initialiser of the union of the 130 records (a list of 130 schemas) is ~8400 B with any config, also for
    // `ManyEmptyClasses409Instances` (which no guard measures): it runs once per instance. The decoder's dispatch on
    // the (mapped back) record names is what this guards.
    val huge = sizes
      .filterNot(_._2.startsWith("schema_hearth_kindlings_avroderivation_ManyEmptyClasses409$"))
      .filter(_._3 > BytecodeSizes.HugeMethodLimit)
    assert(huge.isEmpty, s"methods larger than ${BytecodeSizes.HugeMethodLimit} B: ${huge.mkString(", ")}")
  }

  test("the instances work") {
    val decoder = AvroRuntimeNameInstances.emptyClassesDecoder
    val k7 = new org.apache.avro.generic.GenericData.Record(
      decoder.schema.getTypes.toArray.toList.map(_.asInstanceOf[org.apache.avro.Schema]).find(_.getName == "x_K7").get
    )
    decoder.decode(k7) ==> ManyEmptyClasses409.K7()
    AvroRuntimeNameInstances.treeEncoderWith(AvroConfig.default.withRecordName("T")).schema.getName ==> "T"
    val order = CfOrder("a", 1, 2)
    AvroRuntimeNameInstances.orderDecoder.decode(AvroRuntimeNameInstances.orderEncoder.encode(order)) ==> order

    val value = WideDefaults(f0 = Some("x"), f1 = 1, f99 = 5L)
    val runtimeConfig = AvroConfig.default
    AvroIO.fromBinary(AvroIO.toBinary(value)(AvroWideInstances.encoder))(AvroWideInstances.decoder) ==> value
    val bytes = AvroIO.toBinary(value)(AvroWideInstances.encoderWith(runtimeConfig))
    AvroIO.fromBinary(bytes)(AvroWideInstances.decoderWith(runtimeConfig)) ==> value
    AvroWideInstances.schemaFor.schema ==> AvroWideInstances.encoder.schema
  }
}
