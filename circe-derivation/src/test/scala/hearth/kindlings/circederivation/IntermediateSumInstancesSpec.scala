package hearth.kindlings.circederivation

import hearth.MacroSuite
import io.circe.{Codec, Decoder, DecodingFailure, Encoder, Json, JsonObject}

// A sum whose intermediate sealed trait has hand-written instances with their own wire format (an "animal" / "bird"
// split: birds are also animals).
sealed trait IsiAnimal
object IsiAnimal {
  final case class Dog(note: String) extends IsiAnimal
  case object Fish extends IsiAnimal
}
sealed trait IsiBird extends IsiAnimal
object IsiBird {
  case object Parrot extends IsiBird
  final case class Eagle(tag: String) extends IsiBird

  implicit val encoder: Encoder.AsObject[IsiBird] = Encoder.AsObject.instance {
    case Parrot     => JsonObject("kind" -> Json.fromString("parrot"))
    case Eagle(tag) => JsonObject("kind" -> Json.fromString("eagle"), "size" -> Json.fromString(tag))
  }
  implicit val decoder: Decoder[IsiBird] = Decoder.instance { c =>
    c.downField("kind").as[String].flatMap {
      case "parrot" => Right(Parrot)
      case "eagle"  => c.downField("size").as[String].map(Eagle(_))
      case other    => Left(DecodingFailure(s"unknown kind $other", c.history))
    }
  }
}

// A sum whose intermediate sealed trait has a codec derived by Kindlings and then wrapped (so it is not recognised as
// a Kindlings-derived sum), as a facade over Kindlings does.
sealed trait IsiShape
object IsiShape {
  sealed trait Polygon extends IsiShape
  object Polygon {
    implicit val codec: Codec.AsObject[Polygon] = {
      implicit val config: Configuration = Configuration.default.withDiscriminator("type")
      val derived = KindlingsCodecAsObject.derived[Polygon]
      Codec.AsObject.from(Decoder.instance(derived(_)), Encoder.AsObject.instance(derived.encodeObject(_)))
    }
  }
  final case class Triangle(id: String) extends Polygon
  final case class Square(enabled: Boolean) extends Polygon
  final case class Circle(size: Int) extends IsiShape
}

/** Instances derived with a configuration only known at runtime (a parameter the macro cannot evaluate). */
object IsiRuntimeConfigInstances {
  def animalEncoder(config: Configuration): KindlingsEncoder[IsiAnimal] = {
    implicit val runtimeConfig: Configuration = config
    KindlingsEncoder.derived[IsiAnimal]
  }
  def animalDecoder(config: Configuration): KindlingsDecoder[IsiAnimal] = {
    implicit val runtimeConfig: Configuration = config
    KindlingsDecoder.derived[IsiAnimal]
  }
  def shapeCodec(config: Configuration): KindlingsCodecAsObject[IsiShape] = {
    implicit val runtimeConfig: Configuration = config
    KindlingsCodecAsObject.derived[IsiShape]
  }
}

/** `useIntermediateSumInstances`: the user-provided instances of an intermediate sealed trait are used (the default),
  * or ignored and its leaves flattened (`withoutIntermediateSumInstances`, circe-generic-extras on Scala 2).
  */
final class IntermediateSumInstancesSpec extends MacroSuite {

  private val discriminator = Configuration.default.withDiscriminator("type")

  private val animals: List[IsiAnimal] =
    List(IsiAnimal.Dog("n"), IsiAnimal.Fish, IsiBird.Parrot, IsiBird.Eagle("u"))
  private val shapes: List[IsiShape] =
    List(IsiShape.Triangle("r"), IsiShape.Square(true), IsiShape.Circle(1))

  private def parse(s: String): Json = io.circe.parser.parse(s).toOption.get

  // circe-generic-extras (Scala 2.13) with `withDiscriminator("type")`: every leaf under its own name.
  private val flatAnimals = List(
    """{"note":"n","type":"Dog"}""",
    """{"type":"Fish"}""",
    """{"type":"Parrot"}""",
    """{"tag":"u","type":"Eagle"}"""
  )
  private val flatShapes = List(
    """{"id":"r","type":"Triangle"}""",
    """{"enabled":true,"type":"Square"}""",
    """{"size":1,"type":"Circle"}"""
  )

  group("default (useIntermediateSumInstances = true): unchanged") {

    test("the intermediate's instance is used under the intermediate's name") {
      implicit val config: Configuration = discriminator
      val encoder = KindlingsEncoder.derived[IsiAnimal]
      val decoder = KindlingsDecoder.derived[IsiAnimal]
      animals.map(encoder(_).noSpaces) ==> List(
        """{"note":"n","type":"Dog"}""",
        """{"type":"Fish"}""",
        """{"kind":"parrot","type":"IsiBird"}""",
        """{"kind":"eagle","size":"u","type":"IsiBird"}"""
      )
      animals.map(e => decoder.decodeJson(encoder(e))) ==> animals.map(Right(_))
      assert(decoder.decodeJson(parse("""{"type":"Eagle","tag":"u"}""")).isLeft)
    }

    test("a wrapped intermediate codec: its leaves are written but not read") {
      implicit val config: Configuration = discriminator
      val codec = KindlingsCodecAsObject.derived[IsiShape]
      shapes.map(codec(_).noSpaces) ==> flatShapes
      // the outer decoder knows `Polygon`, the intermediate's decoder then reads the discriminator again: neither
      // name decodes
      assert(codec.decodeJson(parse(flatShapes.head)).isLeft)
      assert(codec.decodeJson(parse("""{"type":"Polygon","id":"r"}""")).isLeft)
    }

    test("with a configuration known only at runtime") {
      val encoder = IsiRuntimeConfigInstances.animalEncoder(discriminator)
      val decoder = IsiRuntimeConfigInstances.animalDecoder(discriminator)
      encoder(IsiBird.Eagle("u")).noSpaces ==> """{"kind":"eagle","size":"u","type":"IsiBird"}"""
      assert(decoder.decodeJson(parse("""{"type":"Eagle","tag":"u"}""")).isLeft)
      assert(IsiRuntimeConfigInstances.shapeCodec(discriminator).decodeJson(parse(flatShapes.head)).isLeft)
    }
  }

  group("withoutIntermediateSumInstances: flattened to the leaves, like circe-generic-extras on Scala 2") {

    test("encodes and decodes every leaf under its own name (discriminator)") {
      implicit val config: Configuration = discriminator.withoutIntermediateSumInstances
      val encoder = KindlingsEncoder.derived[IsiAnimal]
      val decoder = KindlingsDecoder.derived[IsiAnimal]
      animals.map(encoder(_).noSpaces) ==> flatAnimals
      flatAnimals.map(s => decoder.decodeJson(parse(s))) ==> animals.map(Right(_))
      // the intermediate's name is not a constructor any more
      assert(decoder.decodeJson(parse("""{"type":"IsiBird","kind":"parrot"}""")).isLeft)
    }

    test("encodes and decodes every leaf under its own name (wrapped)") {
      implicit val config: Configuration = Configuration.default.withoutIntermediateSumInstances
      val encoder = KindlingsEncoder.derived[IsiAnimal]
      val decoder = KindlingsDecoder.derived[IsiAnimal]
      val expected = List(
        """{"Dog":{"note":"n"}}""",
        """{"Fish":{}}""",
        """{"Parrot":{}}""",
        """{"Eagle":{"tag":"u"}}"""
      )
      animals.map(encoder(_).noSpaces) ==> expected
      expected.map(s => decoder.decodeJson(parse(s))) ==> animals.map(Right(_))
    }

    test("a wrapped intermediate codec: its leaves are read by the outer decoder") {
      implicit val config: Configuration = discriminator.withoutIntermediateSumInstances
      val codec = KindlingsCodecAsObject.derived[IsiShape]
      shapes.map(codec(_).noSpaces) ==> flatShapes
      flatShapes.map(s => codec.decodeJson(parse(s))) ==> shapes.map(Right(_))
      assert(codec.decodeJson(parse("""{"type":"Polygon","id":"r"}""")).isLeft)
    }

    test("the intermediate's own instances are still used when it is coded on its own") {
      implicit val config: Configuration = discriminator.withoutIntermediateSumInstances
      val _ = KindlingsEncoder.derived[IsiAnimal]
      Encoder[IsiBird].apply(IsiBird.Parrot).noSpaces ==> """{"kind":"parrot"}"""
    }

    test("with a configuration known only at runtime") {
      val config = discriminator.withoutIntermediateSumInstances
      val encoder = IsiRuntimeConfigInstances.animalEncoder(config)
      val decoder = IsiRuntimeConfigInstances.animalDecoder(config)
      val codec = IsiRuntimeConfigInstances.shapeCodec(config)
      animals.map(encoder(_).noSpaces) ==> flatAnimals
      flatAnimals.map(s => decoder.decodeJson(parse(s))) ==> animals.map(Right(_))
      shapes.map(codec(_).noSpaces) ==> flatShapes
      flatShapes.map(s => codec.decodeJson(parse(s))) ==> shapes.map(Right(_))
    }

    test("accumulating decoding") {
      implicit val config: Configuration = discriminator.withoutIntermediateSumInstances
      val decoder = KindlingsDecoder.derived[IsiAnimal]
      decoder.decodeAccumulating(parse("""{"type":"Eagle","tag":"u"}""").hcursor).toEither ==>
        Right(IsiBird.Eagle("u"))
    }
  }

  test("withIntermediateSumInstances restores the default") {
    Configuration.default.withoutIntermediateSumInstances.withIntermediateSumInstances.useIntermediateSumInstances ==>
      true
    Configuration.default.useIntermediateSumInstances ==> true
  }
}
