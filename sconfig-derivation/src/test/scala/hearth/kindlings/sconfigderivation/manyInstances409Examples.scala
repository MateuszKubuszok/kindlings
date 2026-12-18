package hearth.kindlings.sconfigderivation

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
  case object O252 extends ManyInst409
  case object O253 extends ManyInst409
  case object O254 extends ManyInst409
  case object O255 extends ManyInst409
  case object O256 extends ManyInst409
  case object O257 extends ManyInst409
  case object O258 extends ManyInst409
  case object O259 extends ManyInst409
  implicit val iWrK1: ConfigWriter[ManyInst409.K1] = ConfigWriter.derived[ManyInst409.K1]
  implicit val iWrO1: ConfigWriter[ManyInst409.O1.type] = ConfigWriter.derived[ManyInst409.O1.type]
  implicit val iWrO2: ConfigWriter[ManyInst409.O2.type] = ConfigWriter.derived[ManyInst409.O2.type]
  implicit val iWrO3: ConfigWriter[ManyInst409.O3.type] = ConfigWriter.derived[ManyInst409.O3.type]
  implicit val iWrO4: ConfigWriter[ManyInst409.O4.type] = ConfigWriter.derived[ManyInst409.O4.type]
  implicit val iWrO5: ConfigWriter[ManyInst409.O5.type] = ConfigWriter.derived[ManyInst409.O5.type]
  implicit val iWrO6: ConfigWriter[ManyInst409.O6.type] = ConfigWriter.derived[ManyInst409.O6.type]
  implicit val iWrO7: ConfigWriter[ManyInst409.O7.type] = ConfigWriter.derived[ManyInst409.O7.type]
  implicit val iWrO8: ConfigWriter[ManyInst409.O8.type] = ConfigWriter.derived[ManyInst409.O8.type]
  implicit val iWrO9: ConfigWriter[ManyInst409.O9.type] = ConfigWriter.derived[ManyInst409.O9.type]
  implicit val iWrO10: ConfigWriter[ManyInst409.O10.type] = ConfigWriter.derived[ManyInst409.O10.type]
  implicit val iWrO11: ConfigWriter[ManyInst409.O11.type] = ConfigWriter.derived[ManyInst409.O11.type]
  implicit val iWrO12: ConfigWriter[ManyInst409.O12.type] = ConfigWriter.derived[ManyInst409.O12.type]
  implicit val iWrO13: ConfigWriter[ManyInst409.O13.type] = ConfigWriter.derived[ManyInst409.O13.type]
  implicit val iWrO14: ConfigWriter[ManyInst409.O14.type] = ConfigWriter.derived[ManyInst409.O14.type]
  implicit val iWrO15: ConfigWriter[ManyInst409.O15.type] = ConfigWriter.derived[ManyInst409.O15.type]
  implicit val iWrO16: ConfigWriter[ManyInst409.O16.type] = ConfigWriter.derived[ManyInst409.O16.type]
  implicit val iWrO17: ConfigWriter[ManyInst409.O17.type] = ConfigWriter.derived[ManyInst409.O17.type]
  implicit val iWrO18: ConfigWriter[ManyInst409.O18.type] = ConfigWriter.derived[ManyInst409.O18.type]
  implicit val iWrO19: ConfigWriter[ManyInst409.O19.type] = ConfigWriter.derived[ManyInst409.O19.type]
  implicit val iWrO20: ConfigWriter[ManyInst409.O20.type] = ConfigWriter.derived[ManyInst409.O20.type]
  implicit val iWrO21: ConfigWriter[ManyInst409.O21.type] = ConfigWriter.derived[ManyInst409.O21.type]
  implicit val iWrO22: ConfigWriter[ManyInst409.O22.type] = ConfigWriter.derived[ManyInst409.O22.type]
  implicit val iWrO23: ConfigWriter[ManyInst409.O23.type] = ConfigWriter.derived[ManyInst409.O23.type]
  implicit val iWrO24: ConfigWriter[ManyInst409.O24.type] = ConfigWriter.derived[ManyInst409.O24.type]
  implicit val iWrO25: ConfigWriter[ManyInst409.O25.type] = ConfigWriter.derived[ManyInst409.O25.type]
  implicit val iWrO26: ConfigWriter[ManyInst409.O26.type] = ConfigWriter.derived[ManyInst409.O26.type]
  implicit val iWrO27: ConfigWriter[ManyInst409.O27.type] = ConfigWriter.derived[ManyInst409.O27.type]
  implicit val iWrO28: ConfigWriter[ManyInst409.O28.type] = ConfigWriter.derived[ManyInst409.O28.type]
  implicit val iWrO29: ConfigWriter[ManyInst409.O29.type] = ConfigWriter.derived[ManyInst409.O29.type]
  implicit val iWrO30: ConfigWriter[ManyInst409.O30.type] = ConfigWriter.derived[ManyInst409.O30.type]
  implicit val iWrO31: ConfigWriter[ManyInst409.O31.type] = ConfigWriter.derived[ManyInst409.O31.type]
  implicit val iWrO32: ConfigWriter[ManyInst409.O32.type] = ConfigWriter.derived[ManyInst409.O32.type]
  implicit val iWrO33: ConfigWriter[ManyInst409.O33.type] = ConfigWriter.derived[ManyInst409.O33.type]
  implicit val iWrO34: ConfigWriter[ManyInst409.O34.type] = ConfigWriter.derived[ManyInst409.O34.type]
  implicit val iWrO35: ConfigWriter[ManyInst409.O35.type] = ConfigWriter.derived[ManyInst409.O35.type]
  implicit val iWrO36: ConfigWriter[ManyInst409.O36.type] = ConfigWriter.derived[ManyInst409.O36.type]
  implicit val iWrO37: ConfigWriter[ManyInst409.O37.type] = ConfigWriter.derived[ManyInst409.O37.type]
  implicit val iWrO38: ConfigWriter[ManyInst409.O38.type] = ConfigWriter.derived[ManyInst409.O38.type]
  implicit val iWrO39: ConfigWriter[ManyInst409.O39.type] = ConfigWriter.derived[ManyInst409.O39.type]
  implicit val iWrO40: ConfigWriter[ManyInst409.O40.type] = ConfigWriter.derived[ManyInst409.O40.type]
  implicit val iWrO41: ConfigWriter[ManyInst409.O41.type] = ConfigWriter.derived[ManyInst409.O41.type]
  implicit val iWrO42: ConfigWriter[ManyInst409.O42.type] = ConfigWriter.derived[ManyInst409.O42.type]
  implicit val iWrO43: ConfigWriter[ManyInst409.O43.type] = ConfigWriter.derived[ManyInst409.O43.type]
  implicit val iWrO44: ConfigWriter[ManyInst409.O44.type] = ConfigWriter.derived[ManyInst409.O44.type]
  implicit val iWrO45: ConfigWriter[ManyInst409.O45.type] = ConfigWriter.derived[ManyInst409.O45.type]
  implicit val iWrO46: ConfigWriter[ManyInst409.O46.type] = ConfigWriter.derived[ManyInst409.O46.type]
  implicit val iWrO47: ConfigWriter[ManyInst409.O47.type] = ConfigWriter.derived[ManyInst409.O47.type]
  implicit val iWrO48: ConfigWriter[ManyInst409.O48.type] = ConfigWriter.derived[ManyInst409.O48.type]
  implicit val iWrO49: ConfigWriter[ManyInst409.O49.type] = ConfigWriter.derived[ManyInst409.O49.type]
  implicit val iWrO50: ConfigWriter[ManyInst409.O50.type] = ConfigWriter.derived[ManyInst409.O50.type]
  implicit val iWrO51: ConfigWriter[ManyInst409.O51.type] = ConfigWriter.derived[ManyInst409.O51.type]
  implicit val iWrO52: ConfigWriter[ManyInst409.O52.type] = ConfigWriter.derived[ManyInst409.O52.type]
  implicit val iWrO53: ConfigWriter[ManyInst409.O53.type] = ConfigWriter.derived[ManyInst409.O53.type]
  implicit val iWrO54: ConfigWriter[ManyInst409.O54.type] = ConfigWriter.derived[ManyInst409.O54.type]
  implicit val iWrO55: ConfigWriter[ManyInst409.O55.type] = ConfigWriter.derived[ManyInst409.O55.type]
  implicit val iWrO56: ConfigWriter[ManyInst409.O56.type] = ConfigWriter.derived[ManyInst409.O56.type]
  implicit val iWrO57: ConfigWriter[ManyInst409.O57.type] = ConfigWriter.derived[ManyInst409.O57.type]
  implicit val iWrO58: ConfigWriter[ManyInst409.O58.type] = ConfigWriter.derived[ManyInst409.O58.type]
  implicit val iWrO59: ConfigWriter[ManyInst409.O59.type] = ConfigWriter.derived[ManyInst409.O59.type]
  implicit val iWrO60: ConfigWriter[ManyInst409.O60.type] = ConfigWriter.derived[ManyInst409.O60.type]
  implicit val iWrO61: ConfigWriter[ManyInst409.O61.type] = ConfigWriter.derived[ManyInst409.O61.type]
  implicit val iWrO62: ConfigWriter[ManyInst409.O62.type] = ConfigWriter.derived[ManyInst409.O62.type]
  implicit val iWrO63: ConfigWriter[ManyInst409.O63.type] = ConfigWriter.derived[ManyInst409.O63.type]
  implicit val iWrO64: ConfigWriter[ManyInst409.O64.type] = ConfigWriter.derived[ManyInst409.O64.type]
  implicit val iWrO65: ConfigWriter[ManyInst409.O65.type] = ConfigWriter.derived[ManyInst409.O65.type]
  implicit val iWrO66: ConfigWriter[ManyInst409.O66.type] = ConfigWriter.derived[ManyInst409.O66.type]
  implicit val iWrO67: ConfigWriter[ManyInst409.O67.type] = ConfigWriter.derived[ManyInst409.O67.type]
  implicit val iWrO68: ConfigWriter[ManyInst409.O68.type] = ConfigWriter.derived[ManyInst409.O68.type]
  implicit val iWrO69: ConfigWriter[ManyInst409.O69.type] = ConfigWriter.derived[ManyInst409.O69.type]
  implicit val iWrO70: ConfigWriter[ManyInst409.O70.type] = ConfigWriter.derived[ManyInst409.O70.type]
  implicit val iWrO71: ConfigWriter[ManyInst409.O71.type] = ConfigWriter.derived[ManyInst409.O71.type]
  implicit val iWrO72: ConfigWriter[ManyInst409.O72.type] = ConfigWriter.derived[ManyInst409.O72.type]
  implicit val iWrO73: ConfigWriter[ManyInst409.O73.type] = ConfigWriter.derived[ManyInst409.O73.type]
  implicit val iWrO74: ConfigWriter[ManyInst409.O74.type] = ConfigWriter.derived[ManyInst409.O74.type]
  implicit val iWrO75: ConfigWriter[ManyInst409.O75.type] = ConfigWriter.derived[ManyInst409.O75.type]
  implicit val iWrO76: ConfigWriter[ManyInst409.O76.type] = ConfigWriter.derived[ManyInst409.O76.type]
  implicit val iWrO77: ConfigWriter[ManyInst409.O77.type] = ConfigWriter.derived[ManyInst409.O77.type]
  implicit val iWrO78: ConfigWriter[ManyInst409.O78.type] = ConfigWriter.derived[ManyInst409.O78.type]
  implicit val iWrO79: ConfigWriter[ManyInst409.O79.type] = ConfigWriter.derived[ManyInst409.O79.type]
  implicit val iWrO80: ConfigWriter[ManyInst409.O80.type] = ConfigWriter.derived[ManyInst409.O80.type]
  implicit val iWrO81: ConfigWriter[ManyInst409.O81.type] = ConfigWriter.derived[ManyInst409.O81.type]
  implicit val iWrO82: ConfigWriter[ManyInst409.O82.type] = ConfigWriter.derived[ManyInst409.O82.type]
  implicit val iWrO83: ConfigWriter[ManyInst409.O83.type] = ConfigWriter.derived[ManyInst409.O83.type]
  implicit val iWrO84: ConfigWriter[ManyInst409.O84.type] = ConfigWriter.derived[ManyInst409.O84.type]
  implicit val iWrO85: ConfigWriter[ManyInst409.O85.type] = ConfigWriter.derived[ManyInst409.O85.type]
  implicit val iWrO86: ConfigWriter[ManyInst409.O86.type] = ConfigWriter.derived[ManyInst409.O86.type]
  implicit val iWrO87: ConfigWriter[ManyInst409.O87.type] = ConfigWriter.derived[ManyInst409.O87.type]
  implicit val iWrO88: ConfigWriter[ManyInst409.O88.type] = ConfigWriter.derived[ManyInst409.O88.type]
  implicit val iWrO89: ConfigWriter[ManyInst409.O89.type] = ConfigWriter.derived[ManyInst409.O89.type]
  implicit val iWrO90: ConfigWriter[ManyInst409.O90.type] = ConfigWriter.derived[ManyInst409.O90.type]
  implicit val iWrO91: ConfigWriter[ManyInst409.O91.type] = ConfigWriter.derived[ManyInst409.O91.type]
  implicit val iWrO92: ConfigWriter[ManyInst409.O92.type] = ConfigWriter.derived[ManyInst409.O92.type]
  implicit val iWrO93: ConfigWriter[ManyInst409.O93.type] = ConfigWriter.derived[ManyInst409.O93.type]
  implicit val iWrO94: ConfigWriter[ManyInst409.O94.type] = ConfigWriter.derived[ManyInst409.O94.type]
  implicit val iWrO95: ConfigWriter[ManyInst409.O95.type] = ConfigWriter.derived[ManyInst409.O95.type]
  implicit val iWrO96: ConfigWriter[ManyInst409.O96.type] = ConfigWriter.derived[ManyInst409.O96.type]
  implicit val iWrO97: ConfigWriter[ManyInst409.O97.type] = ConfigWriter.derived[ManyInst409.O97.type]
  implicit val iWrO98: ConfigWriter[ManyInst409.O98.type] = ConfigWriter.derived[ManyInst409.O98.type]
  implicit val iWrO99: ConfigWriter[ManyInst409.O99.type] = ConfigWriter.derived[ManyInst409.O99.type]
  implicit val iWrO100: ConfigWriter[ManyInst409.O100.type] = ConfigWriter.derived[ManyInst409.O100.type]
  implicit val iWrO101: ConfigWriter[ManyInst409.O101.type] = ConfigWriter.derived[ManyInst409.O101.type]
  implicit val iWrO102: ConfigWriter[ManyInst409.O102.type] = ConfigWriter.derived[ManyInst409.O102.type]
  implicit val iWrO103: ConfigWriter[ManyInst409.O103.type] = ConfigWriter.derived[ManyInst409.O103.type]
  implicit val iWrO104: ConfigWriter[ManyInst409.O104.type] = ConfigWriter.derived[ManyInst409.O104.type]
  implicit val iWrO105: ConfigWriter[ManyInst409.O105.type] = ConfigWriter.derived[ManyInst409.O105.type]
  implicit val iWrO106: ConfigWriter[ManyInst409.O106.type] = ConfigWriter.derived[ManyInst409.O106.type]
  implicit val iWrO107: ConfigWriter[ManyInst409.O107.type] = ConfigWriter.derived[ManyInst409.O107.type]
  implicit val iWrO108: ConfigWriter[ManyInst409.O108.type] = ConfigWriter.derived[ManyInst409.O108.type]
  implicit val iWrO109: ConfigWriter[ManyInst409.O109.type] = ConfigWriter.derived[ManyInst409.O109.type]
  implicit val iWrO110: ConfigWriter[ManyInst409.O110.type] = ConfigWriter.derived[ManyInst409.O110.type]
  implicit val iWrO111: ConfigWriter[ManyInst409.O111.type] = ConfigWriter.derived[ManyInst409.O111.type]
  implicit val iWrO112: ConfigWriter[ManyInst409.O112.type] = ConfigWriter.derived[ManyInst409.O112.type]
  implicit val iWrO113: ConfigWriter[ManyInst409.O113.type] = ConfigWriter.derived[ManyInst409.O113.type]
  implicit val iWrO114: ConfigWriter[ManyInst409.O114.type] = ConfigWriter.derived[ManyInst409.O114.type]
  implicit val iWrO115: ConfigWriter[ManyInst409.O115.type] = ConfigWriter.derived[ManyInst409.O115.type]
  implicit val iWrO116: ConfigWriter[ManyInst409.O116.type] = ConfigWriter.derived[ManyInst409.O116.type]
  implicit val iWrO117: ConfigWriter[ManyInst409.O117.type] = ConfigWriter.derived[ManyInst409.O117.type]
  implicit val iWrO118: ConfigWriter[ManyInst409.O118.type] = ConfigWriter.derived[ManyInst409.O118.type]
  implicit val iWrO119: ConfigWriter[ManyInst409.O119.type] = ConfigWriter.derived[ManyInst409.O119.type]
  implicit val iWrO120: ConfigWriter[ManyInst409.O120.type] = ConfigWriter.derived[ManyInst409.O120.type]
  implicit val iWrO121: ConfigWriter[ManyInst409.O121.type] = ConfigWriter.derived[ManyInst409.O121.type]
  implicit val iWrO122: ConfigWriter[ManyInst409.O122.type] = ConfigWriter.derived[ManyInst409.O122.type]
  implicit val iWrO123: ConfigWriter[ManyInst409.O123.type] = ConfigWriter.derived[ManyInst409.O123.type]
  implicit val iWrO124: ConfigWriter[ManyInst409.O124.type] = ConfigWriter.derived[ManyInst409.O124.type]
  implicit val iWrO125: ConfigWriter[ManyInst409.O125.type] = ConfigWriter.derived[ManyInst409.O125.type]
  implicit val iWrO126: ConfigWriter[ManyInst409.O126.type] = ConfigWriter.derived[ManyInst409.O126.type]
  implicit val iWrO127: ConfigWriter[ManyInst409.O127.type] = ConfigWriter.derived[ManyInst409.O127.type]
  implicit val iWrO128: ConfigWriter[ManyInst409.O128.type] = ConfigWriter.derived[ManyInst409.O128.type]
  implicit val iWrO129: ConfigWriter[ManyInst409.O129.type] = ConfigWriter.derived[ManyInst409.O129.type]
  implicit val iWrO130: ConfigWriter[ManyInst409.O130.type] = ConfigWriter.derived[ManyInst409.O130.type]
  implicit val iWrO131: ConfigWriter[ManyInst409.O131.type] = ConfigWriter.derived[ManyInst409.O131.type]
  implicit val iWrO132: ConfigWriter[ManyInst409.O132.type] = ConfigWriter.derived[ManyInst409.O132.type]
  implicit val iWrO133: ConfigWriter[ManyInst409.O133.type] = ConfigWriter.derived[ManyInst409.O133.type]
  implicit val iWrO134: ConfigWriter[ManyInst409.O134.type] = ConfigWriter.derived[ManyInst409.O134.type]
  implicit val iWrO135: ConfigWriter[ManyInst409.O135.type] = ConfigWriter.derived[ManyInst409.O135.type]
  implicit val iWrO136: ConfigWriter[ManyInst409.O136.type] = ConfigWriter.derived[ManyInst409.O136.type]
  implicit val iWrO137: ConfigWriter[ManyInst409.O137.type] = ConfigWriter.derived[ManyInst409.O137.type]
  implicit val iWrO138: ConfigWriter[ManyInst409.O138.type] = ConfigWriter.derived[ManyInst409.O138.type]
  implicit val iWrO139: ConfigWriter[ManyInst409.O139.type] = ConfigWriter.derived[ManyInst409.O139.type]
  implicit val iWrO140: ConfigWriter[ManyInst409.O140.type] = ConfigWriter.derived[ManyInst409.O140.type]
  implicit val iWrO141: ConfigWriter[ManyInst409.O141.type] = ConfigWriter.derived[ManyInst409.O141.type]
  implicit val iWrO142: ConfigWriter[ManyInst409.O142.type] = ConfigWriter.derived[ManyInst409.O142.type]
  implicit val iWrO143: ConfigWriter[ManyInst409.O143.type] = ConfigWriter.derived[ManyInst409.O143.type]
  implicit val iWrO144: ConfigWriter[ManyInst409.O144.type] = ConfigWriter.derived[ManyInst409.O144.type]
  implicit val iWrO145: ConfigWriter[ManyInst409.O145.type] = ConfigWriter.derived[ManyInst409.O145.type]
  implicit val iWrO146: ConfigWriter[ManyInst409.O146.type] = ConfigWriter.derived[ManyInst409.O146.type]
  implicit val iWrO147: ConfigWriter[ManyInst409.O147.type] = ConfigWriter.derived[ManyInst409.O147.type]
  implicit val iWrO148: ConfigWriter[ManyInst409.O148.type] = ConfigWriter.derived[ManyInst409.O148.type]
  implicit val iWrO149: ConfigWriter[ManyInst409.O149.type] = ConfigWriter.derived[ManyInst409.O149.type]
  implicit val iWrO150: ConfigWriter[ManyInst409.O150.type] = ConfigWriter.derived[ManyInst409.O150.type]
  implicit val iWrO151: ConfigWriter[ManyInst409.O151.type] = ConfigWriter.derived[ManyInst409.O151.type]
  implicit val iWrO152: ConfigWriter[ManyInst409.O152.type] = ConfigWriter.derived[ManyInst409.O152.type]
  implicit val iWrO153: ConfigWriter[ManyInst409.O153.type] = ConfigWriter.derived[ManyInst409.O153.type]
  implicit val iWrO154: ConfigWriter[ManyInst409.O154.type] = ConfigWriter.derived[ManyInst409.O154.type]
  implicit val iWrO155: ConfigWriter[ManyInst409.O155.type] = ConfigWriter.derived[ManyInst409.O155.type]
  implicit val iWrO156: ConfigWriter[ManyInst409.O156.type] = ConfigWriter.derived[ManyInst409.O156.type]
  implicit val iWrO157: ConfigWriter[ManyInst409.O157.type] = ConfigWriter.derived[ManyInst409.O157.type]
  implicit val iWrO158: ConfigWriter[ManyInst409.O158.type] = ConfigWriter.derived[ManyInst409.O158.type]
  implicit val iWrO159: ConfigWriter[ManyInst409.O159.type] = ConfigWriter.derived[ManyInst409.O159.type]
  implicit val iWrO160: ConfigWriter[ManyInst409.O160.type] = ConfigWriter.derived[ManyInst409.O160.type]
  implicit val iWrO161: ConfigWriter[ManyInst409.O161.type] = ConfigWriter.derived[ManyInst409.O161.type]
  implicit val iWrO162: ConfigWriter[ManyInst409.O162.type] = ConfigWriter.derived[ManyInst409.O162.type]
  implicit val iWrO163: ConfigWriter[ManyInst409.O163.type] = ConfigWriter.derived[ManyInst409.O163.type]
  implicit val iWrO164: ConfigWriter[ManyInst409.O164.type] = ConfigWriter.derived[ManyInst409.O164.type]
  implicit val iWrO165: ConfigWriter[ManyInst409.O165.type] = ConfigWriter.derived[ManyInst409.O165.type]
  implicit val iWrO166: ConfigWriter[ManyInst409.O166.type] = ConfigWriter.derived[ManyInst409.O166.type]
  implicit val iWrO167: ConfigWriter[ManyInst409.O167.type] = ConfigWriter.derived[ManyInst409.O167.type]
  implicit val iWrO168: ConfigWriter[ManyInst409.O168.type] = ConfigWriter.derived[ManyInst409.O168.type]
  implicit val iWrO169: ConfigWriter[ManyInst409.O169.type] = ConfigWriter.derived[ManyInst409.O169.type]
  implicit val iWrO170: ConfigWriter[ManyInst409.O170.type] = ConfigWriter.derived[ManyInst409.O170.type]
  implicit val iWrO171: ConfigWriter[ManyInst409.O171.type] = ConfigWriter.derived[ManyInst409.O171.type]
  implicit val iWrO172: ConfigWriter[ManyInst409.O172.type] = ConfigWriter.derived[ManyInst409.O172.type]
  implicit val iWrO173: ConfigWriter[ManyInst409.O173.type] = ConfigWriter.derived[ManyInst409.O173.type]
  implicit val iWrO174: ConfigWriter[ManyInst409.O174.type] = ConfigWriter.derived[ManyInst409.O174.type]
  implicit val iWrO175: ConfigWriter[ManyInst409.O175.type] = ConfigWriter.derived[ManyInst409.O175.type]
  implicit val iWrO176: ConfigWriter[ManyInst409.O176.type] = ConfigWriter.derived[ManyInst409.O176.type]
  implicit val iWrO177: ConfigWriter[ManyInst409.O177.type] = ConfigWriter.derived[ManyInst409.O177.type]
  implicit val iWrO178: ConfigWriter[ManyInst409.O178.type] = ConfigWriter.derived[ManyInst409.O178.type]
  implicit val iWrO179: ConfigWriter[ManyInst409.O179.type] = ConfigWriter.derived[ManyInst409.O179.type]
  implicit val iWrO180: ConfigWriter[ManyInst409.O180.type] = ConfigWriter.derived[ManyInst409.O180.type]
  implicit val iWrO181: ConfigWriter[ManyInst409.O181.type] = ConfigWriter.derived[ManyInst409.O181.type]
  implicit val iWrO182: ConfigWriter[ManyInst409.O182.type] = ConfigWriter.derived[ManyInst409.O182.type]
  implicit val iWrO183: ConfigWriter[ManyInst409.O183.type] = ConfigWriter.derived[ManyInst409.O183.type]
  implicit val iWrO184: ConfigWriter[ManyInst409.O184.type] = ConfigWriter.derived[ManyInst409.O184.type]
  implicit val iWrO185: ConfigWriter[ManyInst409.O185.type] = ConfigWriter.derived[ManyInst409.O185.type]
  implicit val iWrO186: ConfigWriter[ManyInst409.O186.type] = ConfigWriter.derived[ManyInst409.O186.type]
  implicit val iWrO187: ConfigWriter[ManyInst409.O187.type] = ConfigWriter.derived[ManyInst409.O187.type]
  implicit val iWrO188: ConfigWriter[ManyInst409.O188.type] = ConfigWriter.derived[ManyInst409.O188.type]
  implicit val iWrO189: ConfigWriter[ManyInst409.O189.type] = ConfigWriter.derived[ManyInst409.O189.type]
  implicit val iWrO190: ConfigWriter[ManyInst409.O190.type] = ConfigWriter.derived[ManyInst409.O190.type]
  implicit val iWrO191: ConfigWriter[ManyInst409.O191.type] = ConfigWriter.derived[ManyInst409.O191.type]
  implicit val iWrO192: ConfigWriter[ManyInst409.O192.type] = ConfigWriter.derived[ManyInst409.O192.type]
  implicit val iWrO193: ConfigWriter[ManyInst409.O193.type] = ConfigWriter.derived[ManyInst409.O193.type]
  implicit val iWrO194: ConfigWriter[ManyInst409.O194.type] = ConfigWriter.derived[ManyInst409.O194.type]
  implicit val iWrO195: ConfigWriter[ManyInst409.O195.type] = ConfigWriter.derived[ManyInst409.O195.type]
  implicit val iWrO196: ConfigWriter[ManyInst409.O196.type] = ConfigWriter.derived[ManyInst409.O196.type]
  implicit val iWrO197: ConfigWriter[ManyInst409.O197.type] = ConfigWriter.derived[ManyInst409.O197.type]
  implicit val iWrO198: ConfigWriter[ManyInst409.O198.type] = ConfigWriter.derived[ManyInst409.O198.type]
  implicit val iWrO199: ConfigWriter[ManyInst409.O199.type] = ConfigWriter.derived[ManyInst409.O199.type]
  implicit val iWrO200: ConfigWriter[ManyInst409.O200.type] = ConfigWriter.derived[ManyInst409.O200.type]
  implicit val iWrO201: ConfigWriter[ManyInst409.O201.type] = ConfigWriter.derived[ManyInst409.O201.type]
  implicit val iWrO202: ConfigWriter[ManyInst409.O202.type] = ConfigWriter.derived[ManyInst409.O202.type]
  implicit val iWrO203: ConfigWriter[ManyInst409.O203.type] = ConfigWriter.derived[ManyInst409.O203.type]
  implicit val iWrO204: ConfigWriter[ManyInst409.O204.type] = ConfigWriter.derived[ManyInst409.O204.type]
  implicit val iWrO205: ConfigWriter[ManyInst409.O205.type] = ConfigWriter.derived[ManyInst409.O205.type]
  implicit val iWrO206: ConfigWriter[ManyInst409.O206.type] = ConfigWriter.derived[ManyInst409.O206.type]
  implicit val iWrO207: ConfigWriter[ManyInst409.O207.type] = ConfigWriter.derived[ManyInst409.O207.type]
  implicit val iWrO208: ConfigWriter[ManyInst409.O208.type] = ConfigWriter.derived[ManyInst409.O208.type]
  implicit val iWrO209: ConfigWriter[ManyInst409.O209.type] = ConfigWriter.derived[ManyInst409.O209.type]
  implicit val iWrO210: ConfigWriter[ManyInst409.O210.type] = ConfigWriter.derived[ManyInst409.O210.type]
  implicit val iWrO211: ConfigWriter[ManyInst409.O211.type] = ConfigWriter.derived[ManyInst409.O211.type]
  implicit val iWrO212: ConfigWriter[ManyInst409.O212.type] = ConfigWriter.derived[ManyInst409.O212.type]
  implicit val iWrO213: ConfigWriter[ManyInst409.O213.type] = ConfigWriter.derived[ManyInst409.O213.type]
  implicit val iWrO214: ConfigWriter[ManyInst409.O214.type] = ConfigWriter.derived[ManyInst409.O214.type]
  implicit val iWrO215: ConfigWriter[ManyInst409.O215.type] = ConfigWriter.derived[ManyInst409.O215.type]
  implicit val iWrO216: ConfigWriter[ManyInst409.O216.type] = ConfigWriter.derived[ManyInst409.O216.type]
  implicit val iWrO217: ConfigWriter[ManyInst409.O217.type] = ConfigWriter.derived[ManyInst409.O217.type]
  implicit val iWrO218: ConfigWriter[ManyInst409.O218.type] = ConfigWriter.derived[ManyInst409.O218.type]
  implicit val iWrO219: ConfigWriter[ManyInst409.O219.type] = ConfigWriter.derived[ManyInst409.O219.type]
  implicit val iWrO220: ConfigWriter[ManyInst409.O220.type] = ConfigWriter.derived[ManyInst409.O220.type]
  implicit val iWrO221: ConfigWriter[ManyInst409.O221.type] = ConfigWriter.derived[ManyInst409.O221.type]
  implicit val iWrO222: ConfigWriter[ManyInst409.O222.type] = ConfigWriter.derived[ManyInst409.O222.type]
  implicit val iWrO223: ConfigWriter[ManyInst409.O223.type] = ConfigWriter.derived[ManyInst409.O223.type]
  implicit val iWrO224: ConfigWriter[ManyInst409.O224.type] = ConfigWriter.derived[ManyInst409.O224.type]
  implicit val iWrO225: ConfigWriter[ManyInst409.O225.type] = ConfigWriter.derived[ManyInst409.O225.type]
  implicit val iWrO226: ConfigWriter[ManyInst409.O226.type] = ConfigWriter.derived[ManyInst409.O226.type]
  implicit val iWrO227: ConfigWriter[ManyInst409.O227.type] = ConfigWriter.derived[ManyInst409.O227.type]
  implicit val iWrO228: ConfigWriter[ManyInst409.O228.type] = ConfigWriter.derived[ManyInst409.O228.type]
  implicit val iWrO229: ConfigWriter[ManyInst409.O229.type] = ConfigWriter.derived[ManyInst409.O229.type]
  implicit val iWrO230: ConfigWriter[ManyInst409.O230.type] = ConfigWriter.derived[ManyInst409.O230.type]
  implicit val iWrO231: ConfigWriter[ManyInst409.O231.type] = ConfigWriter.derived[ManyInst409.O231.type]
  implicit val iWrO232: ConfigWriter[ManyInst409.O232.type] = ConfigWriter.derived[ManyInst409.O232.type]
  implicit val iWrO233: ConfigWriter[ManyInst409.O233.type] = ConfigWriter.derived[ManyInst409.O233.type]
  implicit val iWrO234: ConfigWriter[ManyInst409.O234.type] = ConfigWriter.derived[ManyInst409.O234.type]
  implicit val iWrO235: ConfigWriter[ManyInst409.O235.type] = ConfigWriter.derived[ManyInst409.O235.type]
  implicit val iWrO236: ConfigWriter[ManyInst409.O236.type] = ConfigWriter.derived[ManyInst409.O236.type]
  implicit val iWrO237: ConfigWriter[ManyInst409.O237.type] = ConfigWriter.derived[ManyInst409.O237.type]
  implicit val iWrO238: ConfigWriter[ManyInst409.O238.type] = ConfigWriter.derived[ManyInst409.O238.type]
  implicit val iWrO239: ConfigWriter[ManyInst409.O239.type] = ConfigWriter.derived[ManyInst409.O239.type]
  implicit val iWrO240: ConfigWriter[ManyInst409.O240.type] = ConfigWriter.derived[ManyInst409.O240.type]
  implicit val iWrO241: ConfigWriter[ManyInst409.O241.type] = ConfigWriter.derived[ManyInst409.O241.type]
  implicit val iWrO242: ConfigWriter[ManyInst409.O242.type] = ConfigWriter.derived[ManyInst409.O242.type]
  implicit val iWrO243: ConfigWriter[ManyInst409.O243.type] = ConfigWriter.derived[ManyInst409.O243.type]
  implicit val iWrO244: ConfigWriter[ManyInst409.O244.type] = ConfigWriter.derived[ManyInst409.O244.type]
  implicit val iWrO245: ConfigWriter[ManyInst409.O245.type] = ConfigWriter.derived[ManyInst409.O245.type]
  implicit val iWrO246: ConfigWriter[ManyInst409.O246.type] = ConfigWriter.derived[ManyInst409.O246.type]
  implicit val iWrO247: ConfigWriter[ManyInst409.O247.type] = ConfigWriter.derived[ManyInst409.O247.type]
  implicit val iWrO248: ConfigWriter[ManyInst409.O248.type] = ConfigWriter.derived[ManyInst409.O248.type]
  implicit val iWrO249: ConfigWriter[ManyInst409.O249.type] = ConfigWriter.derived[ManyInst409.O249.type]
  implicit val iWrO250: ConfigWriter[ManyInst409.O250.type] = ConfigWriter.derived[ManyInst409.O250.type]
  implicit val iWrO251: ConfigWriter[ManyInst409.O251.type] = ConfigWriter.derived[ManyInst409.O251.type]
  implicit val iWrO252: ConfigWriter[ManyInst409.O252.type] = ConfigWriter.derived[ManyInst409.O252.type]
  implicit val iWrO253: ConfigWriter[ManyInst409.O253.type] = ConfigWriter.derived[ManyInst409.O253.type]
  implicit val iWrO254: ConfigWriter[ManyInst409.O254.type] = ConfigWriter.derived[ManyInst409.O254.type]
  implicit val iWrO255: ConfigWriter[ManyInst409.O255.type] = ConfigWriter.derived[ManyInst409.O255.type]
  implicit val iWrO256: ConfigWriter[ManyInst409.O256.type] = ConfigWriter.derived[ManyInst409.O256.type]
  implicit val iWrO257: ConfigWriter[ManyInst409.O257.type] = ConfigWriter.derived[ManyInst409.O257.type]
  implicit val iWrO258: ConfigWriter[ManyInst409.O258.type] = ConfigWriter.derived[ManyInst409.O258.type]
  implicit val iWrO259: ConfigWriter[ManyInst409.O259.type] = ConfigWriter.derived[ManyInst409.O259.type]
  implicit val iRdK1: ConfigReader[ManyInst409.K1] = ConfigReader.derived[ManyInst409.K1]
  implicit val iRdO1: ConfigReader[ManyInst409.O1.type] = ConfigReader.derived[ManyInst409.O1.type]
  implicit val iRdO2: ConfigReader[ManyInst409.O2.type] = ConfigReader.derived[ManyInst409.O2.type]
  implicit val iRdO3: ConfigReader[ManyInst409.O3.type] = ConfigReader.derived[ManyInst409.O3.type]
  implicit val iRdO4: ConfigReader[ManyInst409.O4.type] = ConfigReader.derived[ManyInst409.O4.type]
  implicit val iRdO5: ConfigReader[ManyInst409.O5.type] = ConfigReader.derived[ManyInst409.O5.type]
  implicit val iRdO6: ConfigReader[ManyInst409.O6.type] = ConfigReader.derived[ManyInst409.O6.type]
  implicit val iRdO7: ConfigReader[ManyInst409.O7.type] = ConfigReader.derived[ManyInst409.O7.type]
  implicit val iRdO8: ConfigReader[ManyInst409.O8.type] = ConfigReader.derived[ManyInst409.O8.type]
  implicit val iRdO9: ConfigReader[ManyInst409.O9.type] = ConfigReader.derived[ManyInst409.O9.type]
  implicit val iRdO10: ConfigReader[ManyInst409.O10.type] = ConfigReader.derived[ManyInst409.O10.type]
  implicit val iRdO11: ConfigReader[ManyInst409.O11.type] = ConfigReader.derived[ManyInst409.O11.type]
  implicit val iRdO12: ConfigReader[ManyInst409.O12.type] = ConfigReader.derived[ManyInst409.O12.type]
  implicit val iRdO13: ConfigReader[ManyInst409.O13.type] = ConfigReader.derived[ManyInst409.O13.type]
  implicit val iRdO14: ConfigReader[ManyInst409.O14.type] = ConfigReader.derived[ManyInst409.O14.type]
  implicit val iRdO15: ConfigReader[ManyInst409.O15.type] = ConfigReader.derived[ManyInst409.O15.type]
  implicit val iRdO16: ConfigReader[ManyInst409.O16.type] = ConfigReader.derived[ManyInst409.O16.type]
  implicit val iRdO17: ConfigReader[ManyInst409.O17.type] = ConfigReader.derived[ManyInst409.O17.type]
  implicit val iRdO18: ConfigReader[ManyInst409.O18.type] = ConfigReader.derived[ManyInst409.O18.type]
  implicit val iRdO19: ConfigReader[ManyInst409.O19.type] = ConfigReader.derived[ManyInst409.O19.type]
  implicit val iRdO20: ConfigReader[ManyInst409.O20.type] = ConfigReader.derived[ManyInst409.O20.type]
  implicit val iRdO21: ConfigReader[ManyInst409.O21.type] = ConfigReader.derived[ManyInst409.O21.type]
  implicit val iRdO22: ConfigReader[ManyInst409.O22.type] = ConfigReader.derived[ManyInst409.O22.type]
  implicit val iRdO23: ConfigReader[ManyInst409.O23.type] = ConfigReader.derived[ManyInst409.O23.type]
  implicit val iRdO24: ConfigReader[ManyInst409.O24.type] = ConfigReader.derived[ManyInst409.O24.type]
  implicit val iRdO25: ConfigReader[ManyInst409.O25.type] = ConfigReader.derived[ManyInst409.O25.type]
  implicit val iRdO26: ConfigReader[ManyInst409.O26.type] = ConfigReader.derived[ManyInst409.O26.type]
  implicit val iRdO27: ConfigReader[ManyInst409.O27.type] = ConfigReader.derived[ManyInst409.O27.type]
  implicit val iRdO28: ConfigReader[ManyInst409.O28.type] = ConfigReader.derived[ManyInst409.O28.type]
  implicit val iRdO29: ConfigReader[ManyInst409.O29.type] = ConfigReader.derived[ManyInst409.O29.type]
  implicit val iRdO30: ConfigReader[ManyInst409.O30.type] = ConfigReader.derived[ManyInst409.O30.type]
  implicit val iRdO31: ConfigReader[ManyInst409.O31.type] = ConfigReader.derived[ManyInst409.O31.type]
  implicit val iRdO32: ConfigReader[ManyInst409.O32.type] = ConfigReader.derived[ManyInst409.O32.type]
  implicit val iRdO33: ConfigReader[ManyInst409.O33.type] = ConfigReader.derived[ManyInst409.O33.type]
  implicit val iRdO34: ConfigReader[ManyInst409.O34.type] = ConfigReader.derived[ManyInst409.O34.type]
  implicit val iRdO35: ConfigReader[ManyInst409.O35.type] = ConfigReader.derived[ManyInst409.O35.type]
  implicit val iRdO36: ConfigReader[ManyInst409.O36.type] = ConfigReader.derived[ManyInst409.O36.type]
  implicit val iRdO37: ConfigReader[ManyInst409.O37.type] = ConfigReader.derived[ManyInst409.O37.type]
  implicit val iRdO38: ConfigReader[ManyInst409.O38.type] = ConfigReader.derived[ManyInst409.O38.type]
  implicit val iRdO39: ConfigReader[ManyInst409.O39.type] = ConfigReader.derived[ManyInst409.O39.type]
  implicit val iRdO40: ConfigReader[ManyInst409.O40.type] = ConfigReader.derived[ManyInst409.O40.type]
  implicit val iRdO41: ConfigReader[ManyInst409.O41.type] = ConfigReader.derived[ManyInst409.O41.type]
  implicit val iRdO42: ConfigReader[ManyInst409.O42.type] = ConfigReader.derived[ManyInst409.O42.type]
  implicit val iRdO43: ConfigReader[ManyInst409.O43.type] = ConfigReader.derived[ManyInst409.O43.type]
  implicit val iRdO44: ConfigReader[ManyInst409.O44.type] = ConfigReader.derived[ManyInst409.O44.type]
  implicit val iRdO45: ConfigReader[ManyInst409.O45.type] = ConfigReader.derived[ManyInst409.O45.type]
  implicit val iRdO46: ConfigReader[ManyInst409.O46.type] = ConfigReader.derived[ManyInst409.O46.type]
  implicit val iRdO47: ConfigReader[ManyInst409.O47.type] = ConfigReader.derived[ManyInst409.O47.type]
  implicit val iRdO48: ConfigReader[ManyInst409.O48.type] = ConfigReader.derived[ManyInst409.O48.type]
  implicit val iRdO49: ConfigReader[ManyInst409.O49.type] = ConfigReader.derived[ManyInst409.O49.type]
  implicit val iRdO50: ConfigReader[ManyInst409.O50.type] = ConfigReader.derived[ManyInst409.O50.type]
  implicit val iRdO51: ConfigReader[ManyInst409.O51.type] = ConfigReader.derived[ManyInst409.O51.type]
  implicit val iRdO52: ConfigReader[ManyInst409.O52.type] = ConfigReader.derived[ManyInst409.O52.type]
  implicit val iRdO53: ConfigReader[ManyInst409.O53.type] = ConfigReader.derived[ManyInst409.O53.type]
  implicit val iRdO54: ConfigReader[ManyInst409.O54.type] = ConfigReader.derived[ManyInst409.O54.type]
  implicit val iRdO55: ConfigReader[ManyInst409.O55.type] = ConfigReader.derived[ManyInst409.O55.type]
  implicit val iRdO56: ConfigReader[ManyInst409.O56.type] = ConfigReader.derived[ManyInst409.O56.type]
  implicit val iRdO57: ConfigReader[ManyInst409.O57.type] = ConfigReader.derived[ManyInst409.O57.type]
  implicit val iRdO58: ConfigReader[ManyInst409.O58.type] = ConfigReader.derived[ManyInst409.O58.type]
  implicit val iRdO59: ConfigReader[ManyInst409.O59.type] = ConfigReader.derived[ManyInst409.O59.type]
  implicit val iRdO60: ConfigReader[ManyInst409.O60.type] = ConfigReader.derived[ManyInst409.O60.type]
  implicit val iRdO61: ConfigReader[ManyInst409.O61.type] = ConfigReader.derived[ManyInst409.O61.type]
  implicit val iRdO62: ConfigReader[ManyInst409.O62.type] = ConfigReader.derived[ManyInst409.O62.type]
  implicit val iRdO63: ConfigReader[ManyInst409.O63.type] = ConfigReader.derived[ManyInst409.O63.type]
  implicit val iRdO64: ConfigReader[ManyInst409.O64.type] = ConfigReader.derived[ManyInst409.O64.type]
  implicit val iRdO65: ConfigReader[ManyInst409.O65.type] = ConfigReader.derived[ManyInst409.O65.type]
  implicit val iRdO66: ConfigReader[ManyInst409.O66.type] = ConfigReader.derived[ManyInst409.O66.type]
  implicit val iRdO67: ConfigReader[ManyInst409.O67.type] = ConfigReader.derived[ManyInst409.O67.type]
  implicit val iRdO68: ConfigReader[ManyInst409.O68.type] = ConfigReader.derived[ManyInst409.O68.type]
  implicit val iRdO69: ConfigReader[ManyInst409.O69.type] = ConfigReader.derived[ManyInst409.O69.type]
  implicit val iRdO70: ConfigReader[ManyInst409.O70.type] = ConfigReader.derived[ManyInst409.O70.type]
  implicit val iRdO71: ConfigReader[ManyInst409.O71.type] = ConfigReader.derived[ManyInst409.O71.type]
  implicit val iRdO72: ConfigReader[ManyInst409.O72.type] = ConfigReader.derived[ManyInst409.O72.type]
  implicit val iRdO73: ConfigReader[ManyInst409.O73.type] = ConfigReader.derived[ManyInst409.O73.type]
  implicit val iRdO74: ConfigReader[ManyInst409.O74.type] = ConfigReader.derived[ManyInst409.O74.type]
  implicit val iRdO75: ConfigReader[ManyInst409.O75.type] = ConfigReader.derived[ManyInst409.O75.type]
  implicit val iRdO76: ConfigReader[ManyInst409.O76.type] = ConfigReader.derived[ManyInst409.O76.type]
  implicit val iRdO77: ConfigReader[ManyInst409.O77.type] = ConfigReader.derived[ManyInst409.O77.type]
  implicit val iRdO78: ConfigReader[ManyInst409.O78.type] = ConfigReader.derived[ManyInst409.O78.type]
  implicit val iRdO79: ConfigReader[ManyInst409.O79.type] = ConfigReader.derived[ManyInst409.O79.type]
  implicit val iRdO80: ConfigReader[ManyInst409.O80.type] = ConfigReader.derived[ManyInst409.O80.type]
  implicit val iRdO81: ConfigReader[ManyInst409.O81.type] = ConfigReader.derived[ManyInst409.O81.type]
  implicit val iRdO82: ConfigReader[ManyInst409.O82.type] = ConfigReader.derived[ManyInst409.O82.type]
  implicit val iRdO83: ConfigReader[ManyInst409.O83.type] = ConfigReader.derived[ManyInst409.O83.type]
  implicit val iRdO84: ConfigReader[ManyInst409.O84.type] = ConfigReader.derived[ManyInst409.O84.type]
  implicit val iRdO85: ConfigReader[ManyInst409.O85.type] = ConfigReader.derived[ManyInst409.O85.type]
  implicit val iRdO86: ConfigReader[ManyInst409.O86.type] = ConfigReader.derived[ManyInst409.O86.type]
  implicit val iRdO87: ConfigReader[ManyInst409.O87.type] = ConfigReader.derived[ManyInst409.O87.type]
  implicit val iRdO88: ConfigReader[ManyInst409.O88.type] = ConfigReader.derived[ManyInst409.O88.type]
  implicit val iRdO89: ConfigReader[ManyInst409.O89.type] = ConfigReader.derived[ManyInst409.O89.type]
  implicit val iRdO90: ConfigReader[ManyInst409.O90.type] = ConfigReader.derived[ManyInst409.O90.type]
  implicit val iRdO91: ConfigReader[ManyInst409.O91.type] = ConfigReader.derived[ManyInst409.O91.type]
  implicit val iRdO92: ConfigReader[ManyInst409.O92.type] = ConfigReader.derived[ManyInst409.O92.type]
  implicit val iRdO93: ConfigReader[ManyInst409.O93.type] = ConfigReader.derived[ManyInst409.O93.type]
  implicit val iRdO94: ConfigReader[ManyInst409.O94.type] = ConfigReader.derived[ManyInst409.O94.type]
  implicit val iRdO95: ConfigReader[ManyInst409.O95.type] = ConfigReader.derived[ManyInst409.O95.type]
  implicit val iRdO96: ConfigReader[ManyInst409.O96.type] = ConfigReader.derived[ManyInst409.O96.type]
  implicit val iRdO97: ConfigReader[ManyInst409.O97.type] = ConfigReader.derived[ManyInst409.O97.type]
  implicit val iRdO98: ConfigReader[ManyInst409.O98.type] = ConfigReader.derived[ManyInst409.O98.type]
  implicit val iRdO99: ConfigReader[ManyInst409.O99.type] = ConfigReader.derived[ManyInst409.O99.type]
  implicit val iRdO100: ConfigReader[ManyInst409.O100.type] = ConfigReader.derived[ManyInst409.O100.type]
  implicit val iRdO101: ConfigReader[ManyInst409.O101.type] = ConfigReader.derived[ManyInst409.O101.type]
  implicit val iRdO102: ConfigReader[ManyInst409.O102.type] = ConfigReader.derived[ManyInst409.O102.type]
  implicit val iRdO103: ConfigReader[ManyInst409.O103.type] = ConfigReader.derived[ManyInst409.O103.type]
  implicit val iRdO104: ConfigReader[ManyInst409.O104.type] = ConfigReader.derived[ManyInst409.O104.type]
  implicit val iRdO105: ConfigReader[ManyInst409.O105.type] = ConfigReader.derived[ManyInst409.O105.type]
  implicit val iRdO106: ConfigReader[ManyInst409.O106.type] = ConfigReader.derived[ManyInst409.O106.type]
  implicit val iRdO107: ConfigReader[ManyInst409.O107.type] = ConfigReader.derived[ManyInst409.O107.type]
  implicit val iRdO108: ConfigReader[ManyInst409.O108.type] = ConfigReader.derived[ManyInst409.O108.type]
  implicit val iRdO109: ConfigReader[ManyInst409.O109.type] = ConfigReader.derived[ManyInst409.O109.type]
  implicit val iRdO110: ConfigReader[ManyInst409.O110.type] = ConfigReader.derived[ManyInst409.O110.type]
  implicit val iRdO111: ConfigReader[ManyInst409.O111.type] = ConfigReader.derived[ManyInst409.O111.type]
  implicit val iRdO112: ConfigReader[ManyInst409.O112.type] = ConfigReader.derived[ManyInst409.O112.type]
  implicit val iRdO113: ConfigReader[ManyInst409.O113.type] = ConfigReader.derived[ManyInst409.O113.type]
  implicit val iRdO114: ConfigReader[ManyInst409.O114.type] = ConfigReader.derived[ManyInst409.O114.type]
  implicit val iRdO115: ConfigReader[ManyInst409.O115.type] = ConfigReader.derived[ManyInst409.O115.type]
  implicit val iRdO116: ConfigReader[ManyInst409.O116.type] = ConfigReader.derived[ManyInst409.O116.type]
  implicit val iRdO117: ConfigReader[ManyInst409.O117.type] = ConfigReader.derived[ManyInst409.O117.type]
  implicit val iRdO118: ConfigReader[ManyInst409.O118.type] = ConfigReader.derived[ManyInst409.O118.type]
  implicit val iRdO119: ConfigReader[ManyInst409.O119.type] = ConfigReader.derived[ManyInst409.O119.type]
  implicit val iRdO120: ConfigReader[ManyInst409.O120.type] = ConfigReader.derived[ManyInst409.O120.type]
  implicit val iRdO121: ConfigReader[ManyInst409.O121.type] = ConfigReader.derived[ManyInst409.O121.type]
  implicit val iRdO122: ConfigReader[ManyInst409.O122.type] = ConfigReader.derived[ManyInst409.O122.type]
  implicit val iRdO123: ConfigReader[ManyInst409.O123.type] = ConfigReader.derived[ManyInst409.O123.type]
  implicit val iRdO124: ConfigReader[ManyInst409.O124.type] = ConfigReader.derived[ManyInst409.O124.type]
  implicit val iRdO125: ConfigReader[ManyInst409.O125.type] = ConfigReader.derived[ManyInst409.O125.type]
  implicit val iRdO126: ConfigReader[ManyInst409.O126.type] = ConfigReader.derived[ManyInst409.O126.type]
  implicit val iRdO127: ConfigReader[ManyInst409.O127.type] = ConfigReader.derived[ManyInst409.O127.type]
  implicit val iRdO128: ConfigReader[ManyInst409.O128.type] = ConfigReader.derived[ManyInst409.O128.type]
  implicit val iRdO129: ConfigReader[ManyInst409.O129.type] = ConfigReader.derived[ManyInst409.O129.type]
  implicit val iRdO130: ConfigReader[ManyInst409.O130.type] = ConfigReader.derived[ManyInst409.O130.type]
  implicit val iRdO131: ConfigReader[ManyInst409.O131.type] = ConfigReader.derived[ManyInst409.O131.type]
  implicit val iRdO132: ConfigReader[ManyInst409.O132.type] = ConfigReader.derived[ManyInst409.O132.type]
  implicit val iRdO133: ConfigReader[ManyInst409.O133.type] = ConfigReader.derived[ManyInst409.O133.type]
  implicit val iRdO134: ConfigReader[ManyInst409.O134.type] = ConfigReader.derived[ManyInst409.O134.type]
  implicit val iRdO135: ConfigReader[ManyInst409.O135.type] = ConfigReader.derived[ManyInst409.O135.type]
  implicit val iRdO136: ConfigReader[ManyInst409.O136.type] = ConfigReader.derived[ManyInst409.O136.type]
  implicit val iRdO137: ConfigReader[ManyInst409.O137.type] = ConfigReader.derived[ManyInst409.O137.type]
  implicit val iRdO138: ConfigReader[ManyInst409.O138.type] = ConfigReader.derived[ManyInst409.O138.type]
  implicit val iRdO139: ConfigReader[ManyInst409.O139.type] = ConfigReader.derived[ManyInst409.O139.type]
  implicit val iRdO140: ConfigReader[ManyInst409.O140.type] = ConfigReader.derived[ManyInst409.O140.type]
  implicit val iRdO141: ConfigReader[ManyInst409.O141.type] = ConfigReader.derived[ManyInst409.O141.type]
  implicit val iRdO142: ConfigReader[ManyInst409.O142.type] = ConfigReader.derived[ManyInst409.O142.type]
  implicit val iRdO143: ConfigReader[ManyInst409.O143.type] = ConfigReader.derived[ManyInst409.O143.type]
  implicit val iRdO144: ConfigReader[ManyInst409.O144.type] = ConfigReader.derived[ManyInst409.O144.type]
  implicit val iRdO145: ConfigReader[ManyInst409.O145.type] = ConfigReader.derived[ManyInst409.O145.type]
  implicit val iRdO146: ConfigReader[ManyInst409.O146.type] = ConfigReader.derived[ManyInst409.O146.type]
  implicit val iRdO147: ConfigReader[ManyInst409.O147.type] = ConfigReader.derived[ManyInst409.O147.type]
  implicit val iRdO148: ConfigReader[ManyInst409.O148.type] = ConfigReader.derived[ManyInst409.O148.type]
  implicit val iRdO149: ConfigReader[ManyInst409.O149.type] = ConfigReader.derived[ManyInst409.O149.type]
  implicit val iRdO150: ConfigReader[ManyInst409.O150.type] = ConfigReader.derived[ManyInst409.O150.type]
  implicit val iRdO151: ConfigReader[ManyInst409.O151.type] = ConfigReader.derived[ManyInst409.O151.type]
  implicit val iRdO152: ConfigReader[ManyInst409.O152.type] = ConfigReader.derived[ManyInst409.O152.type]
  implicit val iRdO153: ConfigReader[ManyInst409.O153.type] = ConfigReader.derived[ManyInst409.O153.type]
  implicit val iRdO154: ConfigReader[ManyInst409.O154.type] = ConfigReader.derived[ManyInst409.O154.type]
  implicit val iRdO155: ConfigReader[ManyInst409.O155.type] = ConfigReader.derived[ManyInst409.O155.type]
  implicit val iRdO156: ConfigReader[ManyInst409.O156.type] = ConfigReader.derived[ManyInst409.O156.type]
  implicit val iRdO157: ConfigReader[ManyInst409.O157.type] = ConfigReader.derived[ManyInst409.O157.type]
  implicit val iRdO158: ConfigReader[ManyInst409.O158.type] = ConfigReader.derived[ManyInst409.O158.type]
  implicit val iRdO159: ConfigReader[ManyInst409.O159.type] = ConfigReader.derived[ManyInst409.O159.type]
  implicit val iRdO160: ConfigReader[ManyInst409.O160.type] = ConfigReader.derived[ManyInst409.O160.type]
  implicit val iRdO161: ConfigReader[ManyInst409.O161.type] = ConfigReader.derived[ManyInst409.O161.type]
  implicit val iRdO162: ConfigReader[ManyInst409.O162.type] = ConfigReader.derived[ManyInst409.O162.type]
  implicit val iRdO163: ConfigReader[ManyInst409.O163.type] = ConfigReader.derived[ManyInst409.O163.type]
  implicit val iRdO164: ConfigReader[ManyInst409.O164.type] = ConfigReader.derived[ManyInst409.O164.type]
  implicit val iRdO165: ConfigReader[ManyInst409.O165.type] = ConfigReader.derived[ManyInst409.O165.type]
  implicit val iRdO166: ConfigReader[ManyInst409.O166.type] = ConfigReader.derived[ManyInst409.O166.type]
  implicit val iRdO167: ConfigReader[ManyInst409.O167.type] = ConfigReader.derived[ManyInst409.O167.type]
  implicit val iRdO168: ConfigReader[ManyInst409.O168.type] = ConfigReader.derived[ManyInst409.O168.type]
  implicit val iRdO169: ConfigReader[ManyInst409.O169.type] = ConfigReader.derived[ManyInst409.O169.type]
  implicit val iRdO170: ConfigReader[ManyInst409.O170.type] = ConfigReader.derived[ManyInst409.O170.type]
  implicit val iRdO171: ConfigReader[ManyInst409.O171.type] = ConfigReader.derived[ManyInst409.O171.type]
  implicit val iRdO172: ConfigReader[ManyInst409.O172.type] = ConfigReader.derived[ManyInst409.O172.type]
  implicit val iRdO173: ConfigReader[ManyInst409.O173.type] = ConfigReader.derived[ManyInst409.O173.type]
  implicit val iRdO174: ConfigReader[ManyInst409.O174.type] = ConfigReader.derived[ManyInst409.O174.type]
  implicit val iRdO175: ConfigReader[ManyInst409.O175.type] = ConfigReader.derived[ManyInst409.O175.type]
  implicit val iRdO176: ConfigReader[ManyInst409.O176.type] = ConfigReader.derived[ManyInst409.O176.type]
  implicit val iRdO177: ConfigReader[ManyInst409.O177.type] = ConfigReader.derived[ManyInst409.O177.type]
  implicit val iRdO178: ConfigReader[ManyInst409.O178.type] = ConfigReader.derived[ManyInst409.O178.type]
  implicit val iRdO179: ConfigReader[ManyInst409.O179.type] = ConfigReader.derived[ManyInst409.O179.type]
  implicit val iRdO180: ConfigReader[ManyInst409.O180.type] = ConfigReader.derived[ManyInst409.O180.type]
  implicit val iRdO181: ConfigReader[ManyInst409.O181.type] = ConfigReader.derived[ManyInst409.O181.type]
  implicit val iRdO182: ConfigReader[ManyInst409.O182.type] = ConfigReader.derived[ManyInst409.O182.type]
  implicit val iRdO183: ConfigReader[ManyInst409.O183.type] = ConfigReader.derived[ManyInst409.O183.type]
  implicit val iRdO184: ConfigReader[ManyInst409.O184.type] = ConfigReader.derived[ManyInst409.O184.type]
  implicit val iRdO185: ConfigReader[ManyInst409.O185.type] = ConfigReader.derived[ManyInst409.O185.type]
  implicit val iRdO186: ConfigReader[ManyInst409.O186.type] = ConfigReader.derived[ManyInst409.O186.type]
  implicit val iRdO187: ConfigReader[ManyInst409.O187.type] = ConfigReader.derived[ManyInst409.O187.type]
  implicit val iRdO188: ConfigReader[ManyInst409.O188.type] = ConfigReader.derived[ManyInst409.O188.type]
  implicit val iRdO189: ConfigReader[ManyInst409.O189.type] = ConfigReader.derived[ManyInst409.O189.type]
  implicit val iRdO190: ConfigReader[ManyInst409.O190.type] = ConfigReader.derived[ManyInst409.O190.type]
  implicit val iRdO191: ConfigReader[ManyInst409.O191.type] = ConfigReader.derived[ManyInst409.O191.type]
  implicit val iRdO192: ConfigReader[ManyInst409.O192.type] = ConfigReader.derived[ManyInst409.O192.type]
  implicit val iRdO193: ConfigReader[ManyInst409.O193.type] = ConfigReader.derived[ManyInst409.O193.type]
  implicit val iRdO194: ConfigReader[ManyInst409.O194.type] = ConfigReader.derived[ManyInst409.O194.type]
  implicit val iRdO195: ConfigReader[ManyInst409.O195.type] = ConfigReader.derived[ManyInst409.O195.type]
  implicit val iRdO196: ConfigReader[ManyInst409.O196.type] = ConfigReader.derived[ManyInst409.O196.type]
  implicit val iRdO197: ConfigReader[ManyInst409.O197.type] = ConfigReader.derived[ManyInst409.O197.type]
  implicit val iRdO198: ConfigReader[ManyInst409.O198.type] = ConfigReader.derived[ManyInst409.O198.type]
  implicit val iRdO199: ConfigReader[ManyInst409.O199.type] = ConfigReader.derived[ManyInst409.O199.type]
  implicit val iRdO200: ConfigReader[ManyInst409.O200.type] = ConfigReader.derived[ManyInst409.O200.type]
  implicit val iRdO201: ConfigReader[ManyInst409.O201.type] = ConfigReader.derived[ManyInst409.O201.type]
  implicit val iRdO202: ConfigReader[ManyInst409.O202.type] = ConfigReader.derived[ManyInst409.O202.type]
  implicit val iRdO203: ConfigReader[ManyInst409.O203.type] = ConfigReader.derived[ManyInst409.O203.type]
  implicit val iRdO204: ConfigReader[ManyInst409.O204.type] = ConfigReader.derived[ManyInst409.O204.type]
  implicit val iRdO205: ConfigReader[ManyInst409.O205.type] = ConfigReader.derived[ManyInst409.O205.type]
  implicit val iRdO206: ConfigReader[ManyInst409.O206.type] = ConfigReader.derived[ManyInst409.O206.type]
  implicit val iRdO207: ConfigReader[ManyInst409.O207.type] = ConfigReader.derived[ManyInst409.O207.type]
  implicit val iRdO208: ConfigReader[ManyInst409.O208.type] = ConfigReader.derived[ManyInst409.O208.type]
  implicit val iRdO209: ConfigReader[ManyInst409.O209.type] = ConfigReader.derived[ManyInst409.O209.type]
  implicit val iRdO210: ConfigReader[ManyInst409.O210.type] = ConfigReader.derived[ManyInst409.O210.type]
  implicit val iRdO211: ConfigReader[ManyInst409.O211.type] = ConfigReader.derived[ManyInst409.O211.type]
  implicit val iRdO212: ConfigReader[ManyInst409.O212.type] = ConfigReader.derived[ManyInst409.O212.type]
  implicit val iRdO213: ConfigReader[ManyInst409.O213.type] = ConfigReader.derived[ManyInst409.O213.type]
  implicit val iRdO214: ConfigReader[ManyInst409.O214.type] = ConfigReader.derived[ManyInst409.O214.type]
  implicit val iRdO215: ConfigReader[ManyInst409.O215.type] = ConfigReader.derived[ManyInst409.O215.type]
  implicit val iRdO216: ConfigReader[ManyInst409.O216.type] = ConfigReader.derived[ManyInst409.O216.type]
  implicit val iRdO217: ConfigReader[ManyInst409.O217.type] = ConfigReader.derived[ManyInst409.O217.type]
  implicit val iRdO218: ConfigReader[ManyInst409.O218.type] = ConfigReader.derived[ManyInst409.O218.type]
  implicit val iRdO219: ConfigReader[ManyInst409.O219.type] = ConfigReader.derived[ManyInst409.O219.type]
  implicit val iRdO220: ConfigReader[ManyInst409.O220.type] = ConfigReader.derived[ManyInst409.O220.type]
  implicit val iRdO221: ConfigReader[ManyInst409.O221.type] = ConfigReader.derived[ManyInst409.O221.type]
  implicit val iRdO222: ConfigReader[ManyInst409.O222.type] = ConfigReader.derived[ManyInst409.O222.type]
  implicit val iRdO223: ConfigReader[ManyInst409.O223.type] = ConfigReader.derived[ManyInst409.O223.type]
  implicit val iRdO224: ConfigReader[ManyInst409.O224.type] = ConfigReader.derived[ManyInst409.O224.type]
  implicit val iRdO225: ConfigReader[ManyInst409.O225.type] = ConfigReader.derived[ManyInst409.O225.type]
  implicit val iRdO226: ConfigReader[ManyInst409.O226.type] = ConfigReader.derived[ManyInst409.O226.type]
  implicit val iRdO227: ConfigReader[ManyInst409.O227.type] = ConfigReader.derived[ManyInst409.O227.type]
  implicit val iRdO228: ConfigReader[ManyInst409.O228.type] = ConfigReader.derived[ManyInst409.O228.type]
  implicit val iRdO229: ConfigReader[ManyInst409.O229.type] = ConfigReader.derived[ManyInst409.O229.type]
  implicit val iRdO230: ConfigReader[ManyInst409.O230.type] = ConfigReader.derived[ManyInst409.O230.type]
  implicit val iRdO231: ConfigReader[ManyInst409.O231.type] = ConfigReader.derived[ManyInst409.O231.type]
  implicit val iRdO232: ConfigReader[ManyInst409.O232.type] = ConfigReader.derived[ManyInst409.O232.type]
  implicit val iRdO233: ConfigReader[ManyInst409.O233.type] = ConfigReader.derived[ManyInst409.O233.type]
  implicit val iRdO234: ConfigReader[ManyInst409.O234.type] = ConfigReader.derived[ManyInst409.O234.type]
  implicit val iRdO235: ConfigReader[ManyInst409.O235.type] = ConfigReader.derived[ManyInst409.O235.type]
  implicit val iRdO236: ConfigReader[ManyInst409.O236.type] = ConfigReader.derived[ManyInst409.O236.type]
  implicit val iRdO237: ConfigReader[ManyInst409.O237.type] = ConfigReader.derived[ManyInst409.O237.type]
  implicit val iRdO238: ConfigReader[ManyInst409.O238.type] = ConfigReader.derived[ManyInst409.O238.type]
  implicit val iRdO239: ConfigReader[ManyInst409.O239.type] = ConfigReader.derived[ManyInst409.O239.type]
  implicit val iRdO240: ConfigReader[ManyInst409.O240.type] = ConfigReader.derived[ManyInst409.O240.type]
  implicit val iRdO241: ConfigReader[ManyInst409.O241.type] = ConfigReader.derived[ManyInst409.O241.type]
  implicit val iRdO242: ConfigReader[ManyInst409.O242.type] = ConfigReader.derived[ManyInst409.O242.type]
  implicit val iRdO243: ConfigReader[ManyInst409.O243.type] = ConfigReader.derived[ManyInst409.O243.type]
  implicit val iRdO244: ConfigReader[ManyInst409.O244.type] = ConfigReader.derived[ManyInst409.O244.type]
  implicit val iRdO245: ConfigReader[ManyInst409.O245.type] = ConfigReader.derived[ManyInst409.O245.type]
  implicit val iRdO246: ConfigReader[ManyInst409.O246.type] = ConfigReader.derived[ManyInst409.O246.type]
  implicit val iRdO247: ConfigReader[ManyInst409.O247.type] = ConfigReader.derived[ManyInst409.O247.type]
  implicit val iRdO248: ConfigReader[ManyInst409.O248.type] = ConfigReader.derived[ManyInst409.O248.type]
  implicit val iRdO249: ConfigReader[ManyInst409.O249.type] = ConfigReader.derived[ManyInst409.O249.type]
  implicit val iRdO250: ConfigReader[ManyInst409.O250.type] = ConfigReader.derived[ManyInst409.O250.type]
  implicit val iRdO251: ConfigReader[ManyInst409.O251.type] = ConfigReader.derived[ManyInst409.O251.type]
  implicit val iRdO252: ConfigReader[ManyInst409.O252.type] = ConfigReader.derived[ManyInst409.O252.type]
  implicit val iRdO253: ConfigReader[ManyInst409.O253.type] = ConfigReader.derived[ManyInst409.O253.type]
  implicit val iRdO254: ConfigReader[ManyInst409.O254.type] = ConfigReader.derived[ManyInst409.O254.type]
  implicit val iRdO255: ConfigReader[ManyInst409.O255.type] = ConfigReader.derived[ManyInst409.O255.type]
  implicit val iRdO256: ConfigReader[ManyInst409.O256.type] = ConfigReader.derived[ManyInst409.O256.type]
  implicit val iRdO257: ConfigReader[ManyInst409.O257.type] = ConfigReader.derived[ManyInst409.O257.type]
  implicit val iRdO258: ConfigReader[ManyInst409.O258.type] = ConfigReader.derived[ManyInst409.O258.type]
  implicit val iRdO259: ConfigReader[ManyInst409.O259.type] = ConfigReader.derived[ManyInst409.O259.type]
}
