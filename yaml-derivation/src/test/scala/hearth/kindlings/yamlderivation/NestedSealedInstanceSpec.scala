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

// a nested sealed class which is not abstract: `new NsClass(1)` is none of its subtypes
sealed trait NsWithClass
sealed class NsClass(val n: Int) extends NsWithClass
final case class NsClassChild(k: Int) extends NsClass(k)

// the same, but with its own instance
sealed trait NsWithOwnClass
sealed class NsOwnClass(val n: Int) extends NsWithOwnClass
final case class NsOwnClassChild(k: Int) extends NsOwnClass(k)
object NsOwnClass {
  implicit val encoder: YamlEncoder[NsOwnClass] = YamlEncoder.forInt.mapContra[NsOwnClass](_.n)
}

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

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("KindlingsYamlEncoder.derived[NsWithClass]").check(
      "The sealed class hearth.kindlings.yamlderivation.NsClass is not abstract",
      "make it abstract, or provide an instance for it"
    )
  }

  test("a nested sealed class which is not abstract can have its own instance") {
    KindlingsYamlEncoder.toYamlString[NsWithOwnClass](new NsOwnClass(1)).trim ==> "NsOwnClass: 1"
    KindlingsYamlEncoder.toYamlString[NsWithOwnClass](NsOwnClassChild(2)).trim ==> "NsOwnClass: 2"
  }
}
