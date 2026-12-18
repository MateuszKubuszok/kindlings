package hearth.kindlings.catsderivation.internal.runtime

/** Element-wise comparison and hashing of collections, used by the derived `Eq`, `Order`, `PartialOrder` and `Hash` for
  * a collection field: `item` is the derived instance of the elements, as a function.
  */
object CollectionRuntime {

  def eqv[A](xs: Iterable[A], ys: Iterable[A], item: (A, A) => Boolean): Boolean = {
    val xi = xs.iterator
    val yi = ys.iterator
    var equal = true
    while (equal && xi.hasNext && yi.hasNext) equal = item(xi.next(), yi.next())
    equal && !xi.hasNext && !yi.hasNext
  }

  /** Lexicographic, as cats' `Order[List[A]]`: the first non-equal elements decide, then the shorter collection is
    * smaller.
    */
  def compare[A](xs: Iterable[A], ys: Iterable[A], item: (A, A) => Int): Int = {
    val xi = xs.iterator
    val yi = ys.iterator
    var result = 0
    while (result == 0 && xi.hasNext && yi.hasNext) result = item(xi.next(), yi.next())
    if (result != 0) result else if (xi.hasNext) 1 else if (yi.hasNext) -1 else 0
  }

  /** Lexicographic, as cats' `PartialOrder[List[A]]`: the first elements whose comparison is not `0.0` decide (`NaN`
    * when they are not comparable), then the shorter collection is smaller.
    */
  def partialCompare[A](xs: Iterable[A], ys: Iterable[A], item: (A, A) => Double): Double = {
    val xi = xs.iterator
    val yi = ys.iterator
    var result = 0.0
    while (result == 0.0 && xi.hasNext && yi.hasNext) result = item(xi.next(), yi.next())
    if (result != 0.0) result else if (xi.hasNext) 1.0 else if (yi.hasNext) -1.0 else 0.0
  }

  def hash[A](xs: Iterable[A], item: A => Int): Int =
    scala.util.hashing.MurmurHash3.orderedHash(xs.iterator.map(item))
}
