package hearth.kindlings.xmlderivation

import hearth.MacroSuite

sealed trait NsRoot
final case class NsLeaf(n: Int) extends NsRoot

// a nested sealed trait with its own instance, which has to be used for all its subtypes
sealed trait NsCustom extends NsRoot
final case class NsCustomA(a: Int) extends NsCustom
case object NsCustomB extends NsCustom
object NsCustom {
  implicit val encoder: XmlEncoder[NsCustom] = new XmlEncoder[NsCustom] {
    def encode(value: NsCustom, elementName: String): scala.xml.Elem = {
      val text = value match {
        case NsCustomA(a) => a.toString
        case NsCustomB    => "b"
      }
      scala.xml.Elem(null, elementName, scala.xml.Null, scala.xml.TopScope, true, scala.xml.Text(text))
    }
  }
  implicit val decoder: XmlDecoder[NsCustom] = new XmlDecoder[NsCustom] {
    def decode(elem: scala.xml.Elem): Either[XmlDecodingError, NsCustom] =
      Right(if (elem.text == "b") NsCustomB else NsCustomA(elem.text.toInt))
  }
}

// a nested sealed trait without an instance: its subtypes are derived
sealed trait NsPlain extends NsRoot
final case class NsPlainA(a: Int) extends NsPlain

/** Instances which users provide for a sealed trait nested in the derived one. */
final class NestedSealedInstanceSpec extends MacroSuite {

  private val encoder = KindlingsXmlEncoder.derived[NsRoot]
  private val decoder = KindlingsXmlDecoder.derived[NsRoot]

  private def check(value: NsRoot)(xml: String): Unit = {
    val elem = encoder.encode(value, "root")
    elem.toString ==> xml
    decoder.decode(elem) ==> Right(value)
  }

  test("a nested sealed trait is written and read with its own instance, under its own name") {
    check(NsCustomA(1))("""<root type="NsCustom">1</root>""")
    check(NsCustomB)("""<root type="NsCustom">b</root>""")
  }

  test("the subtypes of a nested sealed trait without an instance are written under their own names") {
    check(NsPlainA(1))("""<root type="NsPlainA"><a>1</a></root>""")
  }
}
