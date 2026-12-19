package hearth.kindlings.explicitnulls

// The derivations of DerivedInstances.scala with non-default configurations (discriminators, defaults, strict or
// accumulating decoding, wrapped subtypes, ...), whose code paths the default configuration does not reach.

object CirceWithOptions {
  import hearth.kindlings.circederivation.*
  given Configuration =
    Configuration.default.withDiscriminator("type").withDefaults.withStrictDecoding.withSnakeCaseMemberNames
  val encItem: io.circe.Encoder[Item] = KindlingsEncoder.derived[Item]
  val decItem: io.circe.Decoder[Item] = KindlingsDecoder.derived[Item]
  val encCollections: io.circe.Encoder[Collections] = KindlingsEncoder.derived[Collections]
  val decCollections: io.circe.Decoder[Collections] = KindlingsDecoder.derived[Collections]
  val encShape: io.circe.Encoder[Shape] = KindlingsEncoder.derived[Shape]
  val decShape: io.circe.Decoder[Shape] = KindlingsDecoder.derived[Shape]
  val encEverything: io.circe.Encoder[Everything] = KindlingsEncoder.derived[Everything]
  val decEverything: io.circe.Decoder[Everything] = KindlingsDecoder.derived[Everything]
}

object JsoniterWithOptions {
  import hearth.kindlings.jsoniterderivation.*
  given JsoniterConfig = JsoniterConfig.default
    .withDiscriminator("type")
    .withAlwaysEmitDiscriminator
    .withCheckFieldDuplication
    .withTransientNone
    .withTransientEmpty
    .withTransientDefault
    .withSkipUnexpectedFields(false)
    .withRequireDiscriminatorFirst(false)
    .withMapAsArray
  val codecItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Item] = KindlingsJsonValueCodec.derived[Item]
  val codecCollections: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Collections] =
    KindlingsJsonValueCodec.derived[Collections]
  val codecShape: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Shape] =
    KindlingsJsonValueCodec.derived[Shape]
  val codecEverything: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Everything] =
    KindlingsJsonValueCodec.derived[Everything]
}

object JsoniterCirceLikeWithOptions {
  import hearth.kindlings.jsoniterderivation.*
  given JsoniterConfig = JsoniterConfig.default.withCirceLikeObjectEncoding.withSkipNestedOptionValues
  val codecItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Item] = KindlingsJsonValueCodec.derived[Item]
  val codecCollections: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Collections] =
    KindlingsJsonValueCodec.derived[Collections]
  val codecShape: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Shape] =
    KindlingsJsonValueCodec.derived[Shape]
  val codecEverything: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Everything] =
    KindlingsJsonValueCodec.derived[Everything]
}

object UbjsonWithOptions {
  import hearth.kindlings.ubjsonderivation.*
  given UBJsonConfig = UBJsonConfig.default
    .withDiscriminator("type")
    .withCheckFieldDuplication
    .withTransientNone
    .withTransientEmpty
    .withTransientDefault
    .withSkipUnexpectedFields(false)
    .withRequireDiscriminatorFirst(false)
  val codecItem: UBJsonValueCodec[Item] = UBJsonValueCodec.derived[Item]
  val codecCollections: UBJsonValueCodec[Collections] = UBJsonValueCodec.derived[Collections]
  val codecShape: UBJsonValueCodec[Shape] = UBJsonValueCodec.derived[Shape]
  val codecEverything: UBJsonValueCodec[Everything] = UBJsonValueCodec.derived[Everything]
}

object YamlWithOptions {
  import hearth.kindlings.yamlderivation.*
  given YamlConfig =
    YamlConfig.default.withDiscriminator("type").withAccumulatingErrors.withUseDefaults.withEmptyCollectionsAsFlow
  val encItem: org.virtuslab.yaml.YamlEncoder[Item] = KindlingsYamlEncoder.derived[Item]
  val decItem: org.virtuslab.yaml.YamlDecoder[Item] = KindlingsYamlDecoder.derived[Item]
  val encCollections: org.virtuslab.yaml.YamlEncoder[Collections] = KindlingsYamlEncoder.derived[Collections]
  val decCollections: org.virtuslab.yaml.YamlDecoder[Collections] = KindlingsYamlDecoder.derived[Collections]
  val encShape: org.virtuslab.yaml.YamlEncoder[Shape] = KindlingsYamlEncoder.derived[Shape]
  val decShape: org.virtuslab.yaml.YamlDecoder[Shape] = KindlingsYamlDecoder.derived[Shape]
  val encEverything: org.virtuslab.yaml.YamlEncoder[Everything] = KindlingsYamlEncoder.derived[Everything]
  val decEverything: org.virtuslab.yaml.YamlDecoder[Everything] = KindlingsYamlDecoder.derived[Everything]
}

object YamlWrappedWithOptions {
  import hearth.kindlings.yamlderivation.*
  given YamlConfig = YamlConfig.default.withWrappedSubtypes
  val encItem: org.virtuslab.yaml.YamlEncoder[Item] = KindlingsYamlEncoder.derived[Item]
  val decItem: org.virtuslab.yaml.YamlDecoder[Item] = KindlingsYamlDecoder.derived[Item]
  val encCollections: org.virtuslab.yaml.YamlEncoder[Collections] = KindlingsYamlEncoder.derived[Collections]
  val decCollections: org.virtuslab.yaml.YamlDecoder[Collections] = KindlingsYamlDecoder.derived[Collections]
  val encShape: org.virtuslab.yaml.YamlEncoder[Shape] = KindlingsYamlEncoder.derived[Shape]
  val decShape: org.virtuslab.yaml.YamlDecoder[Shape] = KindlingsYamlDecoder.derived[Shape]
  val encEverything: org.virtuslab.yaml.YamlEncoder[Everything] = KindlingsYamlEncoder.derived[Everything]
  val decEverything: org.virtuslab.yaml.YamlDecoder[Everything] = KindlingsYamlDecoder.derived[Everything]
}

object XmlWithOptions {
  import hearth.kindlings.xmlderivation.*
  given XmlConfig = XmlConfig.default.withDiscriminator("type").withTransientNone.withTransientEmpty.withUseDefaults
  val encItem: KindlingsXmlEncoder[Item] = KindlingsXmlEncoder.derived[Item]
  val decItem: KindlingsXmlDecoder[Item] = KindlingsXmlDecoder.derived[Item]
  val encCollections: KindlingsXmlEncoder[Collections] = KindlingsXmlEncoder.derived[Collections]
  val decCollections: KindlingsXmlDecoder[Collections] = KindlingsXmlDecoder.derived[Collections]
  val encShape: KindlingsXmlEncoder[Shape] = KindlingsXmlEncoder.derived[Shape]
  val decShape: KindlingsXmlDecoder[Shape] = KindlingsXmlDecoder.derived[Shape]
  val encEverything: KindlingsXmlEncoder[Everything] = KindlingsXmlEncoder.derived[Everything]
  val decEverything: KindlingsXmlDecoder[Everything] = KindlingsXmlDecoder.derived[Everything]
}

object XmlAttributesWithOptions {
  import hearth.kindlings.xmlderivation.*
  given XmlConfig = XmlConfig.default.withAttributesByDefault
  val encItem: KindlingsXmlEncoder[Item] = KindlingsXmlEncoder.derived[Item]
  val decItem: KindlingsXmlDecoder[Item] = KindlingsXmlDecoder.derived[Item]
  val encCollections: KindlingsXmlEncoder[Collections] = KindlingsXmlEncoder.derived[Collections]
  val decCollections: KindlingsXmlDecoder[Collections] = KindlingsXmlDecoder.derived[Collections]
  val encShape: KindlingsXmlEncoder[Shape] = KindlingsXmlEncoder.derived[Shape]
  val decShape: KindlingsXmlDecoder[Shape] = KindlingsXmlDecoder.derived[Shape]
  val encEverything: KindlingsXmlEncoder[Everything] = KindlingsXmlEncoder.derived[Everything]
  val decEverything: KindlingsXmlDecoder[Everything] = KindlingsXmlDecoder.derived[Everything]
}

object PureconfigWithOptions {
  import hearth.kindlings.pureconfigderivation.*
  given PureConfig = PureConfig.default.withDiscriminator("type").withUseDefaults.withStrictDecoding
  val readerItem: pureconfig.ConfigReader[Item] = KindlingsConfigReader.derived[Item]
  val writerItem: pureconfig.ConfigWriter[Item] = KindlingsConfigWriter.derived[Item]
  val readerCollections: pureconfig.ConfigReader[Collections] = KindlingsConfigReader.derived[Collections]
  val writerCollections: pureconfig.ConfigWriter[Collections] = KindlingsConfigWriter.derived[Collections]
  val readerShape: pureconfig.ConfigReader[Shape] = KindlingsConfigReader.derived[Shape]
  val writerShape: pureconfig.ConfigWriter[Shape] = KindlingsConfigWriter.derived[Shape]
  val readerEverything: pureconfig.ConfigReader[Everything] = KindlingsConfigReader.derived[Everything]
  val writerEverything: pureconfig.ConfigWriter[Everything] = KindlingsConfigWriter.derived[Everything]
}

object PureconfigWrappedWithOptions {
  import hearth.kindlings.pureconfigderivation.*
  given PureConfig = PureConfig.default.withWrappedSubtypes.withAllowUnknownKeys
  val readerItem: pureconfig.ConfigReader[Item] = KindlingsConfigReader.derived[Item]
  val writerItem: pureconfig.ConfigWriter[Item] = KindlingsConfigWriter.derived[Item]
  val readerCollections: pureconfig.ConfigReader[Collections] = KindlingsConfigReader.derived[Collections]
  val writerCollections: pureconfig.ConfigWriter[Collections] = KindlingsConfigWriter.derived[Collections]
  val readerShape: pureconfig.ConfigReader[Shape] = KindlingsConfigReader.derived[Shape]
  val writerShape: pureconfig.ConfigWriter[Shape] = KindlingsConfigWriter.derived[Shape]
  val readerEverything: pureconfig.ConfigReader[Everything] = KindlingsConfigReader.derived[Everything]
  val writerEverything: pureconfig.ConfigWriter[Everything] = KindlingsConfigWriter.derived[Everything]
}

object SconfigWithOptions {
  import hearth.kindlings.sconfigderivation.*
  given SConfig = SConfig.default.withDiscriminator("type").withUseDefaults.withStrictDecoding
  val readerItem: ConfigReader[Item] = ConfigReader.derived[Item]
  val writerItem: ConfigWriter[Item] = ConfigWriter.derived[Item]
  val readerCollections: ConfigReader[Collections] = ConfigReader.derived[Collections]
  val writerCollections: ConfigWriter[Collections] = ConfigWriter.derived[Collections]
  val readerShape: ConfigReader[Shape] = ConfigReader.derived[Shape]
  val writerShape: ConfigWriter[Shape] = ConfigWriter.derived[Shape]
  val readerEverything: ConfigReader[Everything] = ConfigReader.derived[Everything]
  val writerEverything: ConfigWriter[Everything] = ConfigWriter.derived[Everything]
}

object SconfigWrappedWithOptions {
  import hearth.kindlings.sconfigderivation.*
  given SConfig = SConfig.default.withWrappedSubtypes.withAllowUnknownKeys
  val readerItem: ConfigReader[Item] = ConfigReader.derived[Item]
  val writerItem: ConfigWriter[Item] = ConfigWriter.derived[Item]
  val readerCollections: ConfigReader[Collections] = ConfigReader.derived[Collections]
  val writerCollections: ConfigWriter[Collections] = ConfigWriter.derived[Collections]
  val readerShape: ConfigReader[Shape] = ConfigReader.derived[Shape]
  val writerShape: ConfigWriter[Shape] = ConfigWriter.derived[Shape]
  val readerEverything: ConfigReader[Everything] = ConfigReader.derived[Everything]
  val writerEverything: ConfigWriter[Everything] = ConfigWriter.derived[Everything]
}
