package hearth.kindlings.pureconfigderivation

import com.typesafe.config.ConfigRenderOptions
import hearth.MacroSuite
import pureconfig.ConfigCursor

final case class PcPrivate(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object PcPrivate {
  val writer: KindlingsConfigWriter[PcPrivate] = KindlingsConfigWriter.derived[PcPrivate]
}
final case class PcPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, private val constructor fields are written and read, as pureconfig-generic") {
    val value = PcPrivate(1, "two", c = true)
    val written = PcPrivate.writer.to(value)
    written.render(ConfigRenderOptions.concise) ==> """{"a":1,"b":"two","c":true}"""
    KindlingsConfigReader.derived[PcPrivate].from(ConfigCursor(written, Nil)) ==> Right(value)
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.pureconfigderivation.KindlingsConfigWriter.derived[hearth.kindlings.pureconfigderivation.PcPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.pureconfigderivation.PcPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.pureconfigderivation.PcPrivateOutside or its companion object, or provide the instance yourself"
    )
  }
}
