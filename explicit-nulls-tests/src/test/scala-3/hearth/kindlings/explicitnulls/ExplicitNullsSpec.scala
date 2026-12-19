package hearth.kindlings.explicitnulls

final class ExplicitNullsSpec extends hearth.MacroSuite {

  test("the instances derived with -Yexplicit-nulls work") {
    val value = Fixtures.everything
    CirceInstances.decEverything.decodeJson(CirceInstances.encEverything(value)) ==> Right(value)
    assert(CatsInstances.eqEverything.eqv(value, value))
    assert(DiffInstances.diffEverything.diff(value, value).isIdentical)
    assert(CatsInstances.showEverything.show(value).contains("Green"))
  }

  test("the avro instances with computed fields and runtime names, derived with -Yexplicit-nulls, work") {
    val value = Fixtures.everything
    AvroWithOptions.decEverything.decode(AvroWithOptions.encEverything.encode(value)) ==> value
    AvroWithOptions.encEverything.schema.getFullName ==> "app.renamed"
    val computed = AvroComputed(2, 3)
    AvroWithOptions.decComputed.decode(AvroWithOptions.encComputed.encode(computed)) ==> computed
    AvroWithOptions.schemaComputed.schema.getField("total").name ==> "total"
    AvroWithOptions.singleton.getDoc ==> "a renamed record"
  }
}
