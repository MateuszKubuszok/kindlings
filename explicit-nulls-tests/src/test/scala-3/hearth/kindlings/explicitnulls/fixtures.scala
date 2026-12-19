package hearth.kindlings.explicitnulls

// The usual shapes a derivation handles, derived by every module with `-Yexplicit-nulls` (see build.sbt). No instance
// of these types is given, so every module derives the elements, fields and subtypes itself (kubuszok/kindlings#440).

final case class Item(id: Int, name: String)
final case class Collections(
    list: List[Item],
    vector: Vector[Item],
    set: Set[Item],
    byName: Map[String, Item],
    maybe: Option[Item],
    nested: Item,
    label: String = "default"
)
sealed trait Shape
final case class Circle(radius: Double) extends Shape
final case class Square(side: Double) extends Shape
case object NoShape extends Shape
enum Color {
  case Red, Green
}
final case class Wrapper(value: Int) extends AnyVal
final case class Tree(value: Int, children: List[Tree])
final case class BuiltIns(long: Long, double: Double, boolean: Boolean, char: Char, short: Short)
// built-ins of the JSON modules, whose readers take a default value (`null` in the generated code)
final case class JsonBuiltIns(
    bigInt: BigInt,
    bigDecimal: BigDecimal,
    uuid: java.util.UUID,
    instant: java.time.Instant,
    localDate: java.time.LocalDate,
    duration: java.time.Duration
)
final case class Everything(
    collections: Collections,
    shape: Shape,
    color: Color,
    wrapper: Wrapper,
    tree: Tree,
    text: String,
    optionalText: Option[String],
    builtIns: BuiltIns
)

object Fixtures {
  val item: Item = Item(1, "one")
  val everything: Everything = Everything(
    Collections(List(item), Vector(item), Set(item), Map("one" -> item), Some(item), item),
    Circle(1.0),
    Color.Green,
    Wrapper(2),
    Tree(1, List(Tree(2, Nil))),
    "text",
    None,
    BuiltIns(1L, 1.5, true, 'c', 2.toShort)
  )
}
