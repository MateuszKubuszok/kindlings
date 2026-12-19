package hearth.kindlings.explicitnulls

final class ExplicitNullsSpec extends hearth.MacroSuite {

  test("the instances derived with -Yexplicit-nulls work") {
    val value = Fixtures.everything
    CirceInstances.decEverything.decodeJson(CirceInstances.encEverything(value)) ==> Right(value)
    assert(CatsInstances.eqEverything.eqv(value, value))
    assert(DiffInstances.diffEverything.diff(value, value).isIdentical)
    assert(CatsInstances.showEverything.show(value).contains("Green"))
  }
}
