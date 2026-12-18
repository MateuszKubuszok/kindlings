package hearth.kindlings.fastshowpretty

// Issue #409: a sealed trait of 257 subtypes (K1 = an empty case class, Oi = case objects), each with an instance of its own.
// Plain, mechanically generated source. The instances of the whole trait are derived in files of their own (the Scala 3
// typer's stack use grows with the number of subtypes, and the repository builds with -Xss4M).

sealed trait ManyInst409
object ManyInst409 {
  final case class K1() extends ManyInst409
  case object O1 extends ManyInst409
  case object O2 extends ManyInst409
  case object O3 extends ManyInst409
  case object O4 extends ManyInst409
  case object O5 extends ManyInst409
  case object O6 extends ManyInst409
  case object O7 extends ManyInst409
  case object O8 extends ManyInst409
  case object O9 extends ManyInst409
  case object O10 extends ManyInst409
  case object O11 extends ManyInst409
  case object O12 extends ManyInst409
  case object O13 extends ManyInst409
  case object O14 extends ManyInst409
  case object O15 extends ManyInst409
  case object O16 extends ManyInst409
  case object O17 extends ManyInst409
  case object O18 extends ManyInst409
  case object O19 extends ManyInst409
  case object O20 extends ManyInst409
  case object O21 extends ManyInst409
  case object O22 extends ManyInst409
  case object O23 extends ManyInst409
  case object O24 extends ManyInst409
  case object O25 extends ManyInst409
  case object O26 extends ManyInst409
  case object O27 extends ManyInst409
  case object O28 extends ManyInst409
  case object O29 extends ManyInst409
  case object O30 extends ManyInst409
  case object O31 extends ManyInst409
  case object O32 extends ManyInst409
  case object O33 extends ManyInst409
  case object O34 extends ManyInst409
  case object O35 extends ManyInst409
  case object O36 extends ManyInst409
  case object O37 extends ManyInst409
  case object O38 extends ManyInst409
  case object O39 extends ManyInst409
  case object O40 extends ManyInst409
  case object O41 extends ManyInst409
  case object O42 extends ManyInst409
  case object O43 extends ManyInst409
  case object O44 extends ManyInst409
  case object O45 extends ManyInst409
  case object O46 extends ManyInst409
  case object O47 extends ManyInst409
  case object O48 extends ManyInst409
  case object O49 extends ManyInst409
  case object O50 extends ManyInst409
  case object O51 extends ManyInst409
  case object O52 extends ManyInst409
  case object O53 extends ManyInst409
  case object O54 extends ManyInst409
  case object O55 extends ManyInst409
  case object O56 extends ManyInst409
  case object O57 extends ManyInst409
  case object O58 extends ManyInst409
  case object O59 extends ManyInst409
  case object O60 extends ManyInst409
  case object O61 extends ManyInst409
  case object O62 extends ManyInst409
  case object O63 extends ManyInst409
  case object O64 extends ManyInst409
  case object O65 extends ManyInst409
  case object O66 extends ManyInst409
  case object O67 extends ManyInst409
  case object O68 extends ManyInst409
  case object O69 extends ManyInst409
  case object O70 extends ManyInst409
  case object O71 extends ManyInst409
  case object O72 extends ManyInst409
  case object O73 extends ManyInst409
  case object O74 extends ManyInst409
  case object O75 extends ManyInst409
  case object O76 extends ManyInst409
  case object O77 extends ManyInst409
  case object O78 extends ManyInst409
  case object O79 extends ManyInst409
  case object O80 extends ManyInst409
  case object O81 extends ManyInst409
  case object O82 extends ManyInst409
  case object O83 extends ManyInst409
  case object O84 extends ManyInst409
  case object O85 extends ManyInst409
  case object O86 extends ManyInst409
  case object O87 extends ManyInst409
  case object O88 extends ManyInst409
  case object O89 extends ManyInst409
  case object O90 extends ManyInst409
  case object O91 extends ManyInst409
  case object O92 extends ManyInst409
  case object O93 extends ManyInst409
  case object O94 extends ManyInst409
  case object O95 extends ManyInst409
  case object O96 extends ManyInst409
  case object O97 extends ManyInst409
  case object O98 extends ManyInst409
  case object O99 extends ManyInst409
  case object O100 extends ManyInst409
  case object O101 extends ManyInst409
  case object O102 extends ManyInst409
  case object O103 extends ManyInst409
  case object O104 extends ManyInst409
  case object O105 extends ManyInst409
  case object O106 extends ManyInst409
  case object O107 extends ManyInst409
  case object O108 extends ManyInst409
  case object O109 extends ManyInst409
  case object O110 extends ManyInst409
  case object O111 extends ManyInst409
  case object O112 extends ManyInst409
  case object O113 extends ManyInst409
  case object O114 extends ManyInst409
  case object O115 extends ManyInst409
  case object O116 extends ManyInst409
  case object O117 extends ManyInst409
  case object O118 extends ManyInst409
  case object O119 extends ManyInst409
  case object O120 extends ManyInst409
  case object O121 extends ManyInst409
  case object O122 extends ManyInst409
  case object O123 extends ManyInst409
  case object O124 extends ManyInst409
  case object O125 extends ManyInst409
  case object O126 extends ManyInst409
  case object O127 extends ManyInst409
  case object O128 extends ManyInst409
  case object O129 extends ManyInst409
  case object O130 extends ManyInst409
  case object O131 extends ManyInst409
  case object O132 extends ManyInst409
  case object O133 extends ManyInst409
  case object O134 extends ManyInst409
  case object O135 extends ManyInst409
  case object O136 extends ManyInst409
  case object O137 extends ManyInst409
  case object O138 extends ManyInst409
  case object O139 extends ManyInst409
  case object O140 extends ManyInst409
  case object O141 extends ManyInst409
  case object O142 extends ManyInst409
  case object O143 extends ManyInst409
  case object O144 extends ManyInst409
  case object O145 extends ManyInst409
  case object O146 extends ManyInst409
  case object O147 extends ManyInst409
  case object O148 extends ManyInst409
  case object O149 extends ManyInst409
  case object O150 extends ManyInst409
  case object O151 extends ManyInst409
  case object O152 extends ManyInst409
  case object O153 extends ManyInst409
  case object O154 extends ManyInst409
  case object O155 extends ManyInst409
  case object O156 extends ManyInst409
  case object O157 extends ManyInst409
  case object O158 extends ManyInst409
  case object O159 extends ManyInst409
  case object O160 extends ManyInst409
  case object O161 extends ManyInst409
  case object O162 extends ManyInst409
  case object O163 extends ManyInst409
  case object O164 extends ManyInst409
  case object O165 extends ManyInst409
  case object O166 extends ManyInst409
  case object O167 extends ManyInst409
  case object O168 extends ManyInst409
  case object O169 extends ManyInst409
  case object O170 extends ManyInst409
  case object O171 extends ManyInst409
  case object O172 extends ManyInst409
  case object O173 extends ManyInst409
  case object O174 extends ManyInst409
  case object O175 extends ManyInst409
  case object O176 extends ManyInst409
  case object O177 extends ManyInst409
  case object O178 extends ManyInst409
  case object O179 extends ManyInst409
  case object O180 extends ManyInst409
  case object O181 extends ManyInst409
  case object O182 extends ManyInst409
  case object O183 extends ManyInst409
  case object O184 extends ManyInst409
  case object O185 extends ManyInst409
  case object O186 extends ManyInst409
  case object O187 extends ManyInst409
  case object O188 extends ManyInst409
  case object O189 extends ManyInst409
  case object O190 extends ManyInst409
  case object O191 extends ManyInst409
  case object O192 extends ManyInst409
  case object O193 extends ManyInst409
  case object O194 extends ManyInst409
  case object O195 extends ManyInst409
  case object O196 extends ManyInst409
  case object O197 extends ManyInst409
  case object O198 extends ManyInst409
  case object O199 extends ManyInst409
  case object O200 extends ManyInst409
  case object O201 extends ManyInst409
  case object O202 extends ManyInst409
  case object O203 extends ManyInst409
  case object O204 extends ManyInst409
  case object O205 extends ManyInst409
  case object O206 extends ManyInst409
  case object O207 extends ManyInst409
  case object O208 extends ManyInst409
  case object O209 extends ManyInst409
  case object O210 extends ManyInst409
  case object O211 extends ManyInst409
  case object O212 extends ManyInst409
  case object O213 extends ManyInst409
  case object O214 extends ManyInst409
  case object O215 extends ManyInst409
  case object O216 extends ManyInst409
  case object O217 extends ManyInst409
  case object O218 extends ManyInst409
  case object O219 extends ManyInst409
  case object O220 extends ManyInst409
  case object O221 extends ManyInst409
  case object O222 extends ManyInst409
  case object O223 extends ManyInst409
  case object O224 extends ManyInst409
  case object O225 extends ManyInst409
  case object O226 extends ManyInst409
  case object O227 extends ManyInst409
  case object O228 extends ManyInst409
  case object O229 extends ManyInst409
  case object O230 extends ManyInst409
  case object O231 extends ManyInst409
  case object O232 extends ManyInst409
  case object O233 extends ManyInst409
  case object O234 extends ManyInst409
  case object O235 extends ManyInst409
  case object O236 extends ManyInst409
  case object O237 extends ManyInst409
  case object O238 extends ManyInst409
  case object O239 extends ManyInst409
  case object O240 extends ManyInst409
  case object O241 extends ManyInst409
  case object O242 extends ManyInst409
  case object O243 extends ManyInst409
  case object O244 extends ManyInst409
  case object O245 extends ManyInst409
  case object O246 extends ManyInst409
  case object O247 extends ManyInst409
  case object O248 extends ManyInst409
  case object O249 extends ManyInst409
  case object O250 extends ManyInst409
  case object O251 extends ManyInst409
  implicit val iFsK1: FastShowPretty[ManyInst409.K1] = FastShowPretty.derived[ManyInst409.K1]
  implicit val iFsO1: FastShowPretty[ManyInst409.O1.type] = FastShowPretty.derived[ManyInst409.O1.type]
  implicit val iFsO2: FastShowPretty[ManyInst409.O2.type] = FastShowPretty.derived[ManyInst409.O2.type]
  implicit val iFsO3: FastShowPretty[ManyInst409.O3.type] = FastShowPretty.derived[ManyInst409.O3.type]
  implicit val iFsO4: FastShowPretty[ManyInst409.O4.type] = FastShowPretty.derived[ManyInst409.O4.type]
  implicit val iFsO5: FastShowPretty[ManyInst409.O5.type] = FastShowPretty.derived[ManyInst409.O5.type]
  implicit val iFsO6: FastShowPretty[ManyInst409.O6.type] = FastShowPretty.derived[ManyInst409.O6.type]
  implicit val iFsO7: FastShowPretty[ManyInst409.O7.type] = FastShowPretty.derived[ManyInst409.O7.type]
  implicit val iFsO8: FastShowPretty[ManyInst409.O8.type] = FastShowPretty.derived[ManyInst409.O8.type]
  implicit val iFsO9: FastShowPretty[ManyInst409.O9.type] = FastShowPretty.derived[ManyInst409.O9.type]
  implicit val iFsO10: FastShowPretty[ManyInst409.O10.type] = FastShowPretty.derived[ManyInst409.O10.type]
  implicit val iFsO11: FastShowPretty[ManyInst409.O11.type] = FastShowPretty.derived[ManyInst409.O11.type]
  implicit val iFsO12: FastShowPretty[ManyInst409.O12.type] = FastShowPretty.derived[ManyInst409.O12.type]
  implicit val iFsO13: FastShowPretty[ManyInst409.O13.type] = FastShowPretty.derived[ManyInst409.O13.type]
  implicit val iFsO14: FastShowPretty[ManyInst409.O14.type] = FastShowPretty.derived[ManyInst409.O14.type]
  implicit val iFsO15: FastShowPretty[ManyInst409.O15.type] = FastShowPretty.derived[ManyInst409.O15.type]
  implicit val iFsO16: FastShowPretty[ManyInst409.O16.type] = FastShowPretty.derived[ManyInst409.O16.type]
  implicit val iFsO17: FastShowPretty[ManyInst409.O17.type] = FastShowPretty.derived[ManyInst409.O17.type]
  implicit val iFsO18: FastShowPretty[ManyInst409.O18.type] = FastShowPretty.derived[ManyInst409.O18.type]
  implicit val iFsO19: FastShowPretty[ManyInst409.O19.type] = FastShowPretty.derived[ManyInst409.O19.type]
  implicit val iFsO20: FastShowPretty[ManyInst409.O20.type] = FastShowPretty.derived[ManyInst409.O20.type]
  implicit val iFsO21: FastShowPretty[ManyInst409.O21.type] = FastShowPretty.derived[ManyInst409.O21.type]
  implicit val iFsO22: FastShowPretty[ManyInst409.O22.type] = FastShowPretty.derived[ManyInst409.O22.type]
  implicit val iFsO23: FastShowPretty[ManyInst409.O23.type] = FastShowPretty.derived[ManyInst409.O23.type]
  implicit val iFsO24: FastShowPretty[ManyInst409.O24.type] = FastShowPretty.derived[ManyInst409.O24.type]
  implicit val iFsO25: FastShowPretty[ManyInst409.O25.type] = FastShowPretty.derived[ManyInst409.O25.type]
  implicit val iFsO26: FastShowPretty[ManyInst409.O26.type] = FastShowPretty.derived[ManyInst409.O26.type]
  implicit val iFsO27: FastShowPretty[ManyInst409.O27.type] = FastShowPretty.derived[ManyInst409.O27.type]
  implicit val iFsO28: FastShowPretty[ManyInst409.O28.type] = FastShowPretty.derived[ManyInst409.O28.type]
  implicit val iFsO29: FastShowPretty[ManyInst409.O29.type] = FastShowPretty.derived[ManyInst409.O29.type]
  implicit val iFsO30: FastShowPretty[ManyInst409.O30.type] = FastShowPretty.derived[ManyInst409.O30.type]
  implicit val iFsO31: FastShowPretty[ManyInst409.O31.type] = FastShowPretty.derived[ManyInst409.O31.type]
  implicit val iFsO32: FastShowPretty[ManyInst409.O32.type] = FastShowPretty.derived[ManyInst409.O32.type]
  implicit val iFsO33: FastShowPretty[ManyInst409.O33.type] = FastShowPretty.derived[ManyInst409.O33.type]
  implicit val iFsO34: FastShowPretty[ManyInst409.O34.type] = FastShowPretty.derived[ManyInst409.O34.type]
  implicit val iFsO35: FastShowPretty[ManyInst409.O35.type] = FastShowPretty.derived[ManyInst409.O35.type]
  implicit val iFsO36: FastShowPretty[ManyInst409.O36.type] = FastShowPretty.derived[ManyInst409.O36.type]
  implicit val iFsO37: FastShowPretty[ManyInst409.O37.type] = FastShowPretty.derived[ManyInst409.O37.type]
  implicit val iFsO38: FastShowPretty[ManyInst409.O38.type] = FastShowPretty.derived[ManyInst409.O38.type]
  implicit val iFsO39: FastShowPretty[ManyInst409.O39.type] = FastShowPretty.derived[ManyInst409.O39.type]
  implicit val iFsO40: FastShowPretty[ManyInst409.O40.type] = FastShowPretty.derived[ManyInst409.O40.type]
  implicit val iFsO41: FastShowPretty[ManyInst409.O41.type] = FastShowPretty.derived[ManyInst409.O41.type]
  implicit val iFsO42: FastShowPretty[ManyInst409.O42.type] = FastShowPretty.derived[ManyInst409.O42.type]
  implicit val iFsO43: FastShowPretty[ManyInst409.O43.type] = FastShowPretty.derived[ManyInst409.O43.type]
  implicit val iFsO44: FastShowPretty[ManyInst409.O44.type] = FastShowPretty.derived[ManyInst409.O44.type]
  implicit val iFsO45: FastShowPretty[ManyInst409.O45.type] = FastShowPretty.derived[ManyInst409.O45.type]
  implicit val iFsO46: FastShowPretty[ManyInst409.O46.type] = FastShowPretty.derived[ManyInst409.O46.type]
  implicit val iFsO47: FastShowPretty[ManyInst409.O47.type] = FastShowPretty.derived[ManyInst409.O47.type]
  implicit val iFsO48: FastShowPretty[ManyInst409.O48.type] = FastShowPretty.derived[ManyInst409.O48.type]
  implicit val iFsO49: FastShowPretty[ManyInst409.O49.type] = FastShowPretty.derived[ManyInst409.O49.type]
  implicit val iFsO50: FastShowPretty[ManyInst409.O50.type] = FastShowPretty.derived[ManyInst409.O50.type]
  implicit val iFsO51: FastShowPretty[ManyInst409.O51.type] = FastShowPretty.derived[ManyInst409.O51.type]
  implicit val iFsO52: FastShowPretty[ManyInst409.O52.type] = FastShowPretty.derived[ManyInst409.O52.type]
  implicit val iFsO53: FastShowPretty[ManyInst409.O53.type] = FastShowPretty.derived[ManyInst409.O53.type]
  implicit val iFsO54: FastShowPretty[ManyInst409.O54.type] = FastShowPretty.derived[ManyInst409.O54.type]
  implicit val iFsO55: FastShowPretty[ManyInst409.O55.type] = FastShowPretty.derived[ManyInst409.O55.type]
  implicit val iFsO56: FastShowPretty[ManyInst409.O56.type] = FastShowPretty.derived[ManyInst409.O56.type]
  implicit val iFsO57: FastShowPretty[ManyInst409.O57.type] = FastShowPretty.derived[ManyInst409.O57.type]
  implicit val iFsO58: FastShowPretty[ManyInst409.O58.type] = FastShowPretty.derived[ManyInst409.O58.type]
  implicit val iFsO59: FastShowPretty[ManyInst409.O59.type] = FastShowPretty.derived[ManyInst409.O59.type]
  implicit val iFsO60: FastShowPretty[ManyInst409.O60.type] = FastShowPretty.derived[ManyInst409.O60.type]
  implicit val iFsO61: FastShowPretty[ManyInst409.O61.type] = FastShowPretty.derived[ManyInst409.O61.type]
  implicit val iFsO62: FastShowPretty[ManyInst409.O62.type] = FastShowPretty.derived[ManyInst409.O62.type]
  implicit val iFsO63: FastShowPretty[ManyInst409.O63.type] = FastShowPretty.derived[ManyInst409.O63.type]
  implicit val iFsO64: FastShowPretty[ManyInst409.O64.type] = FastShowPretty.derived[ManyInst409.O64.type]
  implicit val iFsO65: FastShowPretty[ManyInst409.O65.type] = FastShowPretty.derived[ManyInst409.O65.type]
  implicit val iFsO66: FastShowPretty[ManyInst409.O66.type] = FastShowPretty.derived[ManyInst409.O66.type]
  implicit val iFsO67: FastShowPretty[ManyInst409.O67.type] = FastShowPretty.derived[ManyInst409.O67.type]
  implicit val iFsO68: FastShowPretty[ManyInst409.O68.type] = FastShowPretty.derived[ManyInst409.O68.type]
  implicit val iFsO69: FastShowPretty[ManyInst409.O69.type] = FastShowPretty.derived[ManyInst409.O69.type]
  implicit val iFsO70: FastShowPretty[ManyInst409.O70.type] = FastShowPretty.derived[ManyInst409.O70.type]
  implicit val iFsO71: FastShowPretty[ManyInst409.O71.type] = FastShowPretty.derived[ManyInst409.O71.type]
  implicit val iFsO72: FastShowPretty[ManyInst409.O72.type] = FastShowPretty.derived[ManyInst409.O72.type]
  implicit val iFsO73: FastShowPretty[ManyInst409.O73.type] = FastShowPretty.derived[ManyInst409.O73.type]
  implicit val iFsO74: FastShowPretty[ManyInst409.O74.type] = FastShowPretty.derived[ManyInst409.O74.type]
  implicit val iFsO75: FastShowPretty[ManyInst409.O75.type] = FastShowPretty.derived[ManyInst409.O75.type]
  implicit val iFsO76: FastShowPretty[ManyInst409.O76.type] = FastShowPretty.derived[ManyInst409.O76.type]
  implicit val iFsO77: FastShowPretty[ManyInst409.O77.type] = FastShowPretty.derived[ManyInst409.O77.type]
  implicit val iFsO78: FastShowPretty[ManyInst409.O78.type] = FastShowPretty.derived[ManyInst409.O78.type]
  implicit val iFsO79: FastShowPretty[ManyInst409.O79.type] = FastShowPretty.derived[ManyInst409.O79.type]
  implicit val iFsO80: FastShowPretty[ManyInst409.O80.type] = FastShowPretty.derived[ManyInst409.O80.type]
  implicit val iFsO81: FastShowPretty[ManyInst409.O81.type] = FastShowPretty.derived[ManyInst409.O81.type]
  implicit val iFsO82: FastShowPretty[ManyInst409.O82.type] = FastShowPretty.derived[ManyInst409.O82.type]
  implicit val iFsO83: FastShowPretty[ManyInst409.O83.type] = FastShowPretty.derived[ManyInst409.O83.type]
  implicit val iFsO84: FastShowPretty[ManyInst409.O84.type] = FastShowPretty.derived[ManyInst409.O84.type]
  implicit val iFsO85: FastShowPretty[ManyInst409.O85.type] = FastShowPretty.derived[ManyInst409.O85.type]
  implicit val iFsO86: FastShowPretty[ManyInst409.O86.type] = FastShowPretty.derived[ManyInst409.O86.type]
  implicit val iFsO87: FastShowPretty[ManyInst409.O87.type] = FastShowPretty.derived[ManyInst409.O87.type]
  implicit val iFsO88: FastShowPretty[ManyInst409.O88.type] = FastShowPretty.derived[ManyInst409.O88.type]
  implicit val iFsO89: FastShowPretty[ManyInst409.O89.type] = FastShowPretty.derived[ManyInst409.O89.type]
  implicit val iFsO90: FastShowPretty[ManyInst409.O90.type] = FastShowPretty.derived[ManyInst409.O90.type]
  implicit val iFsO91: FastShowPretty[ManyInst409.O91.type] = FastShowPretty.derived[ManyInst409.O91.type]
  implicit val iFsO92: FastShowPretty[ManyInst409.O92.type] = FastShowPretty.derived[ManyInst409.O92.type]
  implicit val iFsO93: FastShowPretty[ManyInst409.O93.type] = FastShowPretty.derived[ManyInst409.O93.type]
  implicit val iFsO94: FastShowPretty[ManyInst409.O94.type] = FastShowPretty.derived[ManyInst409.O94.type]
  implicit val iFsO95: FastShowPretty[ManyInst409.O95.type] = FastShowPretty.derived[ManyInst409.O95.type]
  implicit val iFsO96: FastShowPretty[ManyInst409.O96.type] = FastShowPretty.derived[ManyInst409.O96.type]
  implicit val iFsO97: FastShowPretty[ManyInst409.O97.type] = FastShowPretty.derived[ManyInst409.O97.type]
  implicit val iFsO98: FastShowPretty[ManyInst409.O98.type] = FastShowPretty.derived[ManyInst409.O98.type]
  implicit val iFsO99: FastShowPretty[ManyInst409.O99.type] = FastShowPretty.derived[ManyInst409.O99.type]
  implicit val iFsO100: FastShowPretty[ManyInst409.O100.type] = FastShowPretty.derived[ManyInst409.O100.type]
  implicit val iFsO101: FastShowPretty[ManyInst409.O101.type] = FastShowPretty.derived[ManyInst409.O101.type]
  implicit val iFsO102: FastShowPretty[ManyInst409.O102.type] = FastShowPretty.derived[ManyInst409.O102.type]
  implicit val iFsO103: FastShowPretty[ManyInst409.O103.type] = FastShowPretty.derived[ManyInst409.O103.type]
  implicit val iFsO104: FastShowPretty[ManyInst409.O104.type] = FastShowPretty.derived[ManyInst409.O104.type]
  implicit val iFsO105: FastShowPretty[ManyInst409.O105.type] = FastShowPretty.derived[ManyInst409.O105.type]
  implicit val iFsO106: FastShowPretty[ManyInst409.O106.type] = FastShowPretty.derived[ManyInst409.O106.type]
  implicit val iFsO107: FastShowPretty[ManyInst409.O107.type] = FastShowPretty.derived[ManyInst409.O107.type]
  implicit val iFsO108: FastShowPretty[ManyInst409.O108.type] = FastShowPretty.derived[ManyInst409.O108.type]
  implicit val iFsO109: FastShowPretty[ManyInst409.O109.type] = FastShowPretty.derived[ManyInst409.O109.type]
  implicit val iFsO110: FastShowPretty[ManyInst409.O110.type] = FastShowPretty.derived[ManyInst409.O110.type]
  implicit val iFsO111: FastShowPretty[ManyInst409.O111.type] = FastShowPretty.derived[ManyInst409.O111.type]
  implicit val iFsO112: FastShowPretty[ManyInst409.O112.type] = FastShowPretty.derived[ManyInst409.O112.type]
  implicit val iFsO113: FastShowPretty[ManyInst409.O113.type] = FastShowPretty.derived[ManyInst409.O113.type]
  implicit val iFsO114: FastShowPretty[ManyInst409.O114.type] = FastShowPretty.derived[ManyInst409.O114.type]
  implicit val iFsO115: FastShowPretty[ManyInst409.O115.type] = FastShowPretty.derived[ManyInst409.O115.type]
  implicit val iFsO116: FastShowPretty[ManyInst409.O116.type] = FastShowPretty.derived[ManyInst409.O116.type]
  implicit val iFsO117: FastShowPretty[ManyInst409.O117.type] = FastShowPretty.derived[ManyInst409.O117.type]
  implicit val iFsO118: FastShowPretty[ManyInst409.O118.type] = FastShowPretty.derived[ManyInst409.O118.type]
  implicit val iFsO119: FastShowPretty[ManyInst409.O119.type] = FastShowPretty.derived[ManyInst409.O119.type]
  implicit val iFsO120: FastShowPretty[ManyInst409.O120.type] = FastShowPretty.derived[ManyInst409.O120.type]
  implicit val iFsO121: FastShowPretty[ManyInst409.O121.type] = FastShowPretty.derived[ManyInst409.O121.type]
  implicit val iFsO122: FastShowPretty[ManyInst409.O122.type] = FastShowPretty.derived[ManyInst409.O122.type]
  implicit val iFsO123: FastShowPretty[ManyInst409.O123.type] = FastShowPretty.derived[ManyInst409.O123.type]
  implicit val iFsO124: FastShowPretty[ManyInst409.O124.type] = FastShowPretty.derived[ManyInst409.O124.type]
  implicit val iFsO125: FastShowPretty[ManyInst409.O125.type] = FastShowPretty.derived[ManyInst409.O125.type]
  implicit val iFsO126: FastShowPretty[ManyInst409.O126.type] = FastShowPretty.derived[ManyInst409.O126.type]
  implicit val iFsO127: FastShowPretty[ManyInst409.O127.type] = FastShowPretty.derived[ManyInst409.O127.type]
  implicit val iFsO128: FastShowPretty[ManyInst409.O128.type] = FastShowPretty.derived[ManyInst409.O128.type]
  implicit val iFsO129: FastShowPretty[ManyInst409.O129.type] = FastShowPretty.derived[ManyInst409.O129.type]
  implicit val iFsO130: FastShowPretty[ManyInst409.O130.type] = FastShowPretty.derived[ManyInst409.O130.type]
  implicit val iFsO131: FastShowPretty[ManyInst409.O131.type] = FastShowPretty.derived[ManyInst409.O131.type]
  implicit val iFsO132: FastShowPretty[ManyInst409.O132.type] = FastShowPretty.derived[ManyInst409.O132.type]
  implicit val iFsO133: FastShowPretty[ManyInst409.O133.type] = FastShowPretty.derived[ManyInst409.O133.type]
  implicit val iFsO134: FastShowPretty[ManyInst409.O134.type] = FastShowPretty.derived[ManyInst409.O134.type]
  implicit val iFsO135: FastShowPretty[ManyInst409.O135.type] = FastShowPretty.derived[ManyInst409.O135.type]
  implicit val iFsO136: FastShowPretty[ManyInst409.O136.type] = FastShowPretty.derived[ManyInst409.O136.type]
  implicit val iFsO137: FastShowPretty[ManyInst409.O137.type] = FastShowPretty.derived[ManyInst409.O137.type]
  implicit val iFsO138: FastShowPretty[ManyInst409.O138.type] = FastShowPretty.derived[ManyInst409.O138.type]
  implicit val iFsO139: FastShowPretty[ManyInst409.O139.type] = FastShowPretty.derived[ManyInst409.O139.type]
  implicit val iFsO140: FastShowPretty[ManyInst409.O140.type] = FastShowPretty.derived[ManyInst409.O140.type]
  implicit val iFsO141: FastShowPretty[ManyInst409.O141.type] = FastShowPretty.derived[ManyInst409.O141.type]
  implicit val iFsO142: FastShowPretty[ManyInst409.O142.type] = FastShowPretty.derived[ManyInst409.O142.type]
  implicit val iFsO143: FastShowPretty[ManyInst409.O143.type] = FastShowPretty.derived[ManyInst409.O143.type]
  implicit val iFsO144: FastShowPretty[ManyInst409.O144.type] = FastShowPretty.derived[ManyInst409.O144.type]
  implicit val iFsO145: FastShowPretty[ManyInst409.O145.type] = FastShowPretty.derived[ManyInst409.O145.type]
  implicit val iFsO146: FastShowPretty[ManyInst409.O146.type] = FastShowPretty.derived[ManyInst409.O146.type]
  implicit val iFsO147: FastShowPretty[ManyInst409.O147.type] = FastShowPretty.derived[ManyInst409.O147.type]
  implicit val iFsO148: FastShowPretty[ManyInst409.O148.type] = FastShowPretty.derived[ManyInst409.O148.type]
  implicit val iFsO149: FastShowPretty[ManyInst409.O149.type] = FastShowPretty.derived[ManyInst409.O149.type]
  implicit val iFsO150: FastShowPretty[ManyInst409.O150.type] = FastShowPretty.derived[ManyInst409.O150.type]
  implicit val iFsO151: FastShowPretty[ManyInst409.O151.type] = FastShowPretty.derived[ManyInst409.O151.type]
  implicit val iFsO152: FastShowPretty[ManyInst409.O152.type] = FastShowPretty.derived[ManyInst409.O152.type]
  implicit val iFsO153: FastShowPretty[ManyInst409.O153.type] = FastShowPretty.derived[ManyInst409.O153.type]
  implicit val iFsO154: FastShowPretty[ManyInst409.O154.type] = FastShowPretty.derived[ManyInst409.O154.type]
  implicit val iFsO155: FastShowPretty[ManyInst409.O155.type] = FastShowPretty.derived[ManyInst409.O155.type]
  implicit val iFsO156: FastShowPretty[ManyInst409.O156.type] = FastShowPretty.derived[ManyInst409.O156.type]
  implicit val iFsO157: FastShowPretty[ManyInst409.O157.type] = FastShowPretty.derived[ManyInst409.O157.type]
  implicit val iFsO158: FastShowPretty[ManyInst409.O158.type] = FastShowPretty.derived[ManyInst409.O158.type]
  implicit val iFsO159: FastShowPretty[ManyInst409.O159.type] = FastShowPretty.derived[ManyInst409.O159.type]
  implicit val iFsO160: FastShowPretty[ManyInst409.O160.type] = FastShowPretty.derived[ManyInst409.O160.type]
  implicit val iFsO161: FastShowPretty[ManyInst409.O161.type] = FastShowPretty.derived[ManyInst409.O161.type]
  implicit val iFsO162: FastShowPretty[ManyInst409.O162.type] = FastShowPretty.derived[ManyInst409.O162.type]
  implicit val iFsO163: FastShowPretty[ManyInst409.O163.type] = FastShowPretty.derived[ManyInst409.O163.type]
  implicit val iFsO164: FastShowPretty[ManyInst409.O164.type] = FastShowPretty.derived[ManyInst409.O164.type]
  implicit val iFsO165: FastShowPretty[ManyInst409.O165.type] = FastShowPretty.derived[ManyInst409.O165.type]
  implicit val iFsO166: FastShowPretty[ManyInst409.O166.type] = FastShowPretty.derived[ManyInst409.O166.type]
  implicit val iFsO167: FastShowPretty[ManyInst409.O167.type] = FastShowPretty.derived[ManyInst409.O167.type]
  implicit val iFsO168: FastShowPretty[ManyInst409.O168.type] = FastShowPretty.derived[ManyInst409.O168.type]
  implicit val iFsO169: FastShowPretty[ManyInst409.O169.type] = FastShowPretty.derived[ManyInst409.O169.type]
  implicit val iFsO170: FastShowPretty[ManyInst409.O170.type] = FastShowPretty.derived[ManyInst409.O170.type]
  implicit val iFsO171: FastShowPretty[ManyInst409.O171.type] = FastShowPretty.derived[ManyInst409.O171.type]
  implicit val iFsO172: FastShowPretty[ManyInst409.O172.type] = FastShowPretty.derived[ManyInst409.O172.type]
  implicit val iFsO173: FastShowPretty[ManyInst409.O173.type] = FastShowPretty.derived[ManyInst409.O173.type]
  implicit val iFsO174: FastShowPretty[ManyInst409.O174.type] = FastShowPretty.derived[ManyInst409.O174.type]
  implicit val iFsO175: FastShowPretty[ManyInst409.O175.type] = FastShowPretty.derived[ManyInst409.O175.type]
  implicit val iFsO176: FastShowPretty[ManyInst409.O176.type] = FastShowPretty.derived[ManyInst409.O176.type]
  implicit val iFsO177: FastShowPretty[ManyInst409.O177.type] = FastShowPretty.derived[ManyInst409.O177.type]
  implicit val iFsO178: FastShowPretty[ManyInst409.O178.type] = FastShowPretty.derived[ManyInst409.O178.type]
  implicit val iFsO179: FastShowPretty[ManyInst409.O179.type] = FastShowPretty.derived[ManyInst409.O179.type]
  implicit val iFsO180: FastShowPretty[ManyInst409.O180.type] = FastShowPretty.derived[ManyInst409.O180.type]
  implicit val iFsO181: FastShowPretty[ManyInst409.O181.type] = FastShowPretty.derived[ManyInst409.O181.type]
  implicit val iFsO182: FastShowPretty[ManyInst409.O182.type] = FastShowPretty.derived[ManyInst409.O182.type]
  implicit val iFsO183: FastShowPretty[ManyInst409.O183.type] = FastShowPretty.derived[ManyInst409.O183.type]
  implicit val iFsO184: FastShowPretty[ManyInst409.O184.type] = FastShowPretty.derived[ManyInst409.O184.type]
  implicit val iFsO185: FastShowPretty[ManyInst409.O185.type] = FastShowPretty.derived[ManyInst409.O185.type]
  implicit val iFsO186: FastShowPretty[ManyInst409.O186.type] = FastShowPretty.derived[ManyInst409.O186.type]
  implicit val iFsO187: FastShowPretty[ManyInst409.O187.type] = FastShowPretty.derived[ManyInst409.O187.type]
  implicit val iFsO188: FastShowPretty[ManyInst409.O188.type] = FastShowPretty.derived[ManyInst409.O188.type]
  implicit val iFsO189: FastShowPretty[ManyInst409.O189.type] = FastShowPretty.derived[ManyInst409.O189.type]
  implicit val iFsO190: FastShowPretty[ManyInst409.O190.type] = FastShowPretty.derived[ManyInst409.O190.type]
  implicit val iFsO191: FastShowPretty[ManyInst409.O191.type] = FastShowPretty.derived[ManyInst409.O191.type]
  implicit val iFsO192: FastShowPretty[ManyInst409.O192.type] = FastShowPretty.derived[ManyInst409.O192.type]
  implicit val iFsO193: FastShowPretty[ManyInst409.O193.type] = FastShowPretty.derived[ManyInst409.O193.type]
  implicit val iFsO194: FastShowPretty[ManyInst409.O194.type] = FastShowPretty.derived[ManyInst409.O194.type]
  implicit val iFsO195: FastShowPretty[ManyInst409.O195.type] = FastShowPretty.derived[ManyInst409.O195.type]
  implicit val iFsO196: FastShowPretty[ManyInst409.O196.type] = FastShowPretty.derived[ManyInst409.O196.type]
  implicit val iFsO197: FastShowPretty[ManyInst409.O197.type] = FastShowPretty.derived[ManyInst409.O197.type]
  implicit val iFsO198: FastShowPretty[ManyInst409.O198.type] = FastShowPretty.derived[ManyInst409.O198.type]
  implicit val iFsO199: FastShowPretty[ManyInst409.O199.type] = FastShowPretty.derived[ManyInst409.O199.type]
  implicit val iFsO200: FastShowPretty[ManyInst409.O200.type] = FastShowPretty.derived[ManyInst409.O200.type]
  implicit val iFsO201: FastShowPretty[ManyInst409.O201.type] = FastShowPretty.derived[ManyInst409.O201.type]
  implicit val iFsO202: FastShowPretty[ManyInst409.O202.type] = FastShowPretty.derived[ManyInst409.O202.type]
  implicit val iFsO203: FastShowPretty[ManyInst409.O203.type] = FastShowPretty.derived[ManyInst409.O203.type]
  implicit val iFsO204: FastShowPretty[ManyInst409.O204.type] = FastShowPretty.derived[ManyInst409.O204.type]
  implicit val iFsO205: FastShowPretty[ManyInst409.O205.type] = FastShowPretty.derived[ManyInst409.O205.type]
  implicit val iFsO206: FastShowPretty[ManyInst409.O206.type] = FastShowPretty.derived[ManyInst409.O206.type]
  implicit val iFsO207: FastShowPretty[ManyInst409.O207.type] = FastShowPretty.derived[ManyInst409.O207.type]
  implicit val iFsO208: FastShowPretty[ManyInst409.O208.type] = FastShowPretty.derived[ManyInst409.O208.type]
  implicit val iFsO209: FastShowPretty[ManyInst409.O209.type] = FastShowPretty.derived[ManyInst409.O209.type]
  implicit val iFsO210: FastShowPretty[ManyInst409.O210.type] = FastShowPretty.derived[ManyInst409.O210.type]
  implicit val iFsO211: FastShowPretty[ManyInst409.O211.type] = FastShowPretty.derived[ManyInst409.O211.type]
  implicit val iFsO212: FastShowPretty[ManyInst409.O212.type] = FastShowPretty.derived[ManyInst409.O212.type]
  implicit val iFsO213: FastShowPretty[ManyInst409.O213.type] = FastShowPretty.derived[ManyInst409.O213.type]
  implicit val iFsO214: FastShowPretty[ManyInst409.O214.type] = FastShowPretty.derived[ManyInst409.O214.type]
  implicit val iFsO215: FastShowPretty[ManyInst409.O215.type] = FastShowPretty.derived[ManyInst409.O215.type]
  implicit val iFsO216: FastShowPretty[ManyInst409.O216.type] = FastShowPretty.derived[ManyInst409.O216.type]
  implicit val iFsO217: FastShowPretty[ManyInst409.O217.type] = FastShowPretty.derived[ManyInst409.O217.type]
  implicit val iFsO218: FastShowPretty[ManyInst409.O218.type] = FastShowPretty.derived[ManyInst409.O218.type]
  implicit val iFsO219: FastShowPretty[ManyInst409.O219.type] = FastShowPretty.derived[ManyInst409.O219.type]
  implicit val iFsO220: FastShowPretty[ManyInst409.O220.type] = FastShowPretty.derived[ManyInst409.O220.type]
  implicit val iFsO221: FastShowPretty[ManyInst409.O221.type] = FastShowPretty.derived[ManyInst409.O221.type]
  implicit val iFsO222: FastShowPretty[ManyInst409.O222.type] = FastShowPretty.derived[ManyInst409.O222.type]
  implicit val iFsO223: FastShowPretty[ManyInst409.O223.type] = FastShowPretty.derived[ManyInst409.O223.type]
  implicit val iFsO224: FastShowPretty[ManyInst409.O224.type] = FastShowPretty.derived[ManyInst409.O224.type]
  implicit val iFsO225: FastShowPretty[ManyInst409.O225.type] = FastShowPretty.derived[ManyInst409.O225.type]
  implicit val iFsO226: FastShowPretty[ManyInst409.O226.type] = FastShowPretty.derived[ManyInst409.O226.type]
  implicit val iFsO227: FastShowPretty[ManyInst409.O227.type] = FastShowPretty.derived[ManyInst409.O227.type]
  implicit val iFsO228: FastShowPretty[ManyInst409.O228.type] = FastShowPretty.derived[ManyInst409.O228.type]
  implicit val iFsO229: FastShowPretty[ManyInst409.O229.type] = FastShowPretty.derived[ManyInst409.O229.type]
  implicit val iFsO230: FastShowPretty[ManyInst409.O230.type] = FastShowPretty.derived[ManyInst409.O230.type]
  implicit val iFsO231: FastShowPretty[ManyInst409.O231.type] = FastShowPretty.derived[ManyInst409.O231.type]
  implicit val iFsO232: FastShowPretty[ManyInst409.O232.type] = FastShowPretty.derived[ManyInst409.O232.type]
  implicit val iFsO233: FastShowPretty[ManyInst409.O233.type] = FastShowPretty.derived[ManyInst409.O233.type]
  implicit val iFsO234: FastShowPretty[ManyInst409.O234.type] = FastShowPretty.derived[ManyInst409.O234.type]
  implicit val iFsO235: FastShowPretty[ManyInst409.O235.type] = FastShowPretty.derived[ManyInst409.O235.type]
  implicit val iFsO236: FastShowPretty[ManyInst409.O236.type] = FastShowPretty.derived[ManyInst409.O236.type]
  implicit val iFsO237: FastShowPretty[ManyInst409.O237.type] = FastShowPretty.derived[ManyInst409.O237.type]
  implicit val iFsO238: FastShowPretty[ManyInst409.O238.type] = FastShowPretty.derived[ManyInst409.O238.type]
  implicit val iFsO239: FastShowPretty[ManyInst409.O239.type] = FastShowPretty.derived[ManyInst409.O239.type]
  implicit val iFsO240: FastShowPretty[ManyInst409.O240.type] = FastShowPretty.derived[ManyInst409.O240.type]
  implicit val iFsO241: FastShowPretty[ManyInst409.O241.type] = FastShowPretty.derived[ManyInst409.O241.type]
  implicit val iFsO242: FastShowPretty[ManyInst409.O242.type] = FastShowPretty.derived[ManyInst409.O242.type]
  implicit val iFsO243: FastShowPretty[ManyInst409.O243.type] = FastShowPretty.derived[ManyInst409.O243.type]
  implicit val iFsO244: FastShowPretty[ManyInst409.O244.type] = FastShowPretty.derived[ManyInst409.O244.type]
  implicit val iFsO245: FastShowPretty[ManyInst409.O245.type] = FastShowPretty.derived[ManyInst409.O245.type]
  implicit val iFsO246: FastShowPretty[ManyInst409.O246.type] = FastShowPretty.derived[ManyInst409.O246.type]
  implicit val iFsO247: FastShowPretty[ManyInst409.O247.type] = FastShowPretty.derived[ManyInst409.O247.type]
  implicit val iFsO248: FastShowPretty[ManyInst409.O248.type] = FastShowPretty.derived[ManyInst409.O248.type]
  implicit val iFsO249: FastShowPretty[ManyInst409.O249.type] = FastShowPretty.derived[ManyInst409.O249.type]
  implicit val iFsO250: FastShowPretty[ManyInst409.O250.type] = FastShowPretty.derived[ManyInst409.O250.type]
  implicit val iFsO251: FastShowPretty[ManyInst409.O251.type] = FastShowPretty.derived[ManyInst409.O251.type]
}
