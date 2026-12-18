package hearth.kindlings.policytest.viaimport

import hearth.kindlings.fastshowpretty.FastShowPretty
import hearth.kindlings.policytest.model.Imported1

// Bringing the opt-in marker into scope permits structural derivation here even though this package is NOT on
// `allowedScopes` - the build also sets `fastShowPrettyDerivation.policy.optInByImport=true`.
//
// This module's tests compile with `-Wunused:imports,locals,privates` and `-Werror`: each way of providing the marker
// below has to count as used, as the derived code references it (kubuszok/kindlings#438).

object ImportedInstances {
  import hearth.kindlings.fastshowpretty.policy.allowDerivationForFastShowPretty

  val instance: FastShowPretty[Imported1] = FastShowPretty.derived[Imported1]
}

object LocalMarkerInstances {

  val instance: FastShowPretty[Imported1] = {
    implicit val allow: FastShowPretty.AllowDerivation = FastShowPretty.AllowDerivation
    FastShowPretty.derived[Imported1]
  }
}

object PrivateMarkerInstances {
  implicit private val allow: FastShowPretty.AllowDerivation = FastShowPretty.AllowDerivation

  val instance: FastShowPretty[Imported1] = FastShowPretty.derived[Imported1]
}
