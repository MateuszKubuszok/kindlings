package hearth.kindlings.jsoniterderivation

import com.github.plokhotnyuk.jsoniter_scala.core.*
import hearth.MacroSuite

sealed trait ShSameNames
final case class ShGreen(a: Int) extends ShSameNames
object ShNested {
  final case class ShGreen(b: Int) extends ShSameNames
}

sealed trait ShRenamed
final case class ShBlue(a: Int) extends ShRenamed
object ShRenamedNested {
  @annotations.named("NestedBlue")
  final case class ShBlue(b: Int) extends ShRenamed
}

sealed trait ShRoot
sealed trait ShCustom extends ShRoot
final case class ShCustomLeaf(a: Int) extends ShCustom
object ShCustom {
  implicit val codec: JsonValueCodec[ShCustom] = new JsonValueCodec[ShCustom] {
    def nullValue: ShCustom = null
    def encodeValue(value: ShCustom, out: JsonWriter): Unit = out.writeVal("custom")
    def decodeValue(in: JsonReader, default: ShCustom): ShCustom = in.decodeError("not used")
  }
}

sealed trait ShWithClass
sealed class ShClass(val n: Int) extends ShWithClass
final case class ShClassChild(k: Int) extends ShClass(k)

final class SealedHierarchyShapesSpec extends MacroSuite {

  private def roundTrip[A](value: A)(codec: JsonValueCodec[A]): A =
    readFromString[A](writeToString[A](value)(codec))(codec)

  test("leaves sharing a simple name are a compilation error, unless they are written under different ones") {
    compileErrors("KindlingsJsonValueCodec.derived[ShSameNames]").check("Duplicated discriminator defined for ADT base", "'ShGreen'")

    val codec = KindlingsJsonValueCodec.derived[ShRenamed]
    val values = List[ShRenamed](ShBlue(1), ShRenamedNested.ShBlue(2))
    values.map(roundTrip(_)(codec)) ==> values
  }

  test("an instance of a nested sealed trait is not used, its leaves are written directly (as jsoniter-scala does)") {
    val codec = KindlingsJsonValueCodec.derived[ShRoot]
    writeToString[ShRoot](ShCustomLeaf(1))(codec) ==> """{"ShCustomLeaf":{"a":1}}"""
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("KindlingsJsonValueCodec.derived[ShWithClass]").check(
      "The sealed class hearth.kindlings.jsoniterderivation.ShClass is not abstract",
      "make it abstract"
    )
  }
}
