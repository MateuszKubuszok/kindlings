package hearth.kindlings.yamlderivation

import hearth.MacroSuite
import org.virtuslab.yaml.{YamlDecoder, YamlEncoder}

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val encoder: YamlEncoder[NsCustom] = YamlEncoder.forString.mapContra[NsCustom] {
    case NsCustomA(a) => s"a-$a"
    case NsCustomB    => "b"
  }
  implicit val decoder: YamlDecoder[NsCustom] = YamlDecoder.forString.map {
    case "b" => NsCustomB
    case a   => NsCustomA(a.stripPrefix("a-").toInt)
  }
}

// a nested sealed trait without an instance: its subtypes are derived
sealed trait NsPlain extends NsRoot
final case class NsPlainA(a: Int) extends NsPlain

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  implicit private val config: YamlConfig = YamlConfig.default.withWrappedSubtypes

  private def check(value: NsRoot)(yaml: String): Unit = {
    KindlingsYamlEncoder.toYamlString[NsRoot](value).trim ==> yaml
    KindlingsYamlDecoder.fromYamlString[NsRoot](yaml) ==> Right(value)
  }

  test("a nested sealed trait is written and read with its own instance") {
    check(NsCustomA(1))("NsCustom: a-1")
    check(NsCustomB)("NsCustom: b")
  }

  test("a nested sealed trait without an instance is derived, inside of its own name") {
    check(NsPlainA(1))("NsPlain: \n  NsPlainA: \n    a: 1")
  }
}
