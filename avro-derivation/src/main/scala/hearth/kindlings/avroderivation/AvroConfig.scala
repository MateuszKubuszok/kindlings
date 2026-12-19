package hearth.kindlings.avroderivation

/** The `decimal` logical type `BigDecimal` is encoded as (BYTES).
  *
  * A value with more decimal places than `scale` is rounded with `roundingMode` (as avro4s 4's `RoundingMode`); the
  * default, `UNNECESSARY`, rejects such a value with an `ArithmeticException` instead of rounding it.
  */
final case class DecimalConfig(precision: Int, scale: Int) {

  // Not a constructor parameter: adding one would change the binary signatures of this case class (`apply`, `copy`,
  // `unapply`) that code compiled against earlier versions links to.
  private var rounding: java.math.RoundingMode = java.math.RoundingMode.UNNECESSARY

  /** How a value with more decimal places than `scale` is rounded (default: `UNNECESSARY`, i.e. rejected). */
  def roundingMode: java.math.RoundingMode = rounding

  def withRoundingMode(roundingMode: java.math.RoundingMode): DecimalConfig = {
    val updated = new DecimalConfig(precision, scale)
    updated.rounding = roundingMode
    updated
  }

  def copy(precision: Int = this.precision, scale: Int = this.scale): DecimalConfig =
    new DecimalConfig(precision, scale).withRoundingMode(rounding)

  override def equals(other: Any): Boolean = other match {
    case that: DecimalConfig => precision == that.precision && scale == that.scale && rounding == that.rounding
    case _                   => false
  }
  override def hashCode: Int = (precision, scale, rounding).hashCode
  override def toString: String =
    if (rounding == java.math.RoundingMode.UNNECESSARY) s"DecimalConfig($precision,$scale)"
    else s"DecimalConfig($precision,$scale,$rounding)"
}

/** The precision of a timestamp encoded as an Avro `long` (the `timestamp-millis`, `timestamp-micros` or
  * `timestamp-nanos` logical type).
  */
sealed abstract class TimestampPrecision extends Product with Serializable
object TimestampPrecision {
  case object Millis extends TimestampPrecision
  case object Micros extends TimestampPrecision
  case object Nanos extends TimestampPrecision
}

/** Derivation configuration.
  *
  * Defaults match avro4s except where `docs/user-guide/feature-parity.md` documents a difference: `BigDecimal` is a
  * STRING (avro4s: `decimal(8, 2)`) and `OffsetDateTime` is a `timestamp-millis` long (avro4s: an ISO-8601 string).
  * [[AvroConfig.avro4sDefaults]] switches both to avro4s' behaviour.
  *
  * @param instantPrecision
  *   precision of `java.time.Instant` and `java.sql.Timestamp` (as avro4s: `Millis`)
  * @param localDateTimePrecision
  *   precision of `java.time.LocalDateTime` (as avro4s: `Nanos`)
  * @param offsetDateTimeAsIsoString
  *   encode `java.time.OffsetDateTime` as avro4s does: an ISO-8601 string with the `datetime-with-offset` logical type
  *   (default: a UTC `timestamp-millis` long, which drops the offset)
  * @param scalaDefaultsInSchema
  *   turn case class fields' Scala default values into Avro schema defaults, as avro4s does (default: on;
  *   `@avroDefault` and `@avroNoDefault` take precedence; [[withoutScalaDefaultsInSchema]] turns it off)
  */
final case class AvroConfig(
    namespace: Option[String] = None,
    transformFieldNames: String => String = identity,
    transformConstructorNames: String => String = identity,
    decimalConfig: Option[DecimalConfig] = None,
    instantPrecision: TimestampPrecision = TimestampPrecision.Millis,
    localDateTimePrecision: TimestampPrecision = TimestampPrecision.Nanos,
    offsetDateTimeAsIsoString: Boolean = false,
    scalaDefaultsInSchema: Boolean = true
) {

  def withNamespace(ns: String): AvroConfig = copy(namespace = Some(ns))
  def withTransformFieldNames(f: String => String): AvroConfig = copy(transformFieldNames = f)
  def withTransformConstructorNames(f: String => String): AvroConfig = copy(transformConstructorNames = f)
  def withSnakeCaseFieldNames: AvroConfig = copy(transformFieldNames = AvroConfig.snakeCase)
  def withKebabCaseFieldNames: AvroConfig = copy(transformFieldNames = AvroConfig.kebabCase)
  def withPascalCaseFieldNames: AvroConfig = copy(transformFieldNames = AvroConfig.pascalCase)
  def withDecimalConfig(precision: Int, scale: Int): AvroConfig =
    copy(decimalConfig = Some(DecimalConfig(precision, scale)))

  /** `BigDecimal` as a `decimal(precision, scale)`, rounding values with more decimal places than `scale` with
    * `roundingMode` (as avro4s 4's implicit `RoundingMode`) instead of rejecting them. The rounding mode also applies
    * to the fields annotated with `@avroScalePrecision`.
    */
  def withDecimalConfig(precision: Int, scale: Int, roundingMode: java.math.RoundingMode): AvroConfig =
    copy(decimalConfig = Some(DecimalConfig(precision, scale).withRoundingMode(roundingMode)))
      .withRoundingMode(roundingMode)

  // Not a constructor parameter, for the same reason as `DecimalConfig.roundingMode`: adding one would change the binary
  // signatures (`apply`, `copy`, `unapply`) that code compiled against earlier versions links to. `null`: not set.
  private var configRoundingMode: java.math.RoundingMode = null

  /** How every decimal is rounded when it has more decimal places than its scale: the `DecimalConfig`'s decimals and
    * the fields annotated with `@avroScalePrecision` (unless the annotation names its own rounding mode).
    *
    * It is the rounding mode set last with [[withRoundingMode]] or `withDecimalConfig(precision, scale, roundingMode)`;
    * without one, the `decimalConfig`'s own `roundingMode`; otherwise `UNNECESSARY` (as avro4s 4): such a value is
    * rejected with an `ArithmeticException` instead of being rounded.
    */
  def roundingMode: java.math.RoundingMode =
    if (configRoundingMode != null) configRoundingMode
    else
      decimalConfig match {
        case Some(dc) => dc.roundingMode
        case None     => java.math.RoundingMode.UNNECESSARY
      }

  /** Round every decimal with more decimal places than its scale with `roundingMode` (as avro4s 4's implicit
    * `RoundingMode`): the `DecimalConfig`'s decimals and the fields annotated with `@avroScalePrecision`, also when
    * there is no `DecimalConfig` (without one, a plain `BigDecimal` stays a STRING). It overrides the rounding mode of
    * the `DecimalConfig`, and `withDecimalConfig(precision, scale, roundingMode)` called after it overrides it.
    */
  def withRoundingMode(roundingMode: java.math.RoundingMode): AvroConfig = {
    val updated = copy()
    updated.configRoundingMode = roundingMode
    updated
  }

  // Not a constructor parameter, as `configRoundingMode`: binary compatibility.
  private var configDefaultsOnlyForMissingFields: Boolean = false

  /** Whether a field with a Scala default decodes to it only when the record has no such field
    * ([[withDefaultsOnlyForMissingFields]]); by default (as avro4s) also when its value cannot be decoded.
    */
  def defaultsOnlyForMissingFields: Boolean = configDefaultsOnlyForMissingFields

  /** A field with a Scala default decodes to it only when the record has no such field (data written with an older
    * schema). A value that cannot be decoded (a wrong type, `null`, a nested record with a bad field) fails the
    * decoding like for a field without a default, naming the field, instead of being replaced by the default
    * (kubuszok/kindlings#433). Off by default: avro4s uses the default in both cases.
    */
  def withDefaultsOnlyForMissingFields: AvroConfig = {
    val updated = copy()
    updated.configDefaultsOnlyForMissingFields = true
    updated
  }

  // Not constructor parameters, as `configRoundingMode`: binary compatibility. `null`: not set.
  private var configTransformTypeNames: String => String = null
  private var configRecordName: String = null
  private var configRecordDoc: String = null

  /** How the names of derived named types (records, enums, fixed) are transformed (default: `identity`). See
    * [[withTransformTypeNames]].
    */
  def transformTypeNames: String => String =
    if (configTransformTypeNames != null) configTransformTypeNames else AvroConfig.identityName

  /** Transform the name of every named type (record, enum, fixed) the derivation names itself: the type's name (with
    * its type arguments' names, `Envelope__Payload`), not a literal `@avroName` and not [[withRecordName]]. The
    * namespace is not part of the name (see [[withNamespace]]). Decoders match the subtypes of a sealed trait by the
    * transformed names, as the encoders write them.
    */
  def withTransformTypeNames(f: String => String): AvroConfig = {
    val updated = copy()
    updated.configTransformTypeNames = f
    updated
  }

  /** The name of the record of the type an instance is derived for (see [[withRecordName]]), if set. */
  def recordName: Option[String] = Option(configRecordName)

  /** The doc of the record of the type an instance is derived for (see [[withRecordDoc]]), if set. */
  def recordDoc: Option[String] = Option(configRecordDoc)

  /** Name the record of the type the instance is derived for: the `A` of `AvroSchemaFor.derived[A]`,
    * `AvroEncoder.derived[A]`, `AvroDecoder.derived[A]` or `AvroSchemaFor.schemaOf[A]`. It replaces the derived name
    * (and `@avroName`) of that type everywhere in the instance's schema, including a recursive type's references to
    * itself, and the encoder's records carry the renamed schema. Records of other types keep their names, even those of
    * the same type nested in another derived instance. The namespace is kept (the full name is `namespace.recordName`);
    * for an enum or a fixed root the name applies too, for a sealed trait (a union) it is ignored.
    *
    * A config with a record name is meant for one instance: other instances derived with it would get the same name.
    */
  def withRecordName(name: String): AvroConfig = {
    val updated = copy()
    updated.configRecordName = name
    updated
  }

  /** Document the record of the type the instance is derived for (see [[withRecordName]]), replacing its `@avroDoc`.
    * Only for a case class or a case object; ignored for other types (a sealed trait, an enum, a value type, a named
    * tuple).
    */
  def withRecordDoc(doc: String): AvroConfig = {
    val updated = copy()
    updated.configRecordDoc = doc
    updated
  }

  private[avroderivation] def transformTypeNamesOrNull: String => String = configTransformTypeNames
  private[avroderivation] def recordNameOrNull: String = configRecordName
  private[avroderivation] def recordDocOrNull: String = configRecordDoc

  def copy(
      namespace: Option[String] = this.namespace,
      transformFieldNames: String => String = this.transformFieldNames,
      transformConstructorNames: String => String = this.transformConstructorNames,
      decimalConfig: Option[DecimalConfig] = this.decimalConfig,
      instantPrecision: TimestampPrecision = this.instantPrecision,
      localDateTimePrecision: TimestampPrecision = this.localDateTimePrecision,
      offsetDateTimeAsIsoString: Boolean = this.offsetDateTimeAsIsoString,
      scalaDefaultsInSchema: Boolean = this.scalaDefaultsInSchema
  ): AvroConfig = {
    val updated = new AvroConfig(
      namespace,
      transformFieldNames,
      transformConstructorNames,
      decimalConfig,
      instantPrecision,
      localDateTimePrecision,
      offsetDateTimeAsIsoString,
      scalaDefaultsInSchema
    )
    updated.configRoundingMode = configRoundingMode
    updated.configDefaultsOnlyForMissingFields = configDefaultsOnlyForMissingFields
    updated.configTransformTypeNames = configTransformTypeNames
    updated.configRecordName = configRecordName
    updated.configRecordDoc = configRecordDoc
    updated
  }

  override def equals(other: Any): Boolean = other match {
    case that: AvroConfig =>
      namespace == that.namespace && transformFieldNames == that.transformFieldNames &&
      transformConstructorNames == that.transformConstructorNames && decimalConfig == that.decimalConfig &&
      instantPrecision == that.instantPrecision && localDateTimePrecision == that.localDateTimePrecision &&
      offsetDateTimeAsIsoString == that.offsetDateTimeAsIsoString &&
      scalaDefaultsInSchema == that.scalaDefaultsInSchema && configRoundingMode == that.configRoundingMode &&
      configDefaultsOnlyForMissingFields == that.configDefaultsOnlyForMissingFields &&
      configTransformTypeNames == that.configTransformTypeNames && configRecordName == that.configRecordName &&
      configRecordDoc == that.configRecordDoc
    case _ => false
  }
  override def hashCode: Int = (
    namespace,
    transformFieldNames,
    transformConstructorNames,
    decimalConfig,
    instantPrecision,
    localDateTimePrecision,
    offsetDateTimeAsIsoString,
    scalaDefaultsInSchema,
    configRoundingMode,
    configDefaultsOnlyForMissingFields,
    configTransformTypeNames,
    configRecordName,
    configRecordDoc
  ).hashCode
  override def toString: String = {
    val fields = scala.runtime.ScalaRunTime._toString(this)
    val extras =
      (if (configRoundingMode == null) Nil else List(s"roundingMode=$configRoundingMode")) ++
        (if (configDefaultsOnlyForMissingFields) List("defaultsOnlyForMissingFields=true") else Nil) ++
        (if (configTransformTypeNames == null) Nil else List(s"transformTypeNames=$configTransformTypeNames")) ++
        (if (configRecordName == null) Nil else List(s"recordName=$configRecordName")) ++
        (if (configRecordDoc == null) Nil else List(s"recordDoc=$configRecordDoc"))
    if (extras.isEmpty) fields else s"${fields.dropRight(1)},${extras.mkString(",")})"
  }

  /** Precision of `java.time.Instant` and `java.sql.Timestamp` (default: `Millis`, as avro4s). */
  def withInstantPrecision(precision: TimestampPrecision): AvroConfig = copy(instantPrecision = precision)

  /** Precision of `java.time.LocalDateTime` (default: `Nanos`, as avro4s). */
  def withLocalDateTimePrecision(precision: TimestampPrecision): AvroConfig = copy(localDateTimePrecision = precision)

  /** Encode `java.time.OffsetDateTime` as avro4s does: an ISO-8601 string (`datetime-with-offset` logical type). */
  def withOffsetDateTimeAsIsoString: AvroConfig = copy(offsetDateTimeAsIsoString = true)

  /** Turn Scala default values of case class fields into Avro schema defaults, as avro4s does. */
  def withScalaDefaultsInSchema: AvroConfig = copy(scalaDefaultsInSchema = true)

  /** Whether Scala default values of case class fields become Avro schema defaults (default: `true`, as avro4s):
    * `withScalaDefaultsInSchema(false)` is [[withoutScalaDefaultsInSchema]].
    */
  def withScalaDefaultsInSchema(enabled: Boolean): AvroConfig = copy(scalaDefaultsInSchema = enabled)

  /** Only `@avroDefault` becomes a schema default; Scala default values are used only when decoding. */
  def withoutScalaDefaultsInSchema: AvroConfig = copy(scalaDefaultsInSchema = false)
}
object AvroConfig {

  implicit val default: AvroConfig = AvroConfig()

  /** avro4s' behaviour where Kindlings' defaults differ (see the class documentation): `BigDecimal` as
    * `decimal(precision = 8, scale = 2)` and `OffsetDateTime` as an ISO-8601 string.
    */
  def avro4sDefaults: AvroConfig = AvroConfig(
    decimalConfig = Some(DecimalConfig(precision = 8, scale = 2)),
    offsetDateTimeAsIsoString = true
  )

  private[avroderivation] val identityName: String => String = name => name

  private[avroderivation] val snakeCase: String => String = { s =>
    val sb = new StringBuilder
    var i = 0
    while (i < s.length) {
      val c = s.charAt(i)
      if (c.isUpper) {
        if (i > 0) sb.append('_')
        sb.append(c.toLower)
      } else sb.append(c)
      i += 1
    }
    sb.toString
  }

  private[avroderivation] val kebabCase: String => String = { s =>
    val sb = new StringBuilder
    var i = 0
    while (i < s.length) {
      val c = s.charAt(i)
      if (c.isUpper) {
        if (i > 0) sb.append('-')
        sb.append(c.toLower)
      } else sb.append(c)
      i += 1
    }
    sb.toString
  }

  private[avroderivation] val pascalCase: String => String = { s =>
    if (s.isEmpty) s
    else s.charAt(0).toUpper.toString + s.substring(1)
  }
}
