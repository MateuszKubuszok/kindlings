package hearth.kindlings.ubjsonderivation

import hearth.MacroSuite
import hearth.kindlings.ubjsonderivation.internal.runtime.UBJsonDerivationUtils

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
  implicit val codec: UBJsonValueCodec[ShCustom] = new UBJsonValueCodec[ShCustom] {
    def nullValue: ShCustom = null
    def encode(writer: UBJsonWriter, value: ShCustom): Unit = writer.writeString("custom")
    def decode(reader: UBJsonReader): ShCustom = reader.decodeError("not used")
  }
}

sealed trait ShWithClass
sealed class ShClass(val n: Int) extends ShWithClass
final case class ShClassChild(k: Int) extends ShClass(k)

// (its subtype cannot be a case class)
sealed trait ShWithCaseClass
sealed case class ShBase(v: Int) extends ShWithCaseClass
object ShZero extends ShBase(0)

final class SealedHierarchyShapesSpec extends MacroSuite {

  private def roundTrip[A](value: A)(codec: UBJsonValueCodec[A]): A =
    UBJsonDerivationUtils.readFromBytes[A](UBJsonDerivationUtils.writeToBytes[A](value)(codec))(codec)

  test("leaves sharing a simple name are a compilation error, unless they are written under different ones") {
    compileErrors("UBJsonValueCodec.derived[ShSameNames]").check(
      "Duplicated discriminator defined for ADT base",
      "'ShGreen'"
    )

    val codec = UBJsonValueCodec.derived[ShRenamed]
    val values = List[ShRenamed](ShBlue(1), ShRenamedNested.ShBlue(2))
    values.map(roundTrip(_)(codec)) ==> values
  }

  test("an instance of a nested sealed trait is not used, its leaves are written directly (as jsoniter-scala does)") {
    // (the custom instance cannot decode)
    roundTrip[ShRoot](ShCustomLeaf(1))(UBJsonValueCodec.derived[ShRoot]) ==> ShCustomLeaf(1)
  }

  test("a nested sealed class which is not abstract is a compilation error") {
    compileErrors("UBJsonValueCodec.derived[ShWithClass]").check(
      "hearth.kindlings.ubjsonderivation.ShClass: a sealed class that is not abstract can have instances which are none of its subtypes",
      "Make it abstract"
    )
  }

  test("a nested sealed case class is one of the leaves, next to its subtypes") {
    val base: ShWithCaseClass = ShBase(1)
    val zero: ShWithCaseClass = ShZero
    def check(codec: UBJsonValueCodec[ShWithCaseClass]): Unit = {
      roundTrip(base)(codec) ==> base
      assert(roundTrip(zero)(codec) eq zero)
    }
    check(UBJsonValueCodec.derived[ShWithCaseClass])
    locally {
      implicit val config: UBJsonConfig = UBJsonConfig().withDiscriminator("type")
      check(UBJsonValueCodec.derived[ShWithCaseClass])
    }
  }
}
