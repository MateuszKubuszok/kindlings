package hearth.kindlings.avroderivation

import hearth.MacroSuite
import hearth.kindlings.avroderivation.annotations.{avroName, avroNamespace}

/** Constants compiled in the same run as the derivations which read them (kubuszok/kindlings#437). */
object AvroAnnotationConstants {
  val Plain = "com.example.plain"
  final val Final = "com.example.final"
  final val RecordName = "Event"
}

@avroNamespace(AvroAnnotationConstants.Final) case class AvroNsFromFinalVal(x: Int)
@avroName(AvroAnnotationConstants.RecordName) case class AvroNameFromFinalVal(x: Int)
case class AvroInnerOfFinalNs(y: Int)
case class AvroOuterWithFinalNs(@avroNamespace(AvroAnnotationConstants.Final) inner: AvroInnerOfFinalNs)

final class AnnotationArgumentsSpec extends MacroSuite {

  group("annotation arguments (#437)") {

    test("a final val constant compiled in the same run is used") {
      AvroSchemaFor.schemaOf[AvroNsFromFinalVal].getNamespace ==> "com.example.final"
      AvroSchemaFor.schemaOf[AvroNameFromFinalVal].getName ==> "Event"
      AvroSchemaFor.schemaOf[AvroOuterWithFinalNs].getField("inner").schema.getNamespace ==> "com.example.final"
    }

    test("an argument which cannot be evaluated fails the derivation instead of being ignored") {
      compileErrors(
        """
        @hearth.kindlings.avroderivation.annotations.avroNamespace(hearth.kindlings.avroderivation.AvroAnnotationConstants.Plain)
        case class AvroNsFromPlainVal(x: Int)
        hearth.kindlings.avroderivation.AvroSchemaFor.schemaOf[AvroNsFromPlainVal]
        """
      ).check(
        "could not be evaluated at compile time",
        "Use a literal, or a constant"
      )
    }
  }
}
