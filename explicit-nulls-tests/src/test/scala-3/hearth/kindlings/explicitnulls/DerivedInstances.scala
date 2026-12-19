package hearth.kindlings.explicitnulls

// Every module derives every shape of fixtures.scala, compiled with `-Yexplicit-nulls`: compiling is the test. One
// derivation per shape, so that a failure in one shape does not hide the others.

object CirceInstances {
  import hearth.kindlings.circederivation.*
  given Configuration = Configuration.default
  val encItem: io.circe.Encoder[Item] = KindlingsEncoder.derived[Item]
  val encBuiltIns: io.circe.Encoder[BuiltIns] = KindlingsEncoder.derived[BuiltIns]
  val encJsonBuiltIns: io.circe.Encoder[JsonBuiltIns] = KindlingsEncoder.derived[JsonBuiltIns]
  val decItem: io.circe.Decoder[Item] = KindlingsDecoder.derived[Item]
  val decBuiltIns: io.circe.Decoder[BuiltIns] = KindlingsDecoder.derived[BuiltIns]
  val decJsonBuiltIns: io.circe.Decoder[JsonBuiltIns] = KindlingsDecoder.derived[JsonBuiltIns]
  val encCollections: io.circe.Encoder[Collections] = KindlingsEncoder.derived[Collections]
  val decCollections: io.circe.Decoder[Collections] = KindlingsDecoder.derived[Collections]
  val encShape: io.circe.Encoder[Shape] = KindlingsEncoder.derived[Shape]
  val decShape: io.circe.Decoder[Shape] = KindlingsDecoder.derived[Shape]
  val encColor: io.circe.Encoder[Color] = KindlingsEncoder.derived[Color]
  val decColor: io.circe.Decoder[Color] = KindlingsDecoder.derived[Color]
  val encWrapper: io.circe.Encoder[Wrapper] = KindlingsEncoder.derived[Wrapper]
  val decWrapper: io.circe.Decoder[Wrapper] = KindlingsDecoder.derived[Wrapper]
  val encTree: io.circe.Encoder[Tree] = KindlingsEncoder.derived[Tree]
  val decTree: io.circe.Decoder[Tree] = KindlingsDecoder.derived[Tree]
  val encEverything: io.circe.Encoder[Everything] = KindlingsEncoder.derived[Everything]
  val decEverything: io.circe.Decoder[Everything] = KindlingsDecoder.derived[Everything]
  val encListOfItem: io.circe.Encoder[List[Item]] = KindlingsEncoder.derived[List[Item]]
  val decListOfItem: io.circe.Decoder[List[Item]] = KindlingsDecoder.derived[List[Item]]
  val encVectorOfItem: io.circe.Encoder[Vector[Item]] = KindlingsEncoder.derived[Vector[Item]]
  val decVectorOfItem: io.circe.Decoder[Vector[Item]] = KindlingsDecoder.derived[Vector[Item]]
  val encSetOfItem: io.circe.Encoder[Set[Item]] = KindlingsEncoder.derived[Set[Item]]
  val decSetOfItem: io.circe.Decoder[Set[Item]] = KindlingsDecoder.derived[Set[Item]]
  val encOptionOfItem: io.circe.Encoder[Option[Item]] = KindlingsEncoder.derived[Option[Item]]
  val decOptionOfItem: io.circe.Decoder[Option[Item]] = KindlingsDecoder.derived[Option[Item]]
  val encMapOfItem: io.circe.Encoder[Map[String, Item]] = KindlingsEncoder.derived[Map[String, Item]]
  val decMapOfItem: io.circe.Decoder[Map[String, Item]] = KindlingsDecoder.derived[Map[String, Item]]
}

object JsoniterInstances {
  import hearth.kindlings.jsoniterderivation.*
  given JsoniterConfig = JsoniterConfig.default
  val codecItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Item] = KindlingsJsonValueCodec.derived[Item]
  val codecBuiltIns: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[BuiltIns] =
    KindlingsJsonValueCodec.derived[BuiltIns]
  val codecJsonBuiltIns: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[JsonBuiltIns] =
    KindlingsJsonValueCodec.derived[JsonBuiltIns]
  val codecCollections: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Collections] =
    KindlingsJsonValueCodec.derived[Collections]
  val codecShape: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Shape] =
    KindlingsJsonValueCodec.derived[Shape]
  val codecColor: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Color] =
    KindlingsJsonValueCodec.derived[Color]
  val codecWrapper: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Wrapper] =
    KindlingsJsonValueCodec.derived[Wrapper]
  val codecTree: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Tree] = KindlingsJsonValueCodec.derived[Tree]
  val codecEverything: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Everything] =
    KindlingsJsonValueCodec.derived[Everything]
  val codecListOfItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[List[Item]] =
    KindlingsJsonValueCodec.derived[List[Item]]
  val codecVectorOfItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Vector[Item]] =
    KindlingsJsonValueCodec.derived[Vector[Item]]
  val codecSetOfItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Set[Item]] =
    KindlingsJsonValueCodec.derived[Set[Item]]
  val codecOptionOfItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Option[Item]] =
    KindlingsJsonValueCodec.derived[Option[Item]]
  val codecMapOfItem: com.github.plokhotnyuk.jsoniter_scala.core.JsonValueCodec[Map[String, Item]] =
    KindlingsJsonValueCodec.derived[Map[String, Item]]
}

object UbjsonInstances {
  import hearth.kindlings.ubjsonderivation.*
  given UBJsonConfig = UBJsonConfig.default
  val codecItem: UBJsonValueCodec[Item] = UBJsonValueCodec.derived[Item]
  val codecBuiltIns: UBJsonValueCodec[BuiltIns] = UBJsonValueCodec.derived[BuiltIns]
  val codecCollections: UBJsonValueCodec[Collections] = UBJsonValueCodec.derived[Collections]
  val codecShape: UBJsonValueCodec[Shape] = UBJsonValueCodec.derived[Shape]
  val codecColor: UBJsonValueCodec[Color] = UBJsonValueCodec.derived[Color]
  val codecWrapper: UBJsonValueCodec[Wrapper] = UBJsonValueCodec.derived[Wrapper]
  val codecTree: UBJsonValueCodec[Tree] = UBJsonValueCodec.derived[Tree]
  val codecEverything: UBJsonValueCodec[Everything] = UBJsonValueCodec.derived[Everything]
  val codecListOfItem: UBJsonValueCodec[List[Item]] = UBJsonValueCodec.derived[List[Item]]
  val codecVectorOfItem: UBJsonValueCodec[Vector[Item]] = UBJsonValueCodec.derived[Vector[Item]]
  val codecSetOfItem: UBJsonValueCodec[Set[Item]] = UBJsonValueCodec.derived[Set[Item]]
  val codecOptionOfItem: UBJsonValueCodec[Option[Item]] = UBJsonValueCodec.derived[Option[Item]]
  val codecMapOfItem: UBJsonValueCodec[Map[String, Item]] = UBJsonValueCodec.derived[Map[String, Item]]
}

object YamlInstances {
  import hearth.kindlings.yamlderivation.*
  given YamlConfig = YamlConfig.default
  val encItem: org.virtuslab.yaml.YamlEncoder[Item] = KindlingsYamlEncoder.derived[Item]
  val encBuiltIns: org.virtuslab.yaml.YamlEncoder[BuiltIns] = KindlingsYamlEncoder.derived[BuiltIns]
  val decItem: org.virtuslab.yaml.YamlDecoder[Item] = KindlingsYamlDecoder.derived[Item]
  val decBuiltIns: org.virtuslab.yaml.YamlDecoder[BuiltIns] = KindlingsYamlDecoder.derived[BuiltIns]
  val encCollections: org.virtuslab.yaml.YamlEncoder[Collections] = KindlingsYamlEncoder.derived[Collections]
  val decCollections: org.virtuslab.yaml.YamlDecoder[Collections] = KindlingsYamlDecoder.derived[Collections]
  val encShape: org.virtuslab.yaml.YamlEncoder[Shape] = KindlingsYamlEncoder.derived[Shape]
  val decShape: org.virtuslab.yaml.YamlDecoder[Shape] = KindlingsYamlDecoder.derived[Shape]
  val encColor: org.virtuslab.yaml.YamlEncoder[Color] = KindlingsYamlEncoder.derived[Color]
  val decColor: org.virtuslab.yaml.YamlDecoder[Color] = KindlingsYamlDecoder.derived[Color]
  val encWrapper: org.virtuslab.yaml.YamlEncoder[Wrapper] = KindlingsYamlEncoder.derived[Wrapper]
  val decWrapper: org.virtuslab.yaml.YamlDecoder[Wrapper] = KindlingsYamlDecoder.derived[Wrapper]
  val encTree: org.virtuslab.yaml.YamlEncoder[Tree] = KindlingsYamlEncoder.derived[Tree]
  val decTree: org.virtuslab.yaml.YamlDecoder[Tree] = KindlingsYamlDecoder.derived[Tree]
  val encEverything: org.virtuslab.yaml.YamlEncoder[Everything] = KindlingsYamlEncoder.derived[Everything]
  val decEverything: org.virtuslab.yaml.YamlDecoder[Everything] = KindlingsYamlDecoder.derived[Everything]
  val encListOfItem: org.virtuslab.yaml.YamlEncoder[List[Item]] = KindlingsYamlEncoder.derived[List[Item]]
  val decListOfItem: org.virtuslab.yaml.YamlDecoder[List[Item]] = KindlingsYamlDecoder.derived[List[Item]]
  val encVectorOfItem: org.virtuslab.yaml.YamlEncoder[Vector[Item]] = KindlingsYamlEncoder.derived[Vector[Item]]
  val decVectorOfItem: org.virtuslab.yaml.YamlDecoder[Vector[Item]] = KindlingsYamlDecoder.derived[Vector[Item]]
  val encSetOfItem: org.virtuslab.yaml.YamlEncoder[Set[Item]] = KindlingsYamlEncoder.derived[Set[Item]]
  val decSetOfItem: org.virtuslab.yaml.YamlDecoder[Set[Item]] = KindlingsYamlDecoder.derived[Set[Item]]
  val encOptionOfItem: org.virtuslab.yaml.YamlEncoder[Option[Item]] = KindlingsYamlEncoder.derived[Option[Item]]
  val decOptionOfItem: org.virtuslab.yaml.YamlDecoder[Option[Item]] = KindlingsYamlDecoder.derived[Option[Item]]
  val encMapOfItem: org.virtuslab.yaml.YamlEncoder[Map[String, Item]] = KindlingsYamlEncoder.derived[Map[String, Item]]
  val decMapOfItem: org.virtuslab.yaml.YamlDecoder[Map[String, Item]] = KindlingsYamlDecoder.derived[Map[String, Item]]
}

object XmlInstances {
  import hearth.kindlings.xmlderivation.*
  given XmlConfig = XmlConfig.default
  val encItem: KindlingsXmlEncoder[Item] = KindlingsXmlEncoder.derived[Item]
  val encBuiltIns: KindlingsXmlEncoder[BuiltIns] = KindlingsXmlEncoder.derived[BuiltIns]
  val decItem: KindlingsXmlDecoder[Item] = KindlingsXmlDecoder.derived[Item]
  val decBuiltIns: KindlingsXmlDecoder[BuiltIns] = KindlingsXmlDecoder.derived[BuiltIns]
  val encCollections: KindlingsXmlEncoder[Collections] = KindlingsXmlEncoder.derived[Collections]
  val decCollections: KindlingsXmlDecoder[Collections] = KindlingsXmlDecoder.derived[Collections]
  val encShape: KindlingsXmlEncoder[Shape] = KindlingsXmlEncoder.derived[Shape]
  val decShape: KindlingsXmlDecoder[Shape] = KindlingsXmlDecoder.derived[Shape]
  val encColor: KindlingsXmlEncoder[Color] = KindlingsXmlEncoder.derived[Color]
  val decColor: KindlingsXmlDecoder[Color] = KindlingsXmlDecoder.derived[Color]
  val encWrapper: KindlingsXmlEncoder[Wrapper] = KindlingsXmlEncoder.derived[Wrapper]
  val decWrapper: KindlingsXmlDecoder[Wrapper] = KindlingsXmlDecoder.derived[Wrapper]
  val encTree: KindlingsXmlEncoder[Tree] = KindlingsXmlEncoder.derived[Tree]
  val decTree: KindlingsXmlDecoder[Tree] = KindlingsXmlDecoder.derived[Tree]
  val encEverything: KindlingsXmlEncoder[Everything] = KindlingsXmlEncoder.derived[Everything]
  val decEverything: KindlingsXmlDecoder[Everything] = KindlingsXmlDecoder.derived[Everything]
  val encListOfItem: KindlingsXmlEncoder[List[Item]] = KindlingsXmlEncoder.derived[List[Item]]
  val decListOfItem: KindlingsXmlDecoder[List[Item]] = KindlingsXmlDecoder.derived[List[Item]]
  val encVectorOfItem: KindlingsXmlEncoder[Vector[Item]] = KindlingsXmlEncoder.derived[Vector[Item]]
  val decVectorOfItem: KindlingsXmlDecoder[Vector[Item]] = KindlingsXmlDecoder.derived[Vector[Item]]
  val encSetOfItem: KindlingsXmlEncoder[Set[Item]] = KindlingsXmlEncoder.derived[Set[Item]]
  val decSetOfItem: KindlingsXmlDecoder[Set[Item]] = KindlingsXmlDecoder.derived[Set[Item]]
  val encOptionOfItem: KindlingsXmlEncoder[Option[Item]] = KindlingsXmlEncoder.derived[Option[Item]]
  val decOptionOfItem: KindlingsXmlDecoder[Option[Item]] = KindlingsXmlDecoder.derived[Option[Item]]
  val encMapOfItem: KindlingsXmlEncoder[Map[String, Item]] = KindlingsXmlEncoder.derived[Map[String, Item]]
  val decMapOfItem: KindlingsXmlDecoder[Map[String, Item]] = KindlingsXmlDecoder.derived[Map[String, Item]]
}

object AvroInstances {
  import hearth.kindlings.avroderivation.*
  given AvroConfig = AvroConfig.default
  val schemaItem: AvroSchemaFor[Item] = AvroSchemaFor.derived[Item]
  val schemaBuiltIns: AvroSchemaFor[BuiltIns] = AvroSchemaFor.derived[BuiltIns]
  val encItem: AvroEncoder[Item] = AvroEncoder.derived[Item]
  val encBuiltIns: AvroEncoder[BuiltIns] = AvroEncoder.derived[BuiltIns]
  val decItem: AvroDecoder[Item] = AvroDecoder.derived[Item]
  val decBuiltIns: AvroDecoder[BuiltIns] = AvroDecoder.derived[BuiltIns]
  val schemaCollections: AvroSchemaFor[Collections] = AvroSchemaFor.derived[Collections]
  val encCollections: AvroEncoder[Collections] = AvroEncoder.derived[Collections]
  val decCollections: AvroDecoder[Collections] = AvroDecoder.derived[Collections]
  val schemaShape: AvroSchemaFor[Shape] = AvroSchemaFor.derived[Shape]
  val encShape: AvroEncoder[Shape] = AvroEncoder.derived[Shape]
  val decShape: AvroDecoder[Shape] = AvroDecoder.derived[Shape]
  val schemaColor: AvroSchemaFor[Color] = AvroSchemaFor.derived[Color]
  val encColor: AvroEncoder[Color] = AvroEncoder.derived[Color]
  val decColor: AvroDecoder[Color] = AvroDecoder.derived[Color]
  val schemaWrapper: AvroSchemaFor[Wrapper] = AvroSchemaFor.derived[Wrapper]
  val encWrapper: AvroEncoder[Wrapper] = AvroEncoder.derived[Wrapper]
  val decWrapper: AvroDecoder[Wrapper] = AvroDecoder.derived[Wrapper]
  val schemaTree: AvroSchemaFor[Tree] = AvroSchemaFor.derived[Tree]
  val encTree: AvroEncoder[Tree] = AvroEncoder.derived[Tree]
  val decTree: AvroDecoder[Tree] = AvroDecoder.derived[Tree]
  val schemaEverything: AvroSchemaFor[Everything] = AvroSchemaFor.derived[Everything]
  val encEverything: AvroEncoder[Everything] = AvroEncoder.derived[Everything]
  val decEverything: AvroDecoder[Everything] = AvroDecoder.derived[Everything]
  val schemaListOfItem: AvroSchemaFor[List[Item]] = AvroSchemaFor.derived[List[Item]]
  val encListOfItem: AvroEncoder[List[Item]] = AvroEncoder.derived[List[Item]]
  val decListOfItem: AvroDecoder[List[Item]] = AvroDecoder.derived[List[Item]]
  val schemaVectorOfItem: AvroSchemaFor[Vector[Item]] = AvroSchemaFor.derived[Vector[Item]]
  val encVectorOfItem: AvroEncoder[Vector[Item]] = AvroEncoder.derived[Vector[Item]]
  val decVectorOfItem: AvroDecoder[Vector[Item]] = AvroDecoder.derived[Vector[Item]]
  val schemaSetOfItem: AvroSchemaFor[Set[Item]] = AvroSchemaFor.derived[Set[Item]]
  val encSetOfItem: AvroEncoder[Set[Item]] = AvroEncoder.derived[Set[Item]]
  val decSetOfItem: AvroDecoder[Set[Item]] = AvroDecoder.derived[Set[Item]]
  val schemaOptionOfItem: AvroSchemaFor[Option[Item]] = AvroSchemaFor.derived[Option[Item]]
  val encOptionOfItem: AvroEncoder[Option[Item]] = AvroEncoder.derived[Option[Item]]
  val decOptionOfItem: AvroDecoder[Option[Item]] = AvroDecoder.derived[Option[Item]]
  val schemaMapOfItem: AvroSchemaFor[Map[String, Item]] = AvroSchemaFor.derived[Map[String, Item]]
  val encMapOfItem: AvroEncoder[Map[String, Item]] = AvroEncoder.derived[Map[String, Item]]
  val decMapOfItem: AvroDecoder[Map[String, Item]] = AvroDecoder.derived[Map[String, Item]]
}

object PureconfigInstances {
  import hearth.kindlings.pureconfigderivation.*
  given PureConfig = PureConfig.default
  val readerItem: pureconfig.ConfigReader[Item] = KindlingsConfigReader.derived[Item]
  val readerBuiltIns: pureconfig.ConfigReader[BuiltIns] = KindlingsConfigReader.derived[BuiltIns]
  val writerItem: pureconfig.ConfigWriter[Item] = KindlingsConfigWriter.derived[Item]
  val writerBuiltIns: pureconfig.ConfigWriter[BuiltIns] = KindlingsConfigWriter.derived[BuiltIns]
  val readerCollections: pureconfig.ConfigReader[Collections] = KindlingsConfigReader.derived[Collections]
  val writerCollections: pureconfig.ConfigWriter[Collections] = KindlingsConfigWriter.derived[Collections]
  val readerShape: pureconfig.ConfigReader[Shape] = KindlingsConfigReader.derived[Shape]
  val writerShape: pureconfig.ConfigWriter[Shape] = KindlingsConfigWriter.derived[Shape]
  val readerColor: pureconfig.ConfigReader[Color] = KindlingsConfigReader.derived[Color]
  val writerColor: pureconfig.ConfigWriter[Color] = KindlingsConfigWriter.derived[Color]
  val readerWrapper: pureconfig.ConfigReader[Wrapper] = KindlingsConfigReader.derived[Wrapper]
  val writerWrapper: pureconfig.ConfigWriter[Wrapper] = KindlingsConfigWriter.derived[Wrapper]
  val readerTree: pureconfig.ConfigReader[Tree] = KindlingsConfigReader.derived[Tree]
  val writerTree: pureconfig.ConfigWriter[Tree] = KindlingsConfigWriter.derived[Tree]
  val readerEverything: pureconfig.ConfigReader[Everything] = KindlingsConfigReader.derived[Everything]
  val writerEverything: pureconfig.ConfigWriter[Everything] = KindlingsConfigWriter.derived[Everything]
  val readerListOfItem: pureconfig.ConfigReader[List[Item]] = KindlingsConfigReader.derived[List[Item]]
  val writerListOfItem: pureconfig.ConfigWriter[List[Item]] = KindlingsConfigWriter.derived[List[Item]]
  val readerVectorOfItem: pureconfig.ConfigReader[Vector[Item]] = KindlingsConfigReader.derived[Vector[Item]]
  val writerVectorOfItem: pureconfig.ConfigWriter[Vector[Item]] = KindlingsConfigWriter.derived[Vector[Item]]
  val readerSetOfItem: pureconfig.ConfigReader[Set[Item]] = KindlingsConfigReader.derived[Set[Item]]
  val writerSetOfItem: pureconfig.ConfigWriter[Set[Item]] = KindlingsConfigWriter.derived[Set[Item]]
  val readerOptionOfItem: pureconfig.ConfigReader[Option[Item]] = KindlingsConfigReader.derived[Option[Item]]
  val writerOptionOfItem: pureconfig.ConfigWriter[Option[Item]] = KindlingsConfigWriter.derived[Option[Item]]
  val readerMapOfItem: pureconfig.ConfigReader[Map[String, Item]] = KindlingsConfigReader.derived[Map[String, Item]]
  val writerMapOfItem: pureconfig.ConfigWriter[Map[String, Item]] = KindlingsConfigWriter.derived[Map[String, Item]]
}

object SconfigInstances {
  import hearth.kindlings.sconfigderivation.*
  given SConfig = SConfig.default
  val readerItem: ConfigReader[Item] = ConfigReader.derived[Item]
  val readerBuiltIns: ConfigReader[BuiltIns] = ConfigReader.derived[BuiltIns]
  val writerItem: ConfigWriter[Item] = ConfigWriter.derived[Item]
  val writerBuiltIns: ConfigWriter[BuiltIns] = ConfigWriter.derived[BuiltIns]
  val readerCollections: ConfigReader[Collections] = ConfigReader.derived[Collections]
  val writerCollections: ConfigWriter[Collections] = ConfigWriter.derived[Collections]
  val readerShape: ConfigReader[Shape] = ConfigReader.derived[Shape]
  val writerShape: ConfigWriter[Shape] = ConfigWriter.derived[Shape]
  val readerColor: ConfigReader[Color] = ConfigReader.derived[Color]
  val writerColor: ConfigWriter[Color] = ConfigWriter.derived[Color]
  val readerWrapper: ConfigReader[Wrapper] = ConfigReader.derived[Wrapper]
  val writerWrapper: ConfigWriter[Wrapper] = ConfigWriter.derived[Wrapper]
  val readerTree: ConfigReader[Tree] = ConfigReader.derived[Tree]
  val writerTree: ConfigWriter[Tree] = ConfigWriter.derived[Tree]
  val readerEverything: ConfigReader[Everything] = ConfigReader.derived[Everything]
  val writerEverything: ConfigWriter[Everything] = ConfigWriter.derived[Everything]
  val readerListOfItem: ConfigReader[List[Item]] = ConfigReader.derived[List[Item]]
  val writerListOfItem: ConfigWriter[List[Item]] = ConfigWriter.derived[List[Item]]
  val readerVectorOfItem: ConfigReader[Vector[Item]] = ConfigReader.derived[Vector[Item]]
  val writerVectorOfItem: ConfigWriter[Vector[Item]] = ConfigWriter.derived[Vector[Item]]
  val readerSetOfItem: ConfigReader[Set[Item]] = ConfigReader.derived[Set[Item]]
  val writerSetOfItem: ConfigWriter[Set[Item]] = ConfigWriter.derived[Set[Item]]
  val readerOptionOfItem: ConfigReader[Option[Item]] = ConfigReader.derived[Option[Item]]
  val writerOptionOfItem: ConfigWriter[Option[Item]] = ConfigWriter.derived[Option[Item]]
  val readerMapOfItem: ConfigReader[Map[String, Item]] = ConfigReader.derived[Map[String, Item]]
  val writerMapOfItem: ConfigWriter[Map[String, Item]] = ConfigWriter.derived[Map[String, Item]]
}

object TapirInstances {
  import hearth.kindlings.tapirschemaderivation.*
  given hearth.kindlings.circederivation.Configuration = hearth.kindlings.circederivation.Configuration.default
  given PreferSchemaConfig[hearth.kindlings.circederivation.Configuration] =
    PreferSchemaConfig[hearth.kindlings.circederivation.Configuration]
  val schemaItem: sttp.tapir.Schema[Item] = KindlingsSchema.derived[Item].schema
  val schemaBuiltIns: sttp.tapir.Schema[BuiltIns] = KindlingsSchema.derived[BuiltIns].schema
  val schemaCollections: sttp.tapir.Schema[Collections] = KindlingsSchema.derived[Collections].schema
  val schemaShape: sttp.tapir.Schema[Shape] = KindlingsSchema.derived[Shape].schema
  val schemaColor: sttp.tapir.Schema[Color] = KindlingsSchema.derived[Color].schema
  val schemaWrapper: sttp.tapir.Schema[Wrapper] = KindlingsSchema.derived[Wrapper].schema
  val schemaTree: sttp.tapir.Schema[Tree] = KindlingsSchema.derived[Tree].schema
  val schemaEverything: sttp.tapir.Schema[Everything] = KindlingsSchema.derived[Everything].schema
  val schemaListOfItem: sttp.tapir.Schema[List[Item]] = KindlingsSchema.derived[List[Item]].schema
  val schemaVectorOfItem: sttp.tapir.Schema[Vector[Item]] = KindlingsSchema.derived[Vector[Item]].schema
  val schemaSetOfItem: sttp.tapir.Schema[Set[Item]] = KindlingsSchema.derived[Set[Item]].schema
  val schemaOptionOfItem: sttp.tapir.Schema[Option[Item]] = KindlingsSchema.derived[Option[Item]].schema
  val schemaMapOfItem: sttp.tapir.Schema[Map[String, Item]] = KindlingsSchema.derived[Map[String, Item]].schema
}

object CatsInstances {
  import hearth.kindlings.catsderivation.extensions.*
  val showItem: cats.Show[Item] = cats.Show.derived[Item]
  val showBuiltIns: cats.Show[BuiltIns] = cats.Show.derived[BuiltIns]
  val eqItem: cats.kernel.Eq[Item] = cats.kernel.Eq.derived[Item]
  val eqBuiltIns: cats.kernel.Eq[BuiltIns] = cats.kernel.Eq.derived[BuiltIns]
  val orderItem: cats.kernel.Order[Item] = cats.kernel.Order.derived[Item]
  val orderBuiltIns: cats.kernel.Order[BuiltIns] = cats.kernel.Order.derived[BuiltIns]
  val hashItem: cats.kernel.Hash[Item] = cats.kernel.Hash.derived[Item]
  val hashBuiltIns: cats.kernel.Hash[BuiltIns] = cats.kernel.Hash.derived[BuiltIns]
  val showCollections: cats.Show[Collections] = cats.Show.derived[Collections]
  val eqCollections: cats.kernel.Eq[Collections] = cats.kernel.Eq.derived[Collections]
  val hashCollections: cats.kernel.Hash[Collections] = cats.kernel.Hash.derived[Collections]
  val showShape: cats.Show[Shape] = cats.Show.derived[Shape]
  val eqShape: cats.kernel.Eq[Shape] = cats.kernel.Eq.derived[Shape]
  val orderShape: cats.kernel.Order[Shape] = cats.kernel.Order.derived[Shape]
  val hashShape: cats.kernel.Hash[Shape] = cats.kernel.Hash.derived[Shape]
  val showColor: cats.Show[Color] = cats.Show.derived[Color]
  val eqColor: cats.kernel.Eq[Color] = cats.kernel.Eq.derived[Color]
  val orderColor: cats.kernel.Order[Color] = cats.kernel.Order.derived[Color]
  val hashColor: cats.kernel.Hash[Color] = cats.kernel.Hash.derived[Color]
  val showWrapper: cats.Show[Wrapper] = cats.Show.derived[Wrapper]
  val eqWrapper: cats.kernel.Eq[Wrapper] = cats.kernel.Eq.derived[Wrapper]
  val orderWrapper: cats.kernel.Order[Wrapper] = cats.kernel.Order.derived[Wrapper]
  val hashWrapper: cats.kernel.Hash[Wrapper] = cats.kernel.Hash.derived[Wrapper]
  val showTree: cats.Show[Tree] = cats.Show.derived[Tree]
  val eqTree: cats.kernel.Eq[Tree] = cats.kernel.Eq.derived[Tree]
  val orderTree: cats.kernel.Order[Tree] = cats.kernel.Order.derived[Tree]
  val hashTree: cats.kernel.Hash[Tree] = cats.kernel.Hash.derived[Tree]
  val showEverything: cats.Show[Everything] = cats.Show.derived[Everything]
  val eqEverything: cats.kernel.Eq[Everything] = cats.kernel.Eq.derived[Everything]
  val hashEverything: cats.kernel.Hash[Everything] = cats.kernel.Hash.derived[Everything]
  val showListOfItem: cats.Show[List[Item]] = cats.Show.derived[List[Item]]
  val eqListOfItem: cats.kernel.Eq[List[Item]] = cats.kernel.Eq.derived[List[Item]]
  val orderListOfItem: cats.kernel.Order[List[Item]] = cats.kernel.Order.derived[List[Item]]
  val hashListOfItem: cats.kernel.Hash[List[Item]] = cats.kernel.Hash.derived[List[Item]]
  val showVectorOfItem: cats.Show[Vector[Item]] = cats.Show.derived[Vector[Item]]
  val eqVectorOfItem: cats.kernel.Eq[Vector[Item]] = cats.kernel.Eq.derived[Vector[Item]]
  val orderVectorOfItem: cats.kernel.Order[Vector[Item]] = cats.kernel.Order.derived[Vector[Item]]
  val hashVectorOfItem: cats.kernel.Hash[Vector[Item]] = cats.kernel.Hash.derived[Vector[Item]]
  val showSetOfItem: cats.Show[Set[Item]] = cats.Show.derived[Set[Item]]
  val eqSetOfItem: cats.kernel.Eq[Set[Item]] = cats.kernel.Eq.derived[Set[Item]]
  val hashSetOfItem: cats.kernel.Hash[Set[Item]] = cats.kernel.Hash.derived[Set[Item]]
  val showOptionOfItem: cats.Show[Option[Item]] = cats.Show.derived[Option[Item]]
  val eqOptionOfItem: cats.kernel.Eq[Option[Item]] = cats.kernel.Eq.derived[Option[Item]]
  val orderOptionOfItem: cats.kernel.Order[Option[Item]] = cats.kernel.Order.derived[Option[Item]]
  val hashOptionOfItem: cats.kernel.Hash[Option[Item]] = cats.kernel.Hash.derived[Option[Item]]
  val showMapOfItem: cats.Show[Map[String, Item]] = cats.Show.derived[Map[String, Item]]
  val eqMapOfItem: cats.kernel.Eq[Map[String, Item]] = cats.kernel.Eq.derived[Map[String, Item]]
  val hashMapOfItem: cats.kernel.Hash[Map[String, Item]] = cats.kernel.Hash.derived[Map[String, Item]]
}

object ScalacheckInstances {
  import hearth.kindlings.scalacheckderivation.*
  val arbItem: org.scalacheck.Arbitrary[Item] = DeriveArbitrary.derived[Item]
  val arbBuiltIns: org.scalacheck.Arbitrary[BuiltIns] = DeriveArbitrary.derived[BuiltIns]
  val cogenItem: org.scalacheck.Cogen[Item] = DeriveCogen.derived[Item]
  val cogenBuiltIns: org.scalacheck.Cogen[BuiltIns] = DeriveCogen.derived[BuiltIns]
  val shrinkItem: org.scalacheck.Shrink[Item] = DeriveShrink.derived[Item]
  val shrinkBuiltIns: org.scalacheck.Shrink[BuiltIns] = DeriveShrink.derived[BuiltIns]
  val arbCollections: org.scalacheck.Arbitrary[Collections] = DeriveArbitrary.derived[Collections]
  val cogenCollections: org.scalacheck.Cogen[Collections] = DeriveCogen.derived[Collections]
  val shrinkCollections: org.scalacheck.Shrink[Collections] = DeriveShrink.derived[Collections]
  val arbShape: org.scalacheck.Arbitrary[Shape] = DeriveArbitrary.derived[Shape]
  val cogenShape: org.scalacheck.Cogen[Shape] = DeriveCogen.derived[Shape]
  val shrinkShape: org.scalacheck.Shrink[Shape] = DeriveShrink.derived[Shape]
  val arbColor: org.scalacheck.Arbitrary[Color] = DeriveArbitrary.derived[Color]
  val cogenColor: org.scalacheck.Cogen[Color] = DeriveCogen.derived[Color]
  val shrinkColor: org.scalacheck.Shrink[Color] = DeriveShrink.derived[Color]
  val arbWrapper: org.scalacheck.Arbitrary[Wrapper] = DeriveArbitrary.derived[Wrapper]
  val cogenWrapper: org.scalacheck.Cogen[Wrapper] = DeriveCogen.derived[Wrapper]
  val shrinkWrapper: org.scalacheck.Shrink[Wrapper] = DeriveShrink.derived[Wrapper]
  val arbTree: org.scalacheck.Arbitrary[Tree] = DeriveArbitrary.derived[Tree]
  val cogenTree: org.scalacheck.Cogen[Tree] = DeriveCogen.derived[Tree]
  val shrinkTree: org.scalacheck.Shrink[Tree] = DeriveShrink.derived[Tree]
  val arbEverything: org.scalacheck.Arbitrary[Everything] = DeriveArbitrary.derived[Everything]
  val cogenEverything: org.scalacheck.Cogen[Everything] = DeriveCogen.derived[Everything]
  val shrinkEverything: org.scalacheck.Shrink[Everything] = DeriveShrink.derived[Everything]
  val arbListOfItem: org.scalacheck.Arbitrary[List[Item]] = DeriveArbitrary.derived[List[Item]]
  val cogenListOfItem: org.scalacheck.Cogen[List[Item]] = DeriveCogen.derived[List[Item]]
  val shrinkListOfItem: org.scalacheck.Shrink[List[Item]] = DeriveShrink.derived[List[Item]]
  val arbVectorOfItem: org.scalacheck.Arbitrary[Vector[Item]] = DeriveArbitrary.derived[Vector[Item]]
  val cogenVectorOfItem: org.scalacheck.Cogen[Vector[Item]] = DeriveCogen.derived[Vector[Item]]
  val shrinkVectorOfItem: org.scalacheck.Shrink[Vector[Item]] = DeriveShrink.derived[Vector[Item]]
  val arbSetOfItem: org.scalacheck.Arbitrary[Set[Item]] = DeriveArbitrary.derived[Set[Item]]
  val cogenSetOfItem: org.scalacheck.Cogen[Set[Item]] = DeriveCogen.derived[Set[Item]]
  val shrinkSetOfItem: org.scalacheck.Shrink[Set[Item]] = DeriveShrink.derived[Set[Item]]
  val arbOptionOfItem: org.scalacheck.Arbitrary[Option[Item]] = DeriveArbitrary.derived[Option[Item]]
  val cogenOptionOfItem: org.scalacheck.Cogen[Option[Item]] = DeriveCogen.derived[Option[Item]]
  val shrinkOptionOfItem: org.scalacheck.Shrink[Option[Item]] = DeriveShrink.derived[Option[Item]]
  val arbMapOfItem: org.scalacheck.Arbitrary[Map[String, Item]] = DeriveArbitrary.derived[Map[String, Item]]
  val cogenMapOfItem: org.scalacheck.Cogen[Map[String, Item]] = DeriveCogen.derived[Map[String, Item]]
  val shrinkMapOfItem: org.scalacheck.Shrink[Map[String, Item]] = DeriveShrink.derived[Map[String, Item]]
}

object DiffInstances {
  import hearth.kindlings.diffderivation.*
  val diffItem: Diff[Item] = Diff.derived[Item]
  val diffBuiltIns: Diff[BuiltIns] = Diff.derived[BuiltIns]
  val diffCollections: Diff[Collections] = Diff.derived[Collections]
  val diffShape: Diff[Shape] = Diff.derived[Shape]
  val diffColor: Diff[Color] = Diff.derived[Color]
  val diffWrapper: Diff[Wrapper] = Diff.derived[Wrapper]
  val diffTree: Diff[Tree] = Diff.derived[Tree]
  val diffEverything: Diff[Everything] = Diff.derived[Everything]
  val diffListOfItem: Diff[List[Item]] = Diff.derived[List[Item]]
  val diffVectorOfItem: Diff[Vector[Item]] = Diff.derived[Vector[Item]]
  val diffSetOfItem: Diff[Set[Item]] = Diff.derived[Set[Item]]
  val diffOptionOfItem: Diff[Option[Item]] = Diff.derived[Option[Item]]
  val diffMapOfItem: Diff[Map[String, Item]] = Diff.derived[Map[String, Item]]
}

object FastShowPrettyInstances {
  import hearth.kindlings.fastshowpretty.*
  val showItem: FastShowPretty[Item] = FastShowPretty.derived[Item]
  val showBuiltIns: FastShowPretty[BuiltIns] = FastShowPretty.derived[BuiltIns]
  val showCollections: FastShowPretty[Collections] = FastShowPretty.derived[Collections]
  val showShape: FastShowPretty[Shape] = FastShowPretty.derived[Shape]
  val showColor: FastShowPretty[Color] = FastShowPretty.derived[Color]
  val showWrapper: FastShowPretty[Wrapper] = FastShowPretty.derived[Wrapper]
  val showTree: FastShowPretty[Tree] = FastShowPretty.derived[Tree]
  val showEverything: FastShowPretty[Everything] = FastShowPretty.derived[Everything]
  val showListOfItem: FastShowPretty[List[Item]] = FastShowPretty.derived[List[Item]]
  val showVectorOfItem: FastShowPretty[Vector[Item]] = FastShowPretty.derived[Vector[Item]]
  val showSetOfItem: FastShowPretty[Set[Item]] = FastShowPretty.derived[Set[Item]]
  val showOptionOfItem: FastShowPretty[Option[Item]] = FastShowPretty.derived[Option[Item]]
  val showMapOfItem: FastShowPretty[Map[String, Item]] = FastShowPretty.derived[Map[String, Item]]
}
