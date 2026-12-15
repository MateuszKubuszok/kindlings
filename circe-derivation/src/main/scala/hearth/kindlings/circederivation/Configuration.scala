package hearth.kindlings.circederivation

final case class Configuration(
    transformMemberNames: String => String = identity,
    transformConstructorNames: String => String = identity,
    useDefaults: Boolean = false,
    discriminator: Option[String] = None,
    strictDecoding: Boolean = false,
    enumAsStrings: Boolean = false,
    unwrapValueClasses: Boolean = true,
    useIntermediateSumInstances: Boolean = true
) {

  def withTransformMemberNames(f: String => String): Configuration = copy(transformMemberNames = f)
  def withTransformConstructorNames(f: String => String): Configuration = copy(transformConstructorNames = f)
  def withSnakeCaseMemberNames: Configuration = copy(transformMemberNames = Configuration.snakeCase)
  def withKebabCaseMemberNames: Configuration = copy(transformMemberNames = Configuration.kebabCase)
  def withPascalCaseMemberNames: Configuration = copy(transformMemberNames = Configuration.pascalCase)
  def withScreamingSnakeCaseMemberNames: Configuration =
    copy(transformMemberNames = Configuration.screamingSnakeCase)
  def withSnakeCaseConstructorNames: Configuration = copy(transformConstructorNames = Configuration.snakeCase)
  def withKebabCaseConstructorNames: Configuration = copy(transformConstructorNames = Configuration.kebabCase)
  def withPascalCaseConstructorNames: Configuration = copy(transformConstructorNames = Configuration.pascalCase)
  def withScreamingSnakeCaseConstructorNames: Configuration =
    copy(transformConstructorNames = Configuration.screamingSnakeCase)
  def withDefaults: Configuration = copy(useDefaults = true)
  def withoutDefaults: Configuration = copy(useDefaults = false)
  def withDiscriminator(field: String): Configuration = copy(discriminator = Some(field))
  def withoutDiscriminator: Configuration = copy(discriminator = None)
  def withStrictDecoding: Configuration = copy(strictDecoding = true)
  def withoutStrictDecoding: Configuration = copy(strictDecoding = false)
  def withEnumAsStrings: Configuration = copy(enumAsStrings = true)
  def withoutEnumAsStrings: Configuration = copy(enumAsStrings = false)

  /** `AnyVal` case classes are coded as their single field's value (the Kindlings default). */
  def withValueClassUnwrapping: Configuration = copy(unwrapValueClasses = true)

  /** `AnyVal` case classes are coded as JSON objects, like any other case class, as upstream circe (Scala 3
    * `ConfiguredCodec`, circe-generic and circe-generic-extras) does: `{"value":5}` instead of `5`.
    */
  def withoutValueClassUnwrapping: Configuration = copy(unwrapValueClasses = false)

  /** A nested sealed trait (or abstract class) with a user-provided instance is coded with that instance, as one
    * subtype named after it (the Kindlings default, like circe's Scala 3 `ConfiguredCodec`).
    */
  def withIntermediateSumInstances: Configuration = copy(useIntermediateSumInstances = true)

  /** Nested sealed traits (and abstract classes) are always flattened to their leaves, ignoring the user-provided
    * instances of the intermediate sums, as circe-generic-extras (and circe-generic) on Scala 2 do: a leaf `Child` of
    * `sealed trait Parent extends GrandParent` is written and read as `"type":"Child"` (or `{"Child":{..}}`) by the
    * `GrandParent` codec, also when an `Encoder[Parent]`/`Decoder[Parent]` is in implicit scope.
    */
  def withoutIntermediateSumInstances: Configuration = copy(useIntermediateSumInstances = false)

  // Written out by hand (it is what the compiler would synthesize): Scala 2 does not synthesize a case class `copy`
  // when the class declares any other `copy`, and the deprecated overload below is needed for binary compatibility.
  def copy(
      transformMemberNames: String => String = this.transformMemberNames,
      transformConstructorNames: String => String = this.transformConstructorNames,
      useDefaults: Boolean = this.useDefaults,
      discriminator: Option[String] = this.discriminator,
      strictDecoding: Boolean = this.strictDecoding,
      enumAsStrings: Boolean = this.enumAsStrings,
      unwrapValueClasses: Boolean = this.unwrapValueClasses,
      useIntermediateSumInstances: Boolean = this.useIntermediateSumInstances
  ): Configuration = new Configuration(
    transformMemberNames,
    transformConstructorNames,
    useDefaults,
    discriminator,
    strictDecoding,
    enumAsStrings,
    unwrapValueClasses,
    useIntermediateSumInstances
  )

  /** The `copy` of Kindlings 0.4.x (without `useIntermediateSumInstances`, which keeps its value). */
  @deprecated(
    "kept for binary compatibility of code compiled against Kindlings 0.4.x; use copy with named arguments",
    "0.4.2"
  )
  def copy(
      transformMemberNames: String => String,
      transformConstructorNames: String => String,
      useDefaults: Boolean,
      discriminator: Option[String],
      strictDecoding: Boolean,
      enumAsStrings: Boolean,
      unwrapValueClasses: Boolean
  ): Configuration = new Configuration(
    transformMemberNames,
    transformConstructorNames,
    useDefaults,
    discriminator,
    strictDecoding,
    enumAsStrings,
    unwrapValueClasses,
    this.useIntermediateSumInstances
  )

  /** The constructor of Kindlings 0.4.x (without `useIntermediateSumInstances`, which gets its default). */
  @deprecated(
    "kept for binary compatibility of code compiled against Kindlings 0.4.x; use the primary constructor",
    "0.4.2"
  )
  def this(
      transformMemberNames: String => String,
      transformConstructorNames: String => String,
      useDefaults: Boolean,
      discriminator: Option[String],
      strictDecoding: Boolean,
      enumAsStrings: Boolean,
      unwrapValueClasses: Boolean
  ) = this(
    transformMemberNames,
    transformConstructorNames,
    useDefaults,
    discriminator,
    strictDecoding,
    enumAsStrings,
    unwrapValueClasses,
    true
  )
}
object Configuration {

  implicit val default: Configuration = Configuration()

  /** The `apply` of Kindlings 0.4.x (without `useIntermediateSumInstances`, which gets its default). */
  @deprecated(
    "kept for binary compatibility of code compiled against Kindlings 0.4.x; use apply with named arguments",
    "0.4.2"
  )
  def apply(
      transformMemberNames: String => String,
      transformConstructorNames: String => String,
      useDefaults: Boolean,
      discriminator: Option[String],
      strictDecoding: Boolean,
      enumAsStrings: Boolean,
      unwrapValueClasses: Boolean
  ): Configuration =
    new Configuration(
      transformMemberNames,
      transformConstructorNames,
      useDefaults,
      discriminator,
      strictDecoding,
      enumAsStrings,
      unwrapValueClasses,
      true
    )

  // Kept for source compatibility; the public versions live in `renaming`.
  private[circederivation] val snakeCase: String => String = renaming.snakeCase
  private[circederivation] val kebabCase: String => String = renaming.kebabCase
  private[circederivation] val pascalCase: String => String = renaming.pascalCase
  private[circederivation] val screamingSnakeCase: String => String = renaming.screamingSnakeCase
}
