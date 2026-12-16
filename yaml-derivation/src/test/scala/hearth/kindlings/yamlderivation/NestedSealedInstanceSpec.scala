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

// (its subtype cannot be a case class)
sealed trait NsWithCaseClass
sealed case class NsBase(v: Int) extends NsWithCaseClass
object NsZero extends NsBase(0)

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
      "hearth.kindlings.yamlderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }

  test("a nested sealed class which is not abstract can have its own instance") {
    KindlingsYamlEncoder.toYamlString[NsWithOwnClass](new NsOwnClass(1)).trim ==> "NsOwnClass: 1"
    KindlingsYamlEncoder.toYamlString[NsWithOwnClass](NsOwnClassChild(2)).trim ==> "NsOwnClass: 2"
  }

  test("a nested sealed case class is written as a case class, also its subtypes") {
    KindlingsYamlEncoder.toYamlString[NsWithCaseClass](NsBase(1)).trim ==> "NsBase: \n  v: 1"
    KindlingsYamlEncoder.toYamlString[NsWithCaseClass](NsZero).trim ==> "NsBase: \n  v: 0"
    KindlingsYamlDecoder.fromYamlString[NsWithCaseClass]("NsBase:\n  v: 1") ==> Right(NsBase(1))
  }
}
