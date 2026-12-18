package hearth.kindlings.xmlderivation

import hearth.MacroSuite

final case class XmlPrivate(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object XmlPrivate {
  val encoder: KindlingsXmlEncoder[XmlPrivate] = KindlingsXmlEncoder.derived[XmlPrivate]
}
final case class XmlPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, private val constructor fields are encoded and decoded") {
    val value = XmlPrivate(1, "two", c = true)
    val xml = XmlPrivate.encoder.encode(value, "p").toString
    assert(xml.contains("two"), xml)
    KindlingsXmlDecoder.fromXmlString[XmlPrivate](xml) ==> Right(value)
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.xmlderivation.KindlingsXmlEncoder.derived[hearth.kindlings.xmlderivation.XmlPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.xmlderivation.XmlPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.xmlderivation.XmlPrivateOutside or its companion object, or provide the instance yourself"
    )
  }
}
