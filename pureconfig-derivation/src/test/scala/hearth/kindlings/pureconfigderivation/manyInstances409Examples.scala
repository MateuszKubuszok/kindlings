package hearth.kindlings.pureconfigderivation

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
  implicit val iWrK1: KindlingsConfigWriter[ManyInst409.K1] = KindlingsConfigWriter.derived[ManyInst409.K1]
  implicit val iWrO1: KindlingsConfigWriter[ManyInst409.O1.type] = KindlingsConfigWriter.derived[ManyInst409.O1.type]
  implicit val iWrO2: KindlingsConfigWriter[ManyInst409.O2.type] = KindlingsConfigWriter.derived[ManyInst409.O2.type]
  implicit val iWrO3: KindlingsConfigWriter[ManyInst409.O3.type] = KindlingsConfigWriter.derived[ManyInst409.O3.type]
  implicit val iWrO4: KindlingsConfigWriter[ManyInst409.O4.type] = KindlingsConfigWriter.derived[ManyInst409.O4.type]
  implicit val iWrO5: KindlingsConfigWriter[ManyInst409.O5.type] = KindlingsConfigWriter.derived[ManyInst409.O5.type]
  implicit val iWrO6: KindlingsConfigWriter[ManyInst409.O6.type] = KindlingsConfigWriter.derived[ManyInst409.O6.type]
  implicit val iWrO7: KindlingsConfigWriter[ManyInst409.O7.type] = KindlingsConfigWriter.derived[ManyInst409.O7.type]
  implicit val iWrO8: KindlingsConfigWriter[ManyInst409.O8.type] = KindlingsConfigWriter.derived[ManyInst409.O8.type]
  implicit val iWrO9: KindlingsConfigWriter[ManyInst409.O9.type] = KindlingsConfigWriter.derived[ManyInst409.O9.type]
  implicit val iWrO10: KindlingsConfigWriter[ManyInst409.O10.type] = KindlingsConfigWriter.derived[ManyInst409.O10.type]
  implicit val iWrO11: KindlingsConfigWriter[ManyInst409.O11.type] = KindlingsConfigWriter.derived[ManyInst409.O11.type]
  implicit val iWrO12: KindlingsConfigWriter[ManyInst409.O12.type] = KindlingsConfigWriter.derived[ManyInst409.O12.type]
  implicit val iWrO13: KindlingsConfigWriter[ManyInst409.O13.type] = KindlingsConfigWriter.derived[ManyInst409.O13.type]
  implicit val iWrO14: KindlingsConfigWriter[ManyInst409.O14.type] = KindlingsConfigWriter.derived[ManyInst409.O14.type]
  implicit val iWrO15: KindlingsConfigWriter[ManyInst409.O15.type] = KindlingsConfigWriter.derived[ManyInst409.O15.type]
  implicit val iWrO16: KindlingsConfigWriter[ManyInst409.O16.type] = KindlingsConfigWriter.derived[ManyInst409.O16.type]
  implicit val iWrO17: KindlingsConfigWriter[ManyInst409.O17.type] = KindlingsConfigWriter.derived[ManyInst409.O17.type]
  implicit val iWrO18: KindlingsConfigWriter[ManyInst409.O18.type] = KindlingsConfigWriter.derived[ManyInst409.O18.type]
  implicit val iWrO19: KindlingsConfigWriter[ManyInst409.O19.type] = KindlingsConfigWriter.derived[ManyInst409.O19.type]
  implicit val iWrO20: KindlingsConfigWriter[ManyInst409.O20.type] = KindlingsConfigWriter.derived[ManyInst409.O20.type]
  implicit val iWrO21: KindlingsConfigWriter[ManyInst409.O21.type] = KindlingsConfigWriter.derived[ManyInst409.O21.type]
  implicit val iWrO22: KindlingsConfigWriter[ManyInst409.O22.type] = KindlingsConfigWriter.derived[ManyInst409.O22.type]
  implicit val iWrO23: KindlingsConfigWriter[ManyInst409.O23.type] = KindlingsConfigWriter.derived[ManyInst409.O23.type]
  implicit val iWrO24: KindlingsConfigWriter[ManyInst409.O24.type] = KindlingsConfigWriter.derived[ManyInst409.O24.type]
  implicit val iWrO25: KindlingsConfigWriter[ManyInst409.O25.type] = KindlingsConfigWriter.derived[ManyInst409.O25.type]
  implicit val iWrO26: KindlingsConfigWriter[ManyInst409.O26.type] = KindlingsConfigWriter.derived[ManyInst409.O26.type]
  implicit val iWrO27: KindlingsConfigWriter[ManyInst409.O27.type] = KindlingsConfigWriter.derived[ManyInst409.O27.type]
  implicit val iWrO28: KindlingsConfigWriter[ManyInst409.O28.type] = KindlingsConfigWriter.derived[ManyInst409.O28.type]
  implicit val iWrO29: KindlingsConfigWriter[ManyInst409.O29.type] = KindlingsConfigWriter.derived[ManyInst409.O29.type]
  implicit val iWrO30: KindlingsConfigWriter[ManyInst409.O30.type] = KindlingsConfigWriter.derived[ManyInst409.O30.type]
  implicit val iWrO31: KindlingsConfigWriter[ManyInst409.O31.type] = KindlingsConfigWriter.derived[ManyInst409.O31.type]
  implicit val iWrO32: KindlingsConfigWriter[ManyInst409.O32.type] = KindlingsConfigWriter.derived[ManyInst409.O32.type]
  implicit val iWrO33: KindlingsConfigWriter[ManyInst409.O33.type] = KindlingsConfigWriter.derived[ManyInst409.O33.type]
  implicit val iWrO34: KindlingsConfigWriter[ManyInst409.O34.type] = KindlingsConfigWriter.derived[ManyInst409.O34.type]
  implicit val iWrO35: KindlingsConfigWriter[ManyInst409.O35.type] = KindlingsConfigWriter.derived[ManyInst409.O35.type]
  implicit val iWrO36: KindlingsConfigWriter[ManyInst409.O36.type] = KindlingsConfigWriter.derived[ManyInst409.O36.type]
  implicit val iWrO37: KindlingsConfigWriter[ManyInst409.O37.type] = KindlingsConfigWriter.derived[ManyInst409.O37.type]
  implicit val iWrO38: KindlingsConfigWriter[ManyInst409.O38.type] = KindlingsConfigWriter.derived[ManyInst409.O38.type]
  implicit val iWrO39: KindlingsConfigWriter[ManyInst409.O39.type] = KindlingsConfigWriter.derived[ManyInst409.O39.type]
  implicit val iWrO40: KindlingsConfigWriter[ManyInst409.O40.type] = KindlingsConfigWriter.derived[ManyInst409.O40.type]
  implicit val iWrO41: KindlingsConfigWriter[ManyInst409.O41.type] = KindlingsConfigWriter.derived[ManyInst409.O41.type]
  implicit val iWrO42: KindlingsConfigWriter[ManyInst409.O42.type] = KindlingsConfigWriter.derived[ManyInst409.O42.type]
  implicit val iWrO43: KindlingsConfigWriter[ManyInst409.O43.type] = KindlingsConfigWriter.derived[ManyInst409.O43.type]
  implicit val iWrO44: KindlingsConfigWriter[ManyInst409.O44.type] = KindlingsConfigWriter.derived[ManyInst409.O44.type]
  implicit val iWrO45: KindlingsConfigWriter[ManyInst409.O45.type] = KindlingsConfigWriter.derived[ManyInst409.O45.type]
  implicit val iWrO46: KindlingsConfigWriter[ManyInst409.O46.type] = KindlingsConfigWriter.derived[ManyInst409.O46.type]
  implicit val iWrO47: KindlingsConfigWriter[ManyInst409.O47.type] = KindlingsConfigWriter.derived[ManyInst409.O47.type]
  implicit val iWrO48: KindlingsConfigWriter[ManyInst409.O48.type] = KindlingsConfigWriter.derived[ManyInst409.O48.type]
  implicit val iWrO49: KindlingsConfigWriter[ManyInst409.O49.type] = KindlingsConfigWriter.derived[ManyInst409.O49.type]
  implicit val iWrO50: KindlingsConfigWriter[ManyInst409.O50.type] = KindlingsConfigWriter.derived[ManyInst409.O50.type]
  implicit val iWrO51: KindlingsConfigWriter[ManyInst409.O51.type] = KindlingsConfigWriter.derived[ManyInst409.O51.type]
  implicit val iWrO52: KindlingsConfigWriter[ManyInst409.O52.type] = KindlingsConfigWriter.derived[ManyInst409.O52.type]
  implicit val iWrO53: KindlingsConfigWriter[ManyInst409.O53.type] = KindlingsConfigWriter.derived[ManyInst409.O53.type]
  implicit val iWrO54: KindlingsConfigWriter[ManyInst409.O54.type] = KindlingsConfigWriter.derived[ManyInst409.O54.type]
  implicit val iWrO55: KindlingsConfigWriter[ManyInst409.O55.type] = KindlingsConfigWriter.derived[ManyInst409.O55.type]
  implicit val iWrO56: KindlingsConfigWriter[ManyInst409.O56.type] = KindlingsConfigWriter.derived[ManyInst409.O56.type]
  implicit val iWrO57: KindlingsConfigWriter[ManyInst409.O57.type] = KindlingsConfigWriter.derived[ManyInst409.O57.type]
  implicit val iWrO58: KindlingsConfigWriter[ManyInst409.O58.type] = KindlingsConfigWriter.derived[ManyInst409.O58.type]
  implicit val iWrO59: KindlingsConfigWriter[ManyInst409.O59.type] = KindlingsConfigWriter.derived[ManyInst409.O59.type]
  implicit val iWrO60: KindlingsConfigWriter[ManyInst409.O60.type] = KindlingsConfigWriter.derived[ManyInst409.O60.type]
  implicit val iWrO61: KindlingsConfigWriter[ManyInst409.O61.type] = KindlingsConfigWriter.derived[ManyInst409.O61.type]
  implicit val iWrO62: KindlingsConfigWriter[ManyInst409.O62.type] = KindlingsConfigWriter.derived[ManyInst409.O62.type]
  implicit val iWrO63: KindlingsConfigWriter[ManyInst409.O63.type] = KindlingsConfigWriter.derived[ManyInst409.O63.type]
  implicit val iWrO64: KindlingsConfigWriter[ManyInst409.O64.type] = KindlingsConfigWriter.derived[ManyInst409.O64.type]
  implicit val iWrO65: KindlingsConfigWriter[ManyInst409.O65.type] = KindlingsConfigWriter.derived[ManyInst409.O65.type]
  implicit val iWrO66: KindlingsConfigWriter[ManyInst409.O66.type] = KindlingsConfigWriter.derived[ManyInst409.O66.type]
  implicit val iWrO67: KindlingsConfigWriter[ManyInst409.O67.type] = KindlingsConfigWriter.derived[ManyInst409.O67.type]
  implicit val iWrO68: KindlingsConfigWriter[ManyInst409.O68.type] = KindlingsConfigWriter.derived[ManyInst409.O68.type]
  implicit val iWrO69: KindlingsConfigWriter[ManyInst409.O69.type] = KindlingsConfigWriter.derived[ManyInst409.O69.type]
  implicit val iWrO70: KindlingsConfigWriter[ManyInst409.O70.type] = KindlingsConfigWriter.derived[ManyInst409.O70.type]
  implicit val iWrO71: KindlingsConfigWriter[ManyInst409.O71.type] = KindlingsConfigWriter.derived[ManyInst409.O71.type]
  implicit val iWrO72: KindlingsConfigWriter[ManyInst409.O72.type] = KindlingsConfigWriter.derived[ManyInst409.O72.type]
  implicit val iWrO73: KindlingsConfigWriter[ManyInst409.O73.type] = KindlingsConfigWriter.derived[ManyInst409.O73.type]
  implicit val iWrO74: KindlingsConfigWriter[ManyInst409.O74.type] = KindlingsConfigWriter.derived[ManyInst409.O74.type]
  implicit val iWrO75: KindlingsConfigWriter[ManyInst409.O75.type] = KindlingsConfigWriter.derived[ManyInst409.O75.type]
  implicit val iWrO76: KindlingsConfigWriter[ManyInst409.O76.type] = KindlingsConfigWriter.derived[ManyInst409.O76.type]
  implicit val iWrO77: KindlingsConfigWriter[ManyInst409.O77.type] = KindlingsConfigWriter.derived[ManyInst409.O77.type]
  implicit val iWrO78: KindlingsConfigWriter[ManyInst409.O78.type] = KindlingsConfigWriter.derived[ManyInst409.O78.type]
  implicit val iWrO79: KindlingsConfigWriter[ManyInst409.O79.type] = KindlingsConfigWriter.derived[ManyInst409.O79.type]
  implicit val iWrO80: KindlingsConfigWriter[ManyInst409.O80.type] = KindlingsConfigWriter.derived[ManyInst409.O80.type]
  implicit val iWrO81: KindlingsConfigWriter[ManyInst409.O81.type] = KindlingsConfigWriter.derived[ManyInst409.O81.type]
  implicit val iWrO82: KindlingsConfigWriter[ManyInst409.O82.type] = KindlingsConfigWriter.derived[ManyInst409.O82.type]
  implicit val iWrO83: KindlingsConfigWriter[ManyInst409.O83.type] = KindlingsConfigWriter.derived[ManyInst409.O83.type]
  implicit val iWrO84: KindlingsConfigWriter[ManyInst409.O84.type] = KindlingsConfigWriter.derived[ManyInst409.O84.type]
  implicit val iWrO85: KindlingsConfigWriter[ManyInst409.O85.type] = KindlingsConfigWriter.derived[ManyInst409.O85.type]
  implicit val iWrO86: KindlingsConfigWriter[ManyInst409.O86.type] = KindlingsConfigWriter.derived[ManyInst409.O86.type]
  implicit val iWrO87: KindlingsConfigWriter[ManyInst409.O87.type] = KindlingsConfigWriter.derived[ManyInst409.O87.type]
  implicit val iWrO88: KindlingsConfigWriter[ManyInst409.O88.type] = KindlingsConfigWriter.derived[ManyInst409.O88.type]
  implicit val iWrO89: KindlingsConfigWriter[ManyInst409.O89.type] = KindlingsConfigWriter.derived[ManyInst409.O89.type]
  implicit val iWrO90: KindlingsConfigWriter[ManyInst409.O90.type] = KindlingsConfigWriter.derived[ManyInst409.O90.type]
  implicit val iWrO91: KindlingsConfigWriter[ManyInst409.O91.type] = KindlingsConfigWriter.derived[ManyInst409.O91.type]
  implicit val iWrO92: KindlingsConfigWriter[ManyInst409.O92.type] = KindlingsConfigWriter.derived[ManyInst409.O92.type]
  implicit val iWrO93: KindlingsConfigWriter[ManyInst409.O93.type] = KindlingsConfigWriter.derived[ManyInst409.O93.type]
  implicit val iWrO94: KindlingsConfigWriter[ManyInst409.O94.type] = KindlingsConfigWriter.derived[ManyInst409.O94.type]
  implicit val iWrO95: KindlingsConfigWriter[ManyInst409.O95.type] = KindlingsConfigWriter.derived[ManyInst409.O95.type]
  implicit val iWrO96: KindlingsConfigWriter[ManyInst409.O96.type] = KindlingsConfigWriter.derived[ManyInst409.O96.type]
  implicit val iWrO97: KindlingsConfigWriter[ManyInst409.O97.type] = KindlingsConfigWriter.derived[ManyInst409.O97.type]
  implicit val iWrO98: KindlingsConfigWriter[ManyInst409.O98.type] = KindlingsConfigWriter.derived[ManyInst409.O98.type]
  implicit val iWrO99: KindlingsConfigWriter[ManyInst409.O99.type] = KindlingsConfigWriter.derived[ManyInst409.O99.type]
  implicit val iWrO100: KindlingsConfigWriter[ManyInst409.O100.type] =
    KindlingsConfigWriter.derived[ManyInst409.O100.type]
  implicit val iWrO101: KindlingsConfigWriter[ManyInst409.O101.type] =
    KindlingsConfigWriter.derived[ManyInst409.O101.type]
  implicit val iWrO102: KindlingsConfigWriter[ManyInst409.O102.type] =
    KindlingsConfigWriter.derived[ManyInst409.O102.type]
  implicit val iWrO103: KindlingsConfigWriter[ManyInst409.O103.type] =
    KindlingsConfigWriter.derived[ManyInst409.O103.type]
  implicit val iWrO104: KindlingsConfigWriter[ManyInst409.O104.type] =
    KindlingsConfigWriter.derived[ManyInst409.O104.type]
  implicit val iWrO105: KindlingsConfigWriter[ManyInst409.O105.type] =
    KindlingsConfigWriter.derived[ManyInst409.O105.type]
  implicit val iWrO106: KindlingsConfigWriter[ManyInst409.O106.type] =
    KindlingsConfigWriter.derived[ManyInst409.O106.type]
  implicit val iWrO107: KindlingsConfigWriter[ManyInst409.O107.type] =
    KindlingsConfigWriter.derived[ManyInst409.O107.type]
  implicit val iWrO108: KindlingsConfigWriter[ManyInst409.O108.type] =
    KindlingsConfigWriter.derived[ManyInst409.O108.type]
  implicit val iWrO109: KindlingsConfigWriter[ManyInst409.O109.type] =
    KindlingsConfigWriter.derived[ManyInst409.O109.type]
  implicit val iWrO110: KindlingsConfigWriter[ManyInst409.O110.type] =
    KindlingsConfigWriter.derived[ManyInst409.O110.type]
  implicit val iWrO111: KindlingsConfigWriter[ManyInst409.O111.type] =
    KindlingsConfigWriter.derived[ManyInst409.O111.type]
  implicit val iWrO112: KindlingsConfigWriter[ManyInst409.O112.type] =
    KindlingsConfigWriter.derived[ManyInst409.O112.type]
  implicit val iWrO113: KindlingsConfigWriter[ManyInst409.O113.type] =
    KindlingsConfigWriter.derived[ManyInst409.O113.type]
  implicit val iWrO114: KindlingsConfigWriter[ManyInst409.O114.type] =
    KindlingsConfigWriter.derived[ManyInst409.O114.type]
  implicit val iWrO115: KindlingsConfigWriter[ManyInst409.O115.type] =
    KindlingsConfigWriter.derived[ManyInst409.O115.type]
  implicit val iWrO116: KindlingsConfigWriter[ManyInst409.O116.type] =
    KindlingsConfigWriter.derived[ManyInst409.O116.type]
  implicit val iWrO117: KindlingsConfigWriter[ManyInst409.O117.type] =
    KindlingsConfigWriter.derived[ManyInst409.O117.type]
  implicit val iWrO118: KindlingsConfigWriter[ManyInst409.O118.type] =
    KindlingsConfigWriter.derived[ManyInst409.O118.type]
  implicit val iWrO119: KindlingsConfigWriter[ManyInst409.O119.type] =
    KindlingsConfigWriter.derived[ManyInst409.O119.type]
  implicit val iWrO120: KindlingsConfigWriter[ManyInst409.O120.type] =
    KindlingsConfigWriter.derived[ManyInst409.O120.type]
  implicit val iWrO121: KindlingsConfigWriter[ManyInst409.O121.type] =
    KindlingsConfigWriter.derived[ManyInst409.O121.type]
  implicit val iWrO122: KindlingsConfigWriter[ManyInst409.O122.type] =
    KindlingsConfigWriter.derived[ManyInst409.O122.type]
  implicit val iWrO123: KindlingsConfigWriter[ManyInst409.O123.type] =
    KindlingsConfigWriter.derived[ManyInst409.O123.type]
  implicit val iWrO124: KindlingsConfigWriter[ManyInst409.O124.type] =
    KindlingsConfigWriter.derived[ManyInst409.O124.type]
  implicit val iWrO125: KindlingsConfigWriter[ManyInst409.O125.type] =
    KindlingsConfigWriter.derived[ManyInst409.O125.type]
  implicit val iWrO126: KindlingsConfigWriter[ManyInst409.O126.type] =
    KindlingsConfigWriter.derived[ManyInst409.O126.type]
  implicit val iWrO127: KindlingsConfigWriter[ManyInst409.O127.type] =
    KindlingsConfigWriter.derived[ManyInst409.O127.type]
  implicit val iWrO128: KindlingsConfigWriter[ManyInst409.O128.type] =
    KindlingsConfigWriter.derived[ManyInst409.O128.type]
  implicit val iWrO129: KindlingsConfigWriter[ManyInst409.O129.type] =
    KindlingsConfigWriter.derived[ManyInst409.O129.type]
  implicit val iWrO130: KindlingsConfigWriter[ManyInst409.O130.type] =
    KindlingsConfigWriter.derived[ManyInst409.O130.type]
  implicit val iWrO131: KindlingsConfigWriter[ManyInst409.O131.type] =
    KindlingsConfigWriter.derived[ManyInst409.O131.type]
  implicit val iWrO132: KindlingsConfigWriter[ManyInst409.O132.type] =
    KindlingsConfigWriter.derived[ManyInst409.O132.type]
  implicit val iWrO133: KindlingsConfigWriter[ManyInst409.O133.type] =
    KindlingsConfigWriter.derived[ManyInst409.O133.type]
  implicit val iWrO134: KindlingsConfigWriter[ManyInst409.O134.type] =
    KindlingsConfigWriter.derived[ManyInst409.O134.type]
  implicit val iWrO135: KindlingsConfigWriter[ManyInst409.O135.type] =
    KindlingsConfigWriter.derived[ManyInst409.O135.type]
  implicit val iWrO136: KindlingsConfigWriter[ManyInst409.O136.type] =
    KindlingsConfigWriter.derived[ManyInst409.O136.type]
  implicit val iWrO137: KindlingsConfigWriter[ManyInst409.O137.type] =
    KindlingsConfigWriter.derived[ManyInst409.O137.type]
  implicit val iWrO138: KindlingsConfigWriter[ManyInst409.O138.type] =
    KindlingsConfigWriter.derived[ManyInst409.O138.type]
  implicit val iWrO139: KindlingsConfigWriter[ManyInst409.O139.type] =
    KindlingsConfigWriter.derived[ManyInst409.O139.type]
  implicit val iWrO140: KindlingsConfigWriter[ManyInst409.O140.type] =
    KindlingsConfigWriter.derived[ManyInst409.O140.type]
  implicit val iWrO141: KindlingsConfigWriter[ManyInst409.O141.type] =
    KindlingsConfigWriter.derived[ManyInst409.O141.type]
  implicit val iWrO142: KindlingsConfigWriter[ManyInst409.O142.type] =
    KindlingsConfigWriter.derived[ManyInst409.O142.type]
  implicit val iWrO143: KindlingsConfigWriter[ManyInst409.O143.type] =
    KindlingsConfigWriter.derived[ManyInst409.O143.type]
  implicit val iWrO144: KindlingsConfigWriter[ManyInst409.O144.type] =
    KindlingsConfigWriter.derived[ManyInst409.O144.type]
  implicit val iWrO145: KindlingsConfigWriter[ManyInst409.O145.type] =
    KindlingsConfigWriter.derived[ManyInst409.O145.type]
  implicit val iWrO146: KindlingsConfigWriter[ManyInst409.O146.type] =
    KindlingsConfigWriter.derived[ManyInst409.O146.type]
  implicit val iWrO147: KindlingsConfigWriter[ManyInst409.O147.type] =
    KindlingsConfigWriter.derived[ManyInst409.O147.type]
  implicit val iWrO148: KindlingsConfigWriter[ManyInst409.O148.type] =
    KindlingsConfigWriter.derived[ManyInst409.O148.type]
  implicit val iWrO149: KindlingsConfigWriter[ManyInst409.O149.type] =
    KindlingsConfigWriter.derived[ManyInst409.O149.type]
  implicit val iWrO150: KindlingsConfigWriter[ManyInst409.O150.type] =
    KindlingsConfigWriter.derived[ManyInst409.O150.type]
  implicit val iWrO151: KindlingsConfigWriter[ManyInst409.O151.type] =
    KindlingsConfigWriter.derived[ManyInst409.O151.type]
  implicit val iWrO152: KindlingsConfigWriter[ManyInst409.O152.type] =
    KindlingsConfigWriter.derived[ManyInst409.O152.type]
  implicit val iWrO153: KindlingsConfigWriter[ManyInst409.O153.type] =
    KindlingsConfigWriter.derived[ManyInst409.O153.type]
  implicit val iWrO154: KindlingsConfigWriter[ManyInst409.O154.type] =
    KindlingsConfigWriter.derived[ManyInst409.O154.type]
  implicit val iWrO155: KindlingsConfigWriter[ManyInst409.O155.type] =
    KindlingsConfigWriter.derived[ManyInst409.O155.type]
  implicit val iWrO156: KindlingsConfigWriter[ManyInst409.O156.type] =
    KindlingsConfigWriter.derived[ManyInst409.O156.type]
  implicit val iWrO157: KindlingsConfigWriter[ManyInst409.O157.type] =
    KindlingsConfigWriter.derived[ManyInst409.O157.type]
  implicit val iWrO158: KindlingsConfigWriter[ManyInst409.O158.type] =
    KindlingsConfigWriter.derived[ManyInst409.O158.type]
  implicit val iWrO159: KindlingsConfigWriter[ManyInst409.O159.type] =
    KindlingsConfigWriter.derived[ManyInst409.O159.type]
  implicit val iWrO160: KindlingsConfigWriter[ManyInst409.O160.type] =
    KindlingsConfigWriter.derived[ManyInst409.O160.type]
  implicit val iWrO161: KindlingsConfigWriter[ManyInst409.O161.type] =
    KindlingsConfigWriter.derived[ManyInst409.O161.type]
  implicit val iWrO162: KindlingsConfigWriter[ManyInst409.O162.type] =
    KindlingsConfigWriter.derived[ManyInst409.O162.type]
  implicit val iWrO163: KindlingsConfigWriter[ManyInst409.O163.type] =
    KindlingsConfigWriter.derived[ManyInst409.O163.type]
  implicit val iWrO164: KindlingsConfigWriter[ManyInst409.O164.type] =
    KindlingsConfigWriter.derived[ManyInst409.O164.type]
  implicit val iWrO165: KindlingsConfigWriter[ManyInst409.O165.type] =
    KindlingsConfigWriter.derived[ManyInst409.O165.type]
  implicit val iWrO166: KindlingsConfigWriter[ManyInst409.O166.type] =
    KindlingsConfigWriter.derived[ManyInst409.O166.type]
  implicit val iWrO167: KindlingsConfigWriter[ManyInst409.O167.type] =
    KindlingsConfigWriter.derived[ManyInst409.O167.type]
  implicit val iWrO168: KindlingsConfigWriter[ManyInst409.O168.type] =
    KindlingsConfigWriter.derived[ManyInst409.O168.type]
  implicit val iWrO169: KindlingsConfigWriter[ManyInst409.O169.type] =
    KindlingsConfigWriter.derived[ManyInst409.O169.type]
  implicit val iWrO170: KindlingsConfigWriter[ManyInst409.O170.type] =
    KindlingsConfigWriter.derived[ManyInst409.O170.type]
  implicit val iWrO171: KindlingsConfigWriter[ManyInst409.O171.type] =
    KindlingsConfigWriter.derived[ManyInst409.O171.type]
  implicit val iWrO172: KindlingsConfigWriter[ManyInst409.O172.type] =
    KindlingsConfigWriter.derived[ManyInst409.O172.type]
  implicit val iWrO173: KindlingsConfigWriter[ManyInst409.O173.type] =
    KindlingsConfigWriter.derived[ManyInst409.O173.type]
  implicit val iWrO174: KindlingsConfigWriter[ManyInst409.O174.type] =
    KindlingsConfigWriter.derived[ManyInst409.O174.type]
  implicit val iWrO175: KindlingsConfigWriter[ManyInst409.O175.type] =
    KindlingsConfigWriter.derived[ManyInst409.O175.type]
  implicit val iWrO176: KindlingsConfigWriter[ManyInst409.O176.type] =
    KindlingsConfigWriter.derived[ManyInst409.O176.type]
  implicit val iWrO177: KindlingsConfigWriter[ManyInst409.O177.type] =
    KindlingsConfigWriter.derived[ManyInst409.O177.type]
  implicit val iWrO178: KindlingsConfigWriter[ManyInst409.O178.type] =
    KindlingsConfigWriter.derived[ManyInst409.O178.type]
  implicit val iWrO179: KindlingsConfigWriter[ManyInst409.O179.type] =
    KindlingsConfigWriter.derived[ManyInst409.O179.type]
  implicit val iWrO180: KindlingsConfigWriter[ManyInst409.O180.type] =
    KindlingsConfigWriter.derived[ManyInst409.O180.type]
  implicit val iWrO181: KindlingsConfigWriter[ManyInst409.O181.type] =
    KindlingsConfigWriter.derived[ManyInst409.O181.type]
  implicit val iWrO182: KindlingsConfigWriter[ManyInst409.O182.type] =
    KindlingsConfigWriter.derived[ManyInst409.O182.type]
  implicit val iWrO183: KindlingsConfigWriter[ManyInst409.O183.type] =
    KindlingsConfigWriter.derived[ManyInst409.O183.type]
  implicit val iWrO184: KindlingsConfigWriter[ManyInst409.O184.type] =
    KindlingsConfigWriter.derived[ManyInst409.O184.type]
  implicit val iWrO185: KindlingsConfigWriter[ManyInst409.O185.type] =
    KindlingsConfigWriter.derived[ManyInst409.O185.type]
  implicit val iWrO186: KindlingsConfigWriter[ManyInst409.O186.type] =
    KindlingsConfigWriter.derived[ManyInst409.O186.type]
  implicit val iWrO187: KindlingsConfigWriter[ManyInst409.O187.type] =
    KindlingsConfigWriter.derived[ManyInst409.O187.type]
  implicit val iWrO188: KindlingsConfigWriter[ManyInst409.O188.type] =
    KindlingsConfigWriter.derived[ManyInst409.O188.type]
  implicit val iWrO189: KindlingsConfigWriter[ManyInst409.O189.type] =
    KindlingsConfigWriter.derived[ManyInst409.O189.type]
  implicit val iWrO190: KindlingsConfigWriter[ManyInst409.O190.type] =
    KindlingsConfigWriter.derived[ManyInst409.O190.type]
  implicit val iWrO191: KindlingsConfigWriter[ManyInst409.O191.type] =
    KindlingsConfigWriter.derived[ManyInst409.O191.type]
  implicit val iWrO192: KindlingsConfigWriter[ManyInst409.O192.type] =
    KindlingsConfigWriter.derived[ManyInst409.O192.type]
  implicit val iWrO193: KindlingsConfigWriter[ManyInst409.O193.type] =
    KindlingsConfigWriter.derived[ManyInst409.O193.type]
  implicit val iWrO194: KindlingsConfigWriter[ManyInst409.O194.type] =
    KindlingsConfigWriter.derived[ManyInst409.O194.type]
  implicit val iWrO195: KindlingsConfigWriter[ManyInst409.O195.type] =
    KindlingsConfigWriter.derived[ManyInst409.O195.type]
  implicit val iWrO196: KindlingsConfigWriter[ManyInst409.O196.type] =
    KindlingsConfigWriter.derived[ManyInst409.O196.type]
  implicit val iWrO197: KindlingsConfigWriter[ManyInst409.O197.type] =
    KindlingsConfigWriter.derived[ManyInst409.O197.type]
  implicit val iWrO198: KindlingsConfigWriter[ManyInst409.O198.type] =
    KindlingsConfigWriter.derived[ManyInst409.O198.type]
  implicit val iWrO199: KindlingsConfigWriter[ManyInst409.O199.type] =
    KindlingsConfigWriter.derived[ManyInst409.O199.type]
  implicit val iWrO200: KindlingsConfigWriter[ManyInst409.O200.type] =
    KindlingsConfigWriter.derived[ManyInst409.O200.type]
  implicit val iWrO201: KindlingsConfigWriter[ManyInst409.O201.type] =
    KindlingsConfigWriter.derived[ManyInst409.O201.type]
  implicit val iWrO202: KindlingsConfigWriter[ManyInst409.O202.type] =
    KindlingsConfigWriter.derived[ManyInst409.O202.type]
  implicit val iWrO203: KindlingsConfigWriter[ManyInst409.O203.type] =
    KindlingsConfigWriter.derived[ManyInst409.O203.type]
  implicit val iWrO204: KindlingsConfigWriter[ManyInst409.O204.type] =
    KindlingsConfigWriter.derived[ManyInst409.O204.type]
  implicit val iWrO205: KindlingsConfigWriter[ManyInst409.O205.type] =
    KindlingsConfigWriter.derived[ManyInst409.O205.type]
  implicit val iWrO206: KindlingsConfigWriter[ManyInst409.O206.type] =
    KindlingsConfigWriter.derived[ManyInst409.O206.type]
  implicit val iWrO207: KindlingsConfigWriter[ManyInst409.O207.type] =
    KindlingsConfigWriter.derived[ManyInst409.O207.type]
  implicit val iWrO208: KindlingsConfigWriter[ManyInst409.O208.type] =
    KindlingsConfigWriter.derived[ManyInst409.O208.type]
  implicit val iWrO209: KindlingsConfigWriter[ManyInst409.O209.type] =
    KindlingsConfigWriter.derived[ManyInst409.O209.type]
  implicit val iWrO210: KindlingsConfigWriter[ManyInst409.O210.type] =
    KindlingsConfigWriter.derived[ManyInst409.O210.type]
  implicit val iWrO211: KindlingsConfigWriter[ManyInst409.O211.type] =
    KindlingsConfigWriter.derived[ManyInst409.O211.type]
  implicit val iWrO212: KindlingsConfigWriter[ManyInst409.O212.type] =
    KindlingsConfigWriter.derived[ManyInst409.O212.type]
  implicit val iWrO213: KindlingsConfigWriter[ManyInst409.O213.type] =
    KindlingsConfigWriter.derived[ManyInst409.O213.type]
  implicit val iWrO214: KindlingsConfigWriter[ManyInst409.O214.type] =
    KindlingsConfigWriter.derived[ManyInst409.O214.type]
  implicit val iWrO215: KindlingsConfigWriter[ManyInst409.O215.type] =
    KindlingsConfigWriter.derived[ManyInst409.O215.type]
  implicit val iWrO216: KindlingsConfigWriter[ManyInst409.O216.type] =
    KindlingsConfigWriter.derived[ManyInst409.O216.type]
  implicit val iWrO217: KindlingsConfigWriter[ManyInst409.O217.type] =
    KindlingsConfigWriter.derived[ManyInst409.O217.type]
  implicit val iWrO218: KindlingsConfigWriter[ManyInst409.O218.type] =
    KindlingsConfigWriter.derived[ManyInst409.O218.type]
  implicit val iWrO219: KindlingsConfigWriter[ManyInst409.O219.type] =
    KindlingsConfigWriter.derived[ManyInst409.O219.type]
  implicit val iWrO220: KindlingsConfigWriter[ManyInst409.O220.type] =
    KindlingsConfigWriter.derived[ManyInst409.O220.type]
  implicit val iWrO221: KindlingsConfigWriter[ManyInst409.O221.type] =
    KindlingsConfigWriter.derived[ManyInst409.O221.type]
  implicit val iWrO222: KindlingsConfigWriter[ManyInst409.O222.type] =
    KindlingsConfigWriter.derived[ManyInst409.O222.type]
  implicit val iWrO223: KindlingsConfigWriter[ManyInst409.O223.type] =
    KindlingsConfigWriter.derived[ManyInst409.O223.type]
  implicit val iWrO224: KindlingsConfigWriter[ManyInst409.O224.type] =
    KindlingsConfigWriter.derived[ManyInst409.O224.type]
  implicit val iWrO225: KindlingsConfigWriter[ManyInst409.O225.type] =
    KindlingsConfigWriter.derived[ManyInst409.O225.type]
  implicit val iWrO226: KindlingsConfigWriter[ManyInst409.O226.type] =
    KindlingsConfigWriter.derived[ManyInst409.O226.type]
  implicit val iWrO227: KindlingsConfigWriter[ManyInst409.O227.type] =
    KindlingsConfigWriter.derived[ManyInst409.O227.type]
  implicit val iWrO228: KindlingsConfigWriter[ManyInst409.O228.type] =
    KindlingsConfigWriter.derived[ManyInst409.O228.type]
  implicit val iWrO229: KindlingsConfigWriter[ManyInst409.O229.type] =
    KindlingsConfigWriter.derived[ManyInst409.O229.type]
  implicit val iWrO230: KindlingsConfigWriter[ManyInst409.O230.type] =
    KindlingsConfigWriter.derived[ManyInst409.O230.type]
  implicit val iWrO231: KindlingsConfigWriter[ManyInst409.O231.type] =
    KindlingsConfigWriter.derived[ManyInst409.O231.type]
  implicit val iWrO232: KindlingsConfigWriter[ManyInst409.O232.type] =
    KindlingsConfigWriter.derived[ManyInst409.O232.type]
  implicit val iWrO233: KindlingsConfigWriter[ManyInst409.O233.type] =
    KindlingsConfigWriter.derived[ManyInst409.O233.type]
  implicit val iWrO234: KindlingsConfigWriter[ManyInst409.O234.type] =
    KindlingsConfigWriter.derived[ManyInst409.O234.type]
  implicit val iWrO235: KindlingsConfigWriter[ManyInst409.O235.type] =
    KindlingsConfigWriter.derived[ManyInst409.O235.type]
  implicit val iWrO236: KindlingsConfigWriter[ManyInst409.O236.type] =
    KindlingsConfigWriter.derived[ManyInst409.O236.type]
  implicit val iWrO237: KindlingsConfigWriter[ManyInst409.O237.type] =
    KindlingsConfigWriter.derived[ManyInst409.O237.type]
  implicit val iWrO238: KindlingsConfigWriter[ManyInst409.O238.type] =
    KindlingsConfigWriter.derived[ManyInst409.O238.type]
  implicit val iWrO239: KindlingsConfigWriter[ManyInst409.O239.type] =
    KindlingsConfigWriter.derived[ManyInst409.O239.type]
  implicit val iWrO240: KindlingsConfigWriter[ManyInst409.O240.type] =
    KindlingsConfigWriter.derived[ManyInst409.O240.type]
  implicit val iWrO241: KindlingsConfigWriter[ManyInst409.O241.type] =
    KindlingsConfigWriter.derived[ManyInst409.O241.type]
  implicit val iWrO242: KindlingsConfigWriter[ManyInst409.O242.type] =
    KindlingsConfigWriter.derived[ManyInst409.O242.type]
  implicit val iWrO243: KindlingsConfigWriter[ManyInst409.O243.type] =
    KindlingsConfigWriter.derived[ManyInst409.O243.type]
  implicit val iWrO244: KindlingsConfigWriter[ManyInst409.O244.type] =
    KindlingsConfigWriter.derived[ManyInst409.O244.type]
  implicit val iWrO245: KindlingsConfigWriter[ManyInst409.O245.type] =
    KindlingsConfigWriter.derived[ManyInst409.O245.type]
  implicit val iWrO246: KindlingsConfigWriter[ManyInst409.O246.type] =
    KindlingsConfigWriter.derived[ManyInst409.O246.type]
  implicit val iWrO247: KindlingsConfigWriter[ManyInst409.O247.type] =
    KindlingsConfigWriter.derived[ManyInst409.O247.type]
  implicit val iWrO248: KindlingsConfigWriter[ManyInst409.O248.type] =
    KindlingsConfigWriter.derived[ManyInst409.O248.type]
  implicit val iWrO249: KindlingsConfigWriter[ManyInst409.O249.type] =
    KindlingsConfigWriter.derived[ManyInst409.O249.type]
  implicit val iWrO250: KindlingsConfigWriter[ManyInst409.O250.type] =
    KindlingsConfigWriter.derived[ManyInst409.O250.type]
  implicit val iWrO251: KindlingsConfigWriter[ManyInst409.O251.type] =
    KindlingsConfigWriter.derived[ManyInst409.O251.type]
  implicit val iWrO252: KindlingsConfigWriter[ManyInst409.O252.type] =
    KindlingsConfigWriter.derived[ManyInst409.O252.type]
  implicit val iWrO253: KindlingsConfigWriter[ManyInst409.O253.type] =
    KindlingsConfigWriter.derived[ManyInst409.O253.type]
  implicit val iWrO254: KindlingsConfigWriter[ManyInst409.O254.type] =
    KindlingsConfigWriter.derived[ManyInst409.O254.type]
  implicit val iWrO255: KindlingsConfigWriter[ManyInst409.O255.type] =
    KindlingsConfigWriter.derived[ManyInst409.O255.type]
  implicit val iWrO256: KindlingsConfigWriter[ManyInst409.O256.type] =
    KindlingsConfigWriter.derived[ManyInst409.O256.type]
  implicit val iWrO257: KindlingsConfigWriter[ManyInst409.O257.type] =
    KindlingsConfigWriter.derived[ManyInst409.O257.type]
  implicit val iWrO258: KindlingsConfigWriter[ManyInst409.O258.type] =
    KindlingsConfigWriter.derived[ManyInst409.O258.type]
  implicit val iWrO259: KindlingsConfigWriter[ManyInst409.O259.type] =
    KindlingsConfigWriter.derived[ManyInst409.O259.type]
  implicit val iRdK1: KindlingsConfigReader[ManyInst409.K1] = KindlingsConfigReader.derived[ManyInst409.K1]
  implicit val iRdO1: KindlingsConfigReader[ManyInst409.O1.type] = KindlingsConfigReader.derived[ManyInst409.O1.type]
  implicit val iRdO2: KindlingsConfigReader[ManyInst409.O2.type] = KindlingsConfigReader.derived[ManyInst409.O2.type]
  implicit val iRdO3: KindlingsConfigReader[ManyInst409.O3.type] = KindlingsConfigReader.derived[ManyInst409.O3.type]
  implicit val iRdO4: KindlingsConfigReader[ManyInst409.O4.type] = KindlingsConfigReader.derived[ManyInst409.O4.type]
  implicit val iRdO5: KindlingsConfigReader[ManyInst409.O5.type] = KindlingsConfigReader.derived[ManyInst409.O5.type]
  implicit val iRdO6: KindlingsConfigReader[ManyInst409.O6.type] = KindlingsConfigReader.derived[ManyInst409.O6.type]
  implicit val iRdO7: KindlingsConfigReader[ManyInst409.O7.type] = KindlingsConfigReader.derived[ManyInst409.O7.type]
  implicit val iRdO8: KindlingsConfigReader[ManyInst409.O8.type] = KindlingsConfigReader.derived[ManyInst409.O8.type]
  implicit val iRdO9: KindlingsConfigReader[ManyInst409.O9.type] = KindlingsConfigReader.derived[ManyInst409.O9.type]
  implicit val iRdO10: KindlingsConfigReader[ManyInst409.O10.type] = KindlingsConfigReader.derived[ManyInst409.O10.type]
  implicit val iRdO11: KindlingsConfigReader[ManyInst409.O11.type] = KindlingsConfigReader.derived[ManyInst409.O11.type]
  implicit val iRdO12: KindlingsConfigReader[ManyInst409.O12.type] = KindlingsConfigReader.derived[ManyInst409.O12.type]
  implicit val iRdO13: KindlingsConfigReader[ManyInst409.O13.type] = KindlingsConfigReader.derived[ManyInst409.O13.type]
  implicit val iRdO14: KindlingsConfigReader[ManyInst409.O14.type] = KindlingsConfigReader.derived[ManyInst409.O14.type]
  implicit val iRdO15: KindlingsConfigReader[ManyInst409.O15.type] = KindlingsConfigReader.derived[ManyInst409.O15.type]
  implicit val iRdO16: KindlingsConfigReader[ManyInst409.O16.type] = KindlingsConfigReader.derived[ManyInst409.O16.type]
  implicit val iRdO17: KindlingsConfigReader[ManyInst409.O17.type] = KindlingsConfigReader.derived[ManyInst409.O17.type]
  implicit val iRdO18: KindlingsConfigReader[ManyInst409.O18.type] = KindlingsConfigReader.derived[ManyInst409.O18.type]
  implicit val iRdO19: KindlingsConfigReader[ManyInst409.O19.type] = KindlingsConfigReader.derived[ManyInst409.O19.type]
  implicit val iRdO20: KindlingsConfigReader[ManyInst409.O20.type] = KindlingsConfigReader.derived[ManyInst409.O20.type]
  implicit val iRdO21: KindlingsConfigReader[ManyInst409.O21.type] = KindlingsConfigReader.derived[ManyInst409.O21.type]
  implicit val iRdO22: KindlingsConfigReader[ManyInst409.O22.type] = KindlingsConfigReader.derived[ManyInst409.O22.type]
  implicit val iRdO23: KindlingsConfigReader[ManyInst409.O23.type] = KindlingsConfigReader.derived[ManyInst409.O23.type]
  implicit val iRdO24: KindlingsConfigReader[ManyInst409.O24.type] = KindlingsConfigReader.derived[ManyInst409.O24.type]
  implicit val iRdO25: KindlingsConfigReader[ManyInst409.O25.type] = KindlingsConfigReader.derived[ManyInst409.O25.type]
  implicit val iRdO26: KindlingsConfigReader[ManyInst409.O26.type] = KindlingsConfigReader.derived[ManyInst409.O26.type]
  implicit val iRdO27: KindlingsConfigReader[ManyInst409.O27.type] = KindlingsConfigReader.derived[ManyInst409.O27.type]
  implicit val iRdO28: KindlingsConfigReader[ManyInst409.O28.type] = KindlingsConfigReader.derived[ManyInst409.O28.type]
  implicit val iRdO29: KindlingsConfigReader[ManyInst409.O29.type] = KindlingsConfigReader.derived[ManyInst409.O29.type]
  implicit val iRdO30: KindlingsConfigReader[ManyInst409.O30.type] = KindlingsConfigReader.derived[ManyInst409.O30.type]
  implicit val iRdO31: KindlingsConfigReader[ManyInst409.O31.type] = KindlingsConfigReader.derived[ManyInst409.O31.type]
  implicit val iRdO32: KindlingsConfigReader[ManyInst409.O32.type] = KindlingsConfigReader.derived[ManyInst409.O32.type]
  implicit val iRdO33: KindlingsConfigReader[ManyInst409.O33.type] = KindlingsConfigReader.derived[ManyInst409.O33.type]
  implicit val iRdO34: KindlingsConfigReader[ManyInst409.O34.type] = KindlingsConfigReader.derived[ManyInst409.O34.type]
  implicit val iRdO35: KindlingsConfigReader[ManyInst409.O35.type] = KindlingsConfigReader.derived[ManyInst409.O35.type]
  implicit val iRdO36: KindlingsConfigReader[ManyInst409.O36.type] = KindlingsConfigReader.derived[ManyInst409.O36.type]
  implicit val iRdO37: KindlingsConfigReader[ManyInst409.O37.type] = KindlingsConfigReader.derived[ManyInst409.O37.type]
  implicit val iRdO38: KindlingsConfigReader[ManyInst409.O38.type] = KindlingsConfigReader.derived[ManyInst409.O38.type]
  implicit val iRdO39: KindlingsConfigReader[ManyInst409.O39.type] = KindlingsConfigReader.derived[ManyInst409.O39.type]
  implicit val iRdO40: KindlingsConfigReader[ManyInst409.O40.type] = KindlingsConfigReader.derived[ManyInst409.O40.type]
  implicit val iRdO41: KindlingsConfigReader[ManyInst409.O41.type] = KindlingsConfigReader.derived[ManyInst409.O41.type]
  implicit val iRdO42: KindlingsConfigReader[ManyInst409.O42.type] = KindlingsConfigReader.derived[ManyInst409.O42.type]
  implicit val iRdO43: KindlingsConfigReader[ManyInst409.O43.type] = KindlingsConfigReader.derived[ManyInst409.O43.type]
  implicit val iRdO44: KindlingsConfigReader[ManyInst409.O44.type] = KindlingsConfigReader.derived[ManyInst409.O44.type]
  implicit val iRdO45: KindlingsConfigReader[ManyInst409.O45.type] = KindlingsConfigReader.derived[ManyInst409.O45.type]
  implicit val iRdO46: KindlingsConfigReader[ManyInst409.O46.type] = KindlingsConfigReader.derived[ManyInst409.O46.type]
  implicit val iRdO47: KindlingsConfigReader[ManyInst409.O47.type] = KindlingsConfigReader.derived[ManyInst409.O47.type]
  implicit val iRdO48: KindlingsConfigReader[ManyInst409.O48.type] = KindlingsConfigReader.derived[ManyInst409.O48.type]
  implicit val iRdO49: KindlingsConfigReader[ManyInst409.O49.type] = KindlingsConfigReader.derived[ManyInst409.O49.type]
  implicit val iRdO50: KindlingsConfigReader[ManyInst409.O50.type] = KindlingsConfigReader.derived[ManyInst409.O50.type]
  implicit val iRdO51: KindlingsConfigReader[ManyInst409.O51.type] = KindlingsConfigReader.derived[ManyInst409.O51.type]
  implicit val iRdO52: KindlingsConfigReader[ManyInst409.O52.type] = KindlingsConfigReader.derived[ManyInst409.O52.type]
  implicit val iRdO53: KindlingsConfigReader[ManyInst409.O53.type] = KindlingsConfigReader.derived[ManyInst409.O53.type]
  implicit val iRdO54: KindlingsConfigReader[ManyInst409.O54.type] = KindlingsConfigReader.derived[ManyInst409.O54.type]
  implicit val iRdO55: KindlingsConfigReader[ManyInst409.O55.type] = KindlingsConfigReader.derived[ManyInst409.O55.type]
  implicit val iRdO56: KindlingsConfigReader[ManyInst409.O56.type] = KindlingsConfigReader.derived[ManyInst409.O56.type]
  implicit val iRdO57: KindlingsConfigReader[ManyInst409.O57.type] = KindlingsConfigReader.derived[ManyInst409.O57.type]
  implicit val iRdO58: KindlingsConfigReader[ManyInst409.O58.type] = KindlingsConfigReader.derived[ManyInst409.O58.type]
  implicit val iRdO59: KindlingsConfigReader[ManyInst409.O59.type] = KindlingsConfigReader.derived[ManyInst409.O59.type]
  implicit val iRdO60: KindlingsConfigReader[ManyInst409.O60.type] = KindlingsConfigReader.derived[ManyInst409.O60.type]
  implicit val iRdO61: KindlingsConfigReader[ManyInst409.O61.type] = KindlingsConfigReader.derived[ManyInst409.O61.type]
  implicit val iRdO62: KindlingsConfigReader[ManyInst409.O62.type] = KindlingsConfigReader.derived[ManyInst409.O62.type]
  implicit val iRdO63: KindlingsConfigReader[ManyInst409.O63.type] = KindlingsConfigReader.derived[ManyInst409.O63.type]
  implicit val iRdO64: KindlingsConfigReader[ManyInst409.O64.type] = KindlingsConfigReader.derived[ManyInst409.O64.type]
  implicit val iRdO65: KindlingsConfigReader[ManyInst409.O65.type] = KindlingsConfigReader.derived[ManyInst409.O65.type]
  implicit val iRdO66: KindlingsConfigReader[ManyInst409.O66.type] = KindlingsConfigReader.derived[ManyInst409.O66.type]
  implicit val iRdO67: KindlingsConfigReader[ManyInst409.O67.type] = KindlingsConfigReader.derived[ManyInst409.O67.type]
  implicit val iRdO68: KindlingsConfigReader[ManyInst409.O68.type] = KindlingsConfigReader.derived[ManyInst409.O68.type]
  implicit val iRdO69: KindlingsConfigReader[ManyInst409.O69.type] = KindlingsConfigReader.derived[ManyInst409.O69.type]
  implicit val iRdO70: KindlingsConfigReader[ManyInst409.O70.type] = KindlingsConfigReader.derived[ManyInst409.O70.type]
  implicit val iRdO71: KindlingsConfigReader[ManyInst409.O71.type] = KindlingsConfigReader.derived[ManyInst409.O71.type]
  implicit val iRdO72: KindlingsConfigReader[ManyInst409.O72.type] = KindlingsConfigReader.derived[ManyInst409.O72.type]
  implicit val iRdO73: KindlingsConfigReader[ManyInst409.O73.type] = KindlingsConfigReader.derived[ManyInst409.O73.type]
  implicit val iRdO74: KindlingsConfigReader[ManyInst409.O74.type] = KindlingsConfigReader.derived[ManyInst409.O74.type]
  implicit val iRdO75: KindlingsConfigReader[ManyInst409.O75.type] = KindlingsConfigReader.derived[ManyInst409.O75.type]
  implicit val iRdO76: KindlingsConfigReader[ManyInst409.O76.type] = KindlingsConfigReader.derived[ManyInst409.O76.type]
  implicit val iRdO77: KindlingsConfigReader[ManyInst409.O77.type] = KindlingsConfigReader.derived[ManyInst409.O77.type]
  implicit val iRdO78: KindlingsConfigReader[ManyInst409.O78.type] = KindlingsConfigReader.derived[ManyInst409.O78.type]
  implicit val iRdO79: KindlingsConfigReader[ManyInst409.O79.type] = KindlingsConfigReader.derived[ManyInst409.O79.type]
  implicit val iRdO80: KindlingsConfigReader[ManyInst409.O80.type] = KindlingsConfigReader.derived[ManyInst409.O80.type]
  implicit val iRdO81: KindlingsConfigReader[ManyInst409.O81.type] = KindlingsConfigReader.derived[ManyInst409.O81.type]
  implicit val iRdO82: KindlingsConfigReader[ManyInst409.O82.type] = KindlingsConfigReader.derived[ManyInst409.O82.type]
  implicit val iRdO83: KindlingsConfigReader[ManyInst409.O83.type] = KindlingsConfigReader.derived[ManyInst409.O83.type]
  implicit val iRdO84: KindlingsConfigReader[ManyInst409.O84.type] = KindlingsConfigReader.derived[ManyInst409.O84.type]
  implicit val iRdO85: KindlingsConfigReader[ManyInst409.O85.type] = KindlingsConfigReader.derived[ManyInst409.O85.type]
  implicit val iRdO86: KindlingsConfigReader[ManyInst409.O86.type] = KindlingsConfigReader.derived[ManyInst409.O86.type]
  implicit val iRdO87: KindlingsConfigReader[ManyInst409.O87.type] = KindlingsConfigReader.derived[ManyInst409.O87.type]
  implicit val iRdO88: KindlingsConfigReader[ManyInst409.O88.type] = KindlingsConfigReader.derived[ManyInst409.O88.type]
  implicit val iRdO89: KindlingsConfigReader[ManyInst409.O89.type] = KindlingsConfigReader.derived[ManyInst409.O89.type]
  implicit val iRdO90: KindlingsConfigReader[ManyInst409.O90.type] = KindlingsConfigReader.derived[ManyInst409.O90.type]
  implicit val iRdO91: KindlingsConfigReader[ManyInst409.O91.type] = KindlingsConfigReader.derived[ManyInst409.O91.type]
  implicit val iRdO92: KindlingsConfigReader[ManyInst409.O92.type] = KindlingsConfigReader.derived[ManyInst409.O92.type]
  implicit val iRdO93: KindlingsConfigReader[ManyInst409.O93.type] = KindlingsConfigReader.derived[ManyInst409.O93.type]
  implicit val iRdO94: KindlingsConfigReader[ManyInst409.O94.type] = KindlingsConfigReader.derived[ManyInst409.O94.type]
  implicit val iRdO95: KindlingsConfigReader[ManyInst409.O95.type] = KindlingsConfigReader.derived[ManyInst409.O95.type]
  implicit val iRdO96: KindlingsConfigReader[ManyInst409.O96.type] = KindlingsConfigReader.derived[ManyInst409.O96.type]
  implicit val iRdO97: KindlingsConfigReader[ManyInst409.O97.type] = KindlingsConfigReader.derived[ManyInst409.O97.type]
  implicit val iRdO98: KindlingsConfigReader[ManyInst409.O98.type] = KindlingsConfigReader.derived[ManyInst409.O98.type]
  implicit val iRdO99: KindlingsConfigReader[ManyInst409.O99.type] = KindlingsConfigReader.derived[ManyInst409.O99.type]
  implicit val iRdO100: KindlingsConfigReader[ManyInst409.O100.type] =
    KindlingsConfigReader.derived[ManyInst409.O100.type]
  implicit val iRdO101: KindlingsConfigReader[ManyInst409.O101.type] =
    KindlingsConfigReader.derived[ManyInst409.O101.type]
  implicit val iRdO102: KindlingsConfigReader[ManyInst409.O102.type] =
    KindlingsConfigReader.derived[ManyInst409.O102.type]
  implicit val iRdO103: KindlingsConfigReader[ManyInst409.O103.type] =
    KindlingsConfigReader.derived[ManyInst409.O103.type]
  implicit val iRdO104: KindlingsConfigReader[ManyInst409.O104.type] =
    KindlingsConfigReader.derived[ManyInst409.O104.type]
  implicit val iRdO105: KindlingsConfigReader[ManyInst409.O105.type] =
    KindlingsConfigReader.derived[ManyInst409.O105.type]
  implicit val iRdO106: KindlingsConfigReader[ManyInst409.O106.type] =
    KindlingsConfigReader.derived[ManyInst409.O106.type]
  implicit val iRdO107: KindlingsConfigReader[ManyInst409.O107.type] =
    KindlingsConfigReader.derived[ManyInst409.O107.type]
  implicit val iRdO108: KindlingsConfigReader[ManyInst409.O108.type] =
    KindlingsConfigReader.derived[ManyInst409.O108.type]
  implicit val iRdO109: KindlingsConfigReader[ManyInst409.O109.type] =
    KindlingsConfigReader.derived[ManyInst409.O109.type]
  implicit val iRdO110: KindlingsConfigReader[ManyInst409.O110.type] =
    KindlingsConfigReader.derived[ManyInst409.O110.type]
  implicit val iRdO111: KindlingsConfigReader[ManyInst409.O111.type] =
    KindlingsConfigReader.derived[ManyInst409.O111.type]
  implicit val iRdO112: KindlingsConfigReader[ManyInst409.O112.type] =
    KindlingsConfigReader.derived[ManyInst409.O112.type]
  implicit val iRdO113: KindlingsConfigReader[ManyInst409.O113.type] =
    KindlingsConfigReader.derived[ManyInst409.O113.type]
  implicit val iRdO114: KindlingsConfigReader[ManyInst409.O114.type] =
    KindlingsConfigReader.derived[ManyInst409.O114.type]
  implicit val iRdO115: KindlingsConfigReader[ManyInst409.O115.type] =
    KindlingsConfigReader.derived[ManyInst409.O115.type]
  implicit val iRdO116: KindlingsConfigReader[ManyInst409.O116.type] =
    KindlingsConfigReader.derived[ManyInst409.O116.type]
  implicit val iRdO117: KindlingsConfigReader[ManyInst409.O117.type] =
    KindlingsConfigReader.derived[ManyInst409.O117.type]
  implicit val iRdO118: KindlingsConfigReader[ManyInst409.O118.type] =
    KindlingsConfigReader.derived[ManyInst409.O118.type]
  implicit val iRdO119: KindlingsConfigReader[ManyInst409.O119.type] =
    KindlingsConfigReader.derived[ManyInst409.O119.type]
  implicit val iRdO120: KindlingsConfigReader[ManyInst409.O120.type] =
    KindlingsConfigReader.derived[ManyInst409.O120.type]
  implicit val iRdO121: KindlingsConfigReader[ManyInst409.O121.type] =
    KindlingsConfigReader.derived[ManyInst409.O121.type]
  implicit val iRdO122: KindlingsConfigReader[ManyInst409.O122.type] =
    KindlingsConfigReader.derived[ManyInst409.O122.type]
  implicit val iRdO123: KindlingsConfigReader[ManyInst409.O123.type] =
    KindlingsConfigReader.derived[ManyInst409.O123.type]
  implicit val iRdO124: KindlingsConfigReader[ManyInst409.O124.type] =
    KindlingsConfigReader.derived[ManyInst409.O124.type]
  implicit val iRdO125: KindlingsConfigReader[ManyInst409.O125.type] =
    KindlingsConfigReader.derived[ManyInst409.O125.type]
  implicit val iRdO126: KindlingsConfigReader[ManyInst409.O126.type] =
    KindlingsConfigReader.derived[ManyInst409.O126.type]
  implicit val iRdO127: KindlingsConfigReader[ManyInst409.O127.type] =
    KindlingsConfigReader.derived[ManyInst409.O127.type]
  implicit val iRdO128: KindlingsConfigReader[ManyInst409.O128.type] =
    KindlingsConfigReader.derived[ManyInst409.O128.type]
  implicit val iRdO129: KindlingsConfigReader[ManyInst409.O129.type] =
    KindlingsConfigReader.derived[ManyInst409.O129.type]
  implicit val iRdO130: KindlingsConfigReader[ManyInst409.O130.type] =
    KindlingsConfigReader.derived[ManyInst409.O130.type]
  implicit val iRdO131: KindlingsConfigReader[ManyInst409.O131.type] =
    KindlingsConfigReader.derived[ManyInst409.O131.type]
  implicit val iRdO132: KindlingsConfigReader[ManyInst409.O132.type] =
    KindlingsConfigReader.derived[ManyInst409.O132.type]
  implicit val iRdO133: KindlingsConfigReader[ManyInst409.O133.type] =
    KindlingsConfigReader.derived[ManyInst409.O133.type]
  implicit val iRdO134: KindlingsConfigReader[ManyInst409.O134.type] =
    KindlingsConfigReader.derived[ManyInst409.O134.type]
  implicit val iRdO135: KindlingsConfigReader[ManyInst409.O135.type] =
    KindlingsConfigReader.derived[ManyInst409.O135.type]
  implicit val iRdO136: KindlingsConfigReader[ManyInst409.O136.type] =
    KindlingsConfigReader.derived[ManyInst409.O136.type]
  implicit val iRdO137: KindlingsConfigReader[ManyInst409.O137.type] =
    KindlingsConfigReader.derived[ManyInst409.O137.type]
  implicit val iRdO138: KindlingsConfigReader[ManyInst409.O138.type] =
    KindlingsConfigReader.derived[ManyInst409.O138.type]
  implicit val iRdO139: KindlingsConfigReader[ManyInst409.O139.type] =
    KindlingsConfigReader.derived[ManyInst409.O139.type]
  implicit val iRdO140: KindlingsConfigReader[ManyInst409.O140.type] =
    KindlingsConfigReader.derived[ManyInst409.O140.type]
  implicit val iRdO141: KindlingsConfigReader[ManyInst409.O141.type] =
    KindlingsConfigReader.derived[ManyInst409.O141.type]
  implicit val iRdO142: KindlingsConfigReader[ManyInst409.O142.type] =
    KindlingsConfigReader.derived[ManyInst409.O142.type]
  implicit val iRdO143: KindlingsConfigReader[ManyInst409.O143.type] =
    KindlingsConfigReader.derived[ManyInst409.O143.type]
  implicit val iRdO144: KindlingsConfigReader[ManyInst409.O144.type] =
    KindlingsConfigReader.derived[ManyInst409.O144.type]
  implicit val iRdO145: KindlingsConfigReader[ManyInst409.O145.type] =
    KindlingsConfigReader.derived[ManyInst409.O145.type]
  implicit val iRdO146: KindlingsConfigReader[ManyInst409.O146.type] =
    KindlingsConfigReader.derived[ManyInst409.O146.type]
  implicit val iRdO147: KindlingsConfigReader[ManyInst409.O147.type] =
    KindlingsConfigReader.derived[ManyInst409.O147.type]
  implicit val iRdO148: KindlingsConfigReader[ManyInst409.O148.type] =
    KindlingsConfigReader.derived[ManyInst409.O148.type]
  implicit val iRdO149: KindlingsConfigReader[ManyInst409.O149.type] =
    KindlingsConfigReader.derived[ManyInst409.O149.type]
  implicit val iRdO150: KindlingsConfigReader[ManyInst409.O150.type] =
    KindlingsConfigReader.derived[ManyInst409.O150.type]
  implicit val iRdO151: KindlingsConfigReader[ManyInst409.O151.type] =
    KindlingsConfigReader.derived[ManyInst409.O151.type]
  implicit val iRdO152: KindlingsConfigReader[ManyInst409.O152.type] =
    KindlingsConfigReader.derived[ManyInst409.O152.type]
  implicit val iRdO153: KindlingsConfigReader[ManyInst409.O153.type] =
    KindlingsConfigReader.derived[ManyInst409.O153.type]
  implicit val iRdO154: KindlingsConfigReader[ManyInst409.O154.type] =
    KindlingsConfigReader.derived[ManyInst409.O154.type]
  implicit val iRdO155: KindlingsConfigReader[ManyInst409.O155.type] =
    KindlingsConfigReader.derived[ManyInst409.O155.type]
  implicit val iRdO156: KindlingsConfigReader[ManyInst409.O156.type] =
    KindlingsConfigReader.derived[ManyInst409.O156.type]
  implicit val iRdO157: KindlingsConfigReader[ManyInst409.O157.type] =
    KindlingsConfigReader.derived[ManyInst409.O157.type]
  implicit val iRdO158: KindlingsConfigReader[ManyInst409.O158.type] =
    KindlingsConfigReader.derived[ManyInst409.O158.type]
  implicit val iRdO159: KindlingsConfigReader[ManyInst409.O159.type] =
    KindlingsConfigReader.derived[ManyInst409.O159.type]
  implicit val iRdO160: KindlingsConfigReader[ManyInst409.O160.type] =
    KindlingsConfigReader.derived[ManyInst409.O160.type]
  implicit val iRdO161: KindlingsConfigReader[ManyInst409.O161.type] =
    KindlingsConfigReader.derived[ManyInst409.O161.type]
  implicit val iRdO162: KindlingsConfigReader[ManyInst409.O162.type] =
    KindlingsConfigReader.derived[ManyInst409.O162.type]
  implicit val iRdO163: KindlingsConfigReader[ManyInst409.O163.type] =
    KindlingsConfigReader.derived[ManyInst409.O163.type]
  implicit val iRdO164: KindlingsConfigReader[ManyInst409.O164.type] =
    KindlingsConfigReader.derived[ManyInst409.O164.type]
  implicit val iRdO165: KindlingsConfigReader[ManyInst409.O165.type] =
    KindlingsConfigReader.derived[ManyInst409.O165.type]
  implicit val iRdO166: KindlingsConfigReader[ManyInst409.O166.type] =
    KindlingsConfigReader.derived[ManyInst409.O166.type]
  implicit val iRdO167: KindlingsConfigReader[ManyInst409.O167.type] =
    KindlingsConfigReader.derived[ManyInst409.O167.type]
  implicit val iRdO168: KindlingsConfigReader[ManyInst409.O168.type] =
    KindlingsConfigReader.derived[ManyInst409.O168.type]
  implicit val iRdO169: KindlingsConfigReader[ManyInst409.O169.type] =
    KindlingsConfigReader.derived[ManyInst409.O169.type]
  implicit val iRdO170: KindlingsConfigReader[ManyInst409.O170.type] =
    KindlingsConfigReader.derived[ManyInst409.O170.type]
  implicit val iRdO171: KindlingsConfigReader[ManyInst409.O171.type] =
    KindlingsConfigReader.derived[ManyInst409.O171.type]
  implicit val iRdO172: KindlingsConfigReader[ManyInst409.O172.type] =
    KindlingsConfigReader.derived[ManyInst409.O172.type]
  implicit val iRdO173: KindlingsConfigReader[ManyInst409.O173.type] =
    KindlingsConfigReader.derived[ManyInst409.O173.type]
  implicit val iRdO174: KindlingsConfigReader[ManyInst409.O174.type] =
    KindlingsConfigReader.derived[ManyInst409.O174.type]
  implicit val iRdO175: KindlingsConfigReader[ManyInst409.O175.type] =
    KindlingsConfigReader.derived[ManyInst409.O175.type]
  implicit val iRdO176: KindlingsConfigReader[ManyInst409.O176.type] =
    KindlingsConfigReader.derived[ManyInst409.O176.type]
  implicit val iRdO177: KindlingsConfigReader[ManyInst409.O177.type] =
    KindlingsConfigReader.derived[ManyInst409.O177.type]
  implicit val iRdO178: KindlingsConfigReader[ManyInst409.O178.type] =
    KindlingsConfigReader.derived[ManyInst409.O178.type]
  implicit val iRdO179: KindlingsConfigReader[ManyInst409.O179.type] =
    KindlingsConfigReader.derived[ManyInst409.O179.type]
  implicit val iRdO180: KindlingsConfigReader[ManyInst409.O180.type] =
    KindlingsConfigReader.derived[ManyInst409.O180.type]
  implicit val iRdO181: KindlingsConfigReader[ManyInst409.O181.type] =
    KindlingsConfigReader.derived[ManyInst409.O181.type]
  implicit val iRdO182: KindlingsConfigReader[ManyInst409.O182.type] =
    KindlingsConfigReader.derived[ManyInst409.O182.type]
  implicit val iRdO183: KindlingsConfigReader[ManyInst409.O183.type] =
    KindlingsConfigReader.derived[ManyInst409.O183.type]
  implicit val iRdO184: KindlingsConfigReader[ManyInst409.O184.type] =
    KindlingsConfigReader.derived[ManyInst409.O184.type]
  implicit val iRdO185: KindlingsConfigReader[ManyInst409.O185.type] =
    KindlingsConfigReader.derived[ManyInst409.O185.type]
  implicit val iRdO186: KindlingsConfigReader[ManyInst409.O186.type] =
    KindlingsConfigReader.derived[ManyInst409.O186.type]
  implicit val iRdO187: KindlingsConfigReader[ManyInst409.O187.type] =
    KindlingsConfigReader.derived[ManyInst409.O187.type]
  implicit val iRdO188: KindlingsConfigReader[ManyInst409.O188.type] =
    KindlingsConfigReader.derived[ManyInst409.O188.type]
  implicit val iRdO189: KindlingsConfigReader[ManyInst409.O189.type] =
    KindlingsConfigReader.derived[ManyInst409.O189.type]
  implicit val iRdO190: KindlingsConfigReader[ManyInst409.O190.type] =
    KindlingsConfigReader.derived[ManyInst409.O190.type]
  implicit val iRdO191: KindlingsConfigReader[ManyInst409.O191.type] =
    KindlingsConfigReader.derived[ManyInst409.O191.type]
  implicit val iRdO192: KindlingsConfigReader[ManyInst409.O192.type] =
    KindlingsConfigReader.derived[ManyInst409.O192.type]
  implicit val iRdO193: KindlingsConfigReader[ManyInst409.O193.type] =
    KindlingsConfigReader.derived[ManyInst409.O193.type]
  implicit val iRdO194: KindlingsConfigReader[ManyInst409.O194.type] =
    KindlingsConfigReader.derived[ManyInst409.O194.type]
  implicit val iRdO195: KindlingsConfigReader[ManyInst409.O195.type] =
    KindlingsConfigReader.derived[ManyInst409.O195.type]
  implicit val iRdO196: KindlingsConfigReader[ManyInst409.O196.type] =
    KindlingsConfigReader.derived[ManyInst409.O196.type]
  implicit val iRdO197: KindlingsConfigReader[ManyInst409.O197.type] =
    KindlingsConfigReader.derived[ManyInst409.O197.type]
  implicit val iRdO198: KindlingsConfigReader[ManyInst409.O198.type] =
    KindlingsConfigReader.derived[ManyInst409.O198.type]
  implicit val iRdO199: KindlingsConfigReader[ManyInst409.O199.type] =
    KindlingsConfigReader.derived[ManyInst409.O199.type]
  implicit val iRdO200: KindlingsConfigReader[ManyInst409.O200.type] =
    KindlingsConfigReader.derived[ManyInst409.O200.type]
  implicit val iRdO201: KindlingsConfigReader[ManyInst409.O201.type] =
    KindlingsConfigReader.derived[ManyInst409.O201.type]
  implicit val iRdO202: KindlingsConfigReader[ManyInst409.O202.type] =
    KindlingsConfigReader.derived[ManyInst409.O202.type]
  implicit val iRdO203: KindlingsConfigReader[ManyInst409.O203.type] =
    KindlingsConfigReader.derived[ManyInst409.O203.type]
  implicit val iRdO204: KindlingsConfigReader[ManyInst409.O204.type] =
    KindlingsConfigReader.derived[ManyInst409.O204.type]
  implicit val iRdO205: KindlingsConfigReader[ManyInst409.O205.type] =
    KindlingsConfigReader.derived[ManyInst409.O205.type]
  implicit val iRdO206: KindlingsConfigReader[ManyInst409.O206.type] =
    KindlingsConfigReader.derived[ManyInst409.O206.type]
  implicit val iRdO207: KindlingsConfigReader[ManyInst409.O207.type] =
    KindlingsConfigReader.derived[ManyInst409.O207.type]
  implicit val iRdO208: KindlingsConfigReader[ManyInst409.O208.type] =
    KindlingsConfigReader.derived[ManyInst409.O208.type]
  implicit val iRdO209: KindlingsConfigReader[ManyInst409.O209.type] =
    KindlingsConfigReader.derived[ManyInst409.O209.type]
  implicit val iRdO210: KindlingsConfigReader[ManyInst409.O210.type] =
    KindlingsConfigReader.derived[ManyInst409.O210.type]
  implicit val iRdO211: KindlingsConfigReader[ManyInst409.O211.type] =
    KindlingsConfigReader.derived[ManyInst409.O211.type]
  implicit val iRdO212: KindlingsConfigReader[ManyInst409.O212.type] =
    KindlingsConfigReader.derived[ManyInst409.O212.type]
  implicit val iRdO213: KindlingsConfigReader[ManyInst409.O213.type] =
    KindlingsConfigReader.derived[ManyInst409.O213.type]
  implicit val iRdO214: KindlingsConfigReader[ManyInst409.O214.type] =
    KindlingsConfigReader.derived[ManyInst409.O214.type]
  implicit val iRdO215: KindlingsConfigReader[ManyInst409.O215.type] =
    KindlingsConfigReader.derived[ManyInst409.O215.type]
  implicit val iRdO216: KindlingsConfigReader[ManyInst409.O216.type] =
    KindlingsConfigReader.derived[ManyInst409.O216.type]
  implicit val iRdO217: KindlingsConfigReader[ManyInst409.O217.type] =
    KindlingsConfigReader.derived[ManyInst409.O217.type]
  implicit val iRdO218: KindlingsConfigReader[ManyInst409.O218.type] =
    KindlingsConfigReader.derived[ManyInst409.O218.type]
  implicit val iRdO219: KindlingsConfigReader[ManyInst409.O219.type] =
    KindlingsConfigReader.derived[ManyInst409.O219.type]
  implicit val iRdO220: KindlingsConfigReader[ManyInst409.O220.type] =
    KindlingsConfigReader.derived[ManyInst409.O220.type]
  implicit val iRdO221: KindlingsConfigReader[ManyInst409.O221.type] =
    KindlingsConfigReader.derived[ManyInst409.O221.type]
  implicit val iRdO222: KindlingsConfigReader[ManyInst409.O222.type] =
    KindlingsConfigReader.derived[ManyInst409.O222.type]
  implicit val iRdO223: KindlingsConfigReader[ManyInst409.O223.type] =
    KindlingsConfigReader.derived[ManyInst409.O223.type]
  implicit val iRdO224: KindlingsConfigReader[ManyInst409.O224.type] =
    KindlingsConfigReader.derived[ManyInst409.O224.type]
  implicit val iRdO225: KindlingsConfigReader[ManyInst409.O225.type] =
    KindlingsConfigReader.derived[ManyInst409.O225.type]
  implicit val iRdO226: KindlingsConfigReader[ManyInst409.O226.type] =
    KindlingsConfigReader.derived[ManyInst409.O226.type]
  implicit val iRdO227: KindlingsConfigReader[ManyInst409.O227.type] =
    KindlingsConfigReader.derived[ManyInst409.O227.type]
  implicit val iRdO228: KindlingsConfigReader[ManyInst409.O228.type] =
    KindlingsConfigReader.derived[ManyInst409.O228.type]
  implicit val iRdO229: KindlingsConfigReader[ManyInst409.O229.type] =
    KindlingsConfigReader.derived[ManyInst409.O229.type]
  implicit val iRdO230: KindlingsConfigReader[ManyInst409.O230.type] =
    KindlingsConfigReader.derived[ManyInst409.O230.type]
  implicit val iRdO231: KindlingsConfigReader[ManyInst409.O231.type] =
    KindlingsConfigReader.derived[ManyInst409.O231.type]
  implicit val iRdO232: KindlingsConfigReader[ManyInst409.O232.type] =
    KindlingsConfigReader.derived[ManyInst409.O232.type]
  implicit val iRdO233: KindlingsConfigReader[ManyInst409.O233.type] =
    KindlingsConfigReader.derived[ManyInst409.O233.type]
  implicit val iRdO234: KindlingsConfigReader[ManyInst409.O234.type] =
    KindlingsConfigReader.derived[ManyInst409.O234.type]
  implicit val iRdO235: KindlingsConfigReader[ManyInst409.O235.type] =
    KindlingsConfigReader.derived[ManyInst409.O235.type]
  implicit val iRdO236: KindlingsConfigReader[ManyInst409.O236.type] =
    KindlingsConfigReader.derived[ManyInst409.O236.type]
  implicit val iRdO237: KindlingsConfigReader[ManyInst409.O237.type] =
    KindlingsConfigReader.derived[ManyInst409.O237.type]
  implicit val iRdO238: KindlingsConfigReader[ManyInst409.O238.type] =
    KindlingsConfigReader.derived[ManyInst409.O238.type]
  implicit val iRdO239: KindlingsConfigReader[ManyInst409.O239.type] =
    KindlingsConfigReader.derived[ManyInst409.O239.type]
  implicit val iRdO240: KindlingsConfigReader[ManyInst409.O240.type] =
    KindlingsConfigReader.derived[ManyInst409.O240.type]
  implicit val iRdO241: KindlingsConfigReader[ManyInst409.O241.type] =
    KindlingsConfigReader.derived[ManyInst409.O241.type]
  implicit val iRdO242: KindlingsConfigReader[ManyInst409.O242.type] =
    KindlingsConfigReader.derived[ManyInst409.O242.type]
  implicit val iRdO243: KindlingsConfigReader[ManyInst409.O243.type] =
    KindlingsConfigReader.derived[ManyInst409.O243.type]
  implicit val iRdO244: KindlingsConfigReader[ManyInst409.O244.type] =
    KindlingsConfigReader.derived[ManyInst409.O244.type]
  implicit val iRdO245: KindlingsConfigReader[ManyInst409.O245.type] =
    KindlingsConfigReader.derived[ManyInst409.O245.type]
  implicit val iRdO246: KindlingsConfigReader[ManyInst409.O246.type] =
    KindlingsConfigReader.derived[ManyInst409.O246.type]
  implicit val iRdO247: KindlingsConfigReader[ManyInst409.O247.type] =
    KindlingsConfigReader.derived[ManyInst409.O247.type]
  implicit val iRdO248: KindlingsConfigReader[ManyInst409.O248.type] =
    KindlingsConfigReader.derived[ManyInst409.O248.type]
  implicit val iRdO249: KindlingsConfigReader[ManyInst409.O249.type] =
    KindlingsConfigReader.derived[ManyInst409.O249.type]
  implicit val iRdO250: KindlingsConfigReader[ManyInst409.O250.type] =
    KindlingsConfigReader.derived[ManyInst409.O250.type]
  implicit val iRdO251: KindlingsConfigReader[ManyInst409.O251.type] =
    KindlingsConfigReader.derived[ManyInst409.O251.type]
  implicit val iRdO252: KindlingsConfigReader[ManyInst409.O252.type] =
    KindlingsConfigReader.derived[ManyInst409.O252.type]
  implicit val iRdO253: KindlingsConfigReader[ManyInst409.O253.type] =
    KindlingsConfigReader.derived[ManyInst409.O253.type]
  implicit val iRdO254: KindlingsConfigReader[ManyInst409.O254.type] =
    KindlingsConfigReader.derived[ManyInst409.O254.type]
  implicit val iRdO255: KindlingsConfigReader[ManyInst409.O255.type] =
    KindlingsConfigReader.derived[ManyInst409.O255.type]
  implicit val iRdO256: KindlingsConfigReader[ManyInst409.O256.type] =
    KindlingsConfigReader.derived[ManyInst409.O256.type]
  implicit val iRdO257: KindlingsConfigReader[ManyInst409.O257.type] =
    KindlingsConfigReader.derived[ManyInst409.O257.type]
  implicit val iRdO258: KindlingsConfigReader[ManyInst409.O258.type] =
    KindlingsConfigReader.derived[ManyInst409.O258.type]
  implicit val iRdO259: KindlingsConfigReader[ManyInst409.O259.type] =
    KindlingsConfigReader.derived[ManyInst409.O259.type]
}
