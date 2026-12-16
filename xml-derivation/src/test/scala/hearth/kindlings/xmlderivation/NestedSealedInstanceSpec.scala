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

// a nested sealed class which is not abstract: `new NsClass(1)` is none of its subtypes
sealed trait NsWithClass
sealed class NsClass(val n: Int) extends NsWithClass
final case class NsClassChild(k: Int) extends NsClass(k)

// the same, but with its own instance
sealed trait NsWithOwnClass
sealed class NsOwnClass(val n: Int) extends NsWithOwnClass
final case class NsOwnClassChild(k: Int) extends NsOwnClass(k)
object NsOwnClass {
  implicit val encoder: XmlEncoder[NsOwnClass] = new XmlEncoder[NsOwnClass] {
    def encode(value: NsOwnClass, elementName: String): scala.xml.Elem =
      scala.xml.Elem(null, elementName, scala.xml.Null, scala.xml.TopScope, true, scala.xml.Text(value.n.toString))
  }
}

// (its subtype cannot be a case class)
sealed trait NsWithCaseClass
sealed case class NsBase(v: Int) extends NsWithCaseClass
object NsZero extends NsBase(0)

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

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("KindlingsXmlEncoder.derived[NsWithClass]").check(
      "hearth.kindlings.xmlderivation.NsClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract, or (if instances of nested types are used) provide an instance for it"
    )
  }

  test("a nested sealed class which is not abstract can have its own instance") {
    val encoder = KindlingsXmlEncoder.derived[NsWithOwnClass]
    encoder.encode(new NsOwnClass(1), "root").toString ==> """<root type="NsOwnClass">1</root>"""
    encoder.encode(NsOwnClassChild(2), "root").toString ==> """<root type="NsOwnClass">2</root>"""
  }

  test("a nested sealed case class is written as a case class, next to its subtypes") {
    val encoder = KindlingsXmlEncoder.derived[NsWithCaseClass]
    val decoder = KindlingsXmlDecoder.derived[NsWithCaseClass]
    val base: NsWithCaseClass = NsBase(1)
    val zero: NsWithCaseClass = NsZero
    encoder.encode(base, "root").toString ==> """<root type="NsBase"><v>1</v></root>"""
    decoder.decode(encoder.encode(base, "root")) ==> Right(base)
    encoder.encode(zero, "root").toString ==> """<root type="NsZero"/>"""
    decoder.decode(encoder.encode(zero, "root")).map(_ eq zero) ==> Right(true)
  }
}
