package hearth.kindlings.catsderivation

import hearth.MacroSuite
import hearth.kindlings.catsderivation.extensions.*

final case class CatsTree(value: Int, children: List[CatsTree])

/** A collection field whose elements have no instance in scope (here: the type being derived) is compared element by
  * element - never as the `::`/`Nil` hierarchy, whose `::` has a `private[scala]` field (0.4.0 compared only the first
  * element, 0.4.1 read the field with `productElement`).
  */
final class CollectionFieldsSpec extends MacroSuite {

  private val eq: cats.kernel.Eq[CatsTree] = cats.kernel.Eq.derived
  private val order: cats.kernel.Order[CatsTree] = cats.kernel.Order.derived
  private val partialOrder: cats.kernel.PartialOrder[CatsTree] = cats.kernel.PartialOrder.derived
  private val hash: cats.kernel.Hash[CatsTree] = cats.kernel.Hash.derived

  private val a = CatsTree(1, List(CatsTree(2, Nil), CatsTree(3, Nil)))
  private val b = CatsTree(1, List(CatsTree(2, Nil), CatsTree(4, Nil)))
  private val c = CatsTree(1, List(CatsTree(2, Nil)))

  test("Eq compares every element of a collection field") {
    eq.eqv(a, a) ==> true
    eq.eqv(a, b) ==> false
    eq.eqv(a, c) ==> false
  }

  test("Order and PartialOrder compare collection fields lexicographically") {
    order.compare(a, a) ==> 0
    assert(order.compare(a, b) < 0)
    assert(order.compare(c, a) < 0)
    partialOrder.partialCompare(a, a) ==> 0.0
    assert(partialOrder.partialCompare(a, b) < 0)
    assert(partialOrder.partialCompare(c, a) < 0)
  }

  test("Hash hashes every element of a collection field") {
    hash.hash(a) ==> hash.hash(CatsTree(1, List(CatsTree(2, Nil), CatsTree(3, Nil))))
    assert(hash.hash(a) != hash.hash(b))
  }
}
