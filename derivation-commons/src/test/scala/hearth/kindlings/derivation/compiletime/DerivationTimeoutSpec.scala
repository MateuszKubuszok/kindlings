package hearth.kindlings.derivation.compiletime

import java.util.concurrent.TimeUnit
import scala.concurrent.duration.FiniteDuration

final class DerivationTimeoutSpec extends hearth.MacroSuite {

  group("DerivationTimeout.Default") {

    test("default timeout is 5 seconds") {
      DerivationTimeout.Default ==> FiniteDuration(5, TimeUnit.SECONDS)
    }

    test("default timeout toSeconds is 5") {
      DerivationTimeout.Default.toSeconds ==> 5L
    }
  }
}
