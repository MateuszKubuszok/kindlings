package hearth.kindlings.yamlderivation

import hearth.MacroSuite

/** Deriving for a sealed trait with 601 subtypes needs a tree as deep as one level per subtype unless the dispatch is
  * flat: it overflowed the stack of the compiler (the repository builds with -Xss4M).
  */
final class DeepDispatchSpec extends MacroSuite {

  test("every kind of subtype survives an encode/decode round trip") {
    // wrapped subtypes: without them the case objects encode alike (an empty mapping)
    implicit val config: YamlConfig = YamlConfig(wrappedSubtypes = true)
    val encoder = KindlingsYamlEncoder.derived[DeepDispatch]
    val decoder = KindlingsYamlDecoder.derived[DeepDispatch]
    List[DeepDispatch](DeepDispatch.K1(1), DeepDispatch.O1, DeepDispatch.O300, DeepDispatch.O600).foreach { value =>
      decoder.construct(encoder.asNode(value)) ==> Right(value)
    }
  }
}
