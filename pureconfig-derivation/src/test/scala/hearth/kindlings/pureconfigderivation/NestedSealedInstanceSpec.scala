package hearth.kindlings.pureconfigderivation

import hearth.MacroSuite
import com.typesafe.config.{ConfigFactory, ConfigRenderOptions}
import pureconfig.{ConfigReader, ConfigWriter}

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val reader: ConfigReader[NsCustom] =
    ConfigReader.intConfigReader.map(a => if (a == 0) NsCustomB else NsCustomA(a))
  implicit val writer: ConfigWriter[NsCustom] = ConfigWriter.intConfigWriter.contramap {
    case NsCustomA(a) => a
    case NsCustomB    => 0
  }
}

// a nested sealed trait without an instance: its subtypes are derived
sealed trait NsPlain extends NsRoot
final case class NsPlainA(a: Int) extends NsPlain

// a nested sealed class which is not abstract: `new NsClass(1)` is none of its subtypes
sealed trait NsWithClass
sealed class NsClass(val n: Int) extends NsWithClass
final case class NsClassChild(k: Int) extends NsClass(k)

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  implicit private val config: PureConfig = PureConfig().withWrappedSubtypes
  private val reader = KindlingsConfigReader.derived[NsRoot]
  private val writer = KindlingsConfigWriter.derived[NsRoot]

  private def check(value: NsRoot)(hocon: String): Unit = {
    writer.to(value).render(ConfigRenderOptions.concise) ==> hocon
    reader.from(ConfigFactory.parseString(hocon).root) ==> Right(value)
  }

  test("a nested sealed trait is written and read with its own instance") {
    check(NsCustomA(1))("""{"ns-custom":1}""")
    check(NsCustomB)("""{"ns-custom":0}""")
  }

  test("a nested sealed trait without an instance is derived, inside of its own name") {
    check(NsPlainA(1))("""{"ns-plain":{"ns-plain-a":{"a":1}}}""")
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("KindlingsConfigWriter.derived[NsWithClass]").check(
      "The sealed class hearth.kindlings.pureconfigderivation.NsClass is not abstract",
      "make it abstract, or provide an instance for it"
    )
  }
}
