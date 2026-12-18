package hearth.kindlings.sconfigderivation

import hearth.MacroSuite
import org.ekrich.config.ConfigRenderOptions

final case class ScPrivate(a: Int, private val b: String, c: Boolean) {
  def bValue: String = b
}
object ScPrivate {
  val writer: ConfigWriter[ScPrivate] = ConfigWriter.derived[ScPrivate]
}
final case class ScPrivateOutside(a: Int, private val b: String)

// A derivation reads only the fields accessible where it is expanded: a `private val` constructor field inside the
// class or its companion object, and nowhere else (there it is a compile error naming the field, never a read around
// its visibility nor a field silently left out).
final class PrivateFieldsSpec extends MacroSuite {

  test("derived in the companion object, private val constructor fields are written and read") {
    val value = ScPrivate(1, "two", c = true)
    val written = ScPrivate.writer.to(value)
    val rendered = written.render(ConfigRenderOptions.concise)
    assert(rendered.contains("\"b\":\"two\""), rendered)
    assert(rendered.contains("\"c\":true"), rendered)
    ConfigReader.derived[ScPrivate].from(written) ==> Right(value)
  }

  test("a private val constructor field is a compile error where it is not accessible") {
    compileErrors(
      "hearth.kindlings.sconfigderivation.ConfigWriter.derived[hearth.kindlings.sconfigderivation.ScPrivateOutside]"
    ).check(
      "the field `b` of hearth.kindlings.sconfigderivation.ScPrivateOutside is private",
      "Derive the instance inside hearth.kindlings.sconfigderivation.ScPrivateOutside or its companion object, or provide the instance yourself"
    )
  }
}
