package hearth.kindlings.yamlderivation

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
  implicit val iEncK1: KindlingsYamlEncoder[ManyInst409.K1] = KindlingsYamlEncoder.derived[ManyInst409.K1]
  implicit val iEncO1: KindlingsYamlEncoder[ManyInst409.O1.type] = KindlingsYamlEncoder.derived[ManyInst409.O1.type]
  implicit val iEncO2: KindlingsYamlEncoder[ManyInst409.O2.type] = KindlingsYamlEncoder.derived[ManyInst409.O2.type]
  implicit val iEncO3: KindlingsYamlEncoder[ManyInst409.O3.type] = KindlingsYamlEncoder.derived[ManyInst409.O3.type]
  implicit val iEncO4: KindlingsYamlEncoder[ManyInst409.O4.type] = KindlingsYamlEncoder.derived[ManyInst409.O4.type]
  implicit val iEncO5: KindlingsYamlEncoder[ManyInst409.O5.type] = KindlingsYamlEncoder.derived[ManyInst409.O5.type]
  implicit val iEncO6: KindlingsYamlEncoder[ManyInst409.O6.type] = KindlingsYamlEncoder.derived[ManyInst409.O6.type]
  implicit val iEncO7: KindlingsYamlEncoder[ManyInst409.O7.type] = KindlingsYamlEncoder.derived[ManyInst409.O7.type]
  implicit val iEncO8: KindlingsYamlEncoder[ManyInst409.O8.type] = KindlingsYamlEncoder.derived[ManyInst409.O8.type]
  implicit val iEncO9: KindlingsYamlEncoder[ManyInst409.O9.type] = KindlingsYamlEncoder.derived[ManyInst409.O9.type]
  implicit val iEncO10: KindlingsYamlEncoder[ManyInst409.O10.type] = KindlingsYamlEncoder.derived[ManyInst409.O10.type]
  implicit val iEncO11: KindlingsYamlEncoder[ManyInst409.O11.type] = KindlingsYamlEncoder.derived[ManyInst409.O11.type]
  implicit val iEncO12: KindlingsYamlEncoder[ManyInst409.O12.type] = KindlingsYamlEncoder.derived[ManyInst409.O12.type]
  implicit val iEncO13: KindlingsYamlEncoder[ManyInst409.O13.type] = KindlingsYamlEncoder.derived[ManyInst409.O13.type]
  implicit val iEncO14: KindlingsYamlEncoder[ManyInst409.O14.type] = KindlingsYamlEncoder.derived[ManyInst409.O14.type]
  implicit val iEncO15: KindlingsYamlEncoder[ManyInst409.O15.type] = KindlingsYamlEncoder.derived[ManyInst409.O15.type]
  implicit val iEncO16: KindlingsYamlEncoder[ManyInst409.O16.type] = KindlingsYamlEncoder.derived[ManyInst409.O16.type]
  implicit val iEncO17: KindlingsYamlEncoder[ManyInst409.O17.type] = KindlingsYamlEncoder.derived[ManyInst409.O17.type]
  implicit val iEncO18: KindlingsYamlEncoder[ManyInst409.O18.type] = KindlingsYamlEncoder.derived[ManyInst409.O18.type]
  implicit val iEncO19: KindlingsYamlEncoder[ManyInst409.O19.type] = KindlingsYamlEncoder.derived[ManyInst409.O19.type]
  implicit val iEncO20: KindlingsYamlEncoder[ManyInst409.O20.type] = KindlingsYamlEncoder.derived[ManyInst409.O20.type]
  implicit val iEncO21: KindlingsYamlEncoder[ManyInst409.O21.type] = KindlingsYamlEncoder.derived[ManyInst409.O21.type]
  implicit val iEncO22: KindlingsYamlEncoder[ManyInst409.O22.type] = KindlingsYamlEncoder.derived[ManyInst409.O22.type]
  implicit val iEncO23: KindlingsYamlEncoder[ManyInst409.O23.type] = KindlingsYamlEncoder.derived[ManyInst409.O23.type]
  implicit val iEncO24: KindlingsYamlEncoder[ManyInst409.O24.type] = KindlingsYamlEncoder.derived[ManyInst409.O24.type]
  implicit val iEncO25: KindlingsYamlEncoder[ManyInst409.O25.type] = KindlingsYamlEncoder.derived[ManyInst409.O25.type]
  implicit val iEncO26: KindlingsYamlEncoder[ManyInst409.O26.type] = KindlingsYamlEncoder.derived[ManyInst409.O26.type]
  implicit val iEncO27: KindlingsYamlEncoder[ManyInst409.O27.type] = KindlingsYamlEncoder.derived[ManyInst409.O27.type]
  implicit val iEncO28: KindlingsYamlEncoder[ManyInst409.O28.type] = KindlingsYamlEncoder.derived[ManyInst409.O28.type]
  implicit val iEncO29: KindlingsYamlEncoder[ManyInst409.O29.type] = KindlingsYamlEncoder.derived[ManyInst409.O29.type]
  implicit val iEncO30: KindlingsYamlEncoder[ManyInst409.O30.type] = KindlingsYamlEncoder.derived[ManyInst409.O30.type]
  implicit val iEncO31: KindlingsYamlEncoder[ManyInst409.O31.type] = KindlingsYamlEncoder.derived[ManyInst409.O31.type]
  implicit val iEncO32: KindlingsYamlEncoder[ManyInst409.O32.type] = KindlingsYamlEncoder.derived[ManyInst409.O32.type]
  implicit val iEncO33: KindlingsYamlEncoder[ManyInst409.O33.type] = KindlingsYamlEncoder.derived[ManyInst409.O33.type]
  implicit val iEncO34: KindlingsYamlEncoder[ManyInst409.O34.type] = KindlingsYamlEncoder.derived[ManyInst409.O34.type]
  implicit val iEncO35: KindlingsYamlEncoder[ManyInst409.O35.type] = KindlingsYamlEncoder.derived[ManyInst409.O35.type]
  implicit val iEncO36: KindlingsYamlEncoder[ManyInst409.O36.type] = KindlingsYamlEncoder.derived[ManyInst409.O36.type]
  implicit val iEncO37: KindlingsYamlEncoder[ManyInst409.O37.type] = KindlingsYamlEncoder.derived[ManyInst409.O37.type]
  implicit val iEncO38: KindlingsYamlEncoder[ManyInst409.O38.type] = KindlingsYamlEncoder.derived[ManyInst409.O38.type]
  implicit val iEncO39: KindlingsYamlEncoder[ManyInst409.O39.type] = KindlingsYamlEncoder.derived[ManyInst409.O39.type]
  implicit val iEncO40: KindlingsYamlEncoder[ManyInst409.O40.type] = KindlingsYamlEncoder.derived[ManyInst409.O40.type]
  implicit val iEncO41: KindlingsYamlEncoder[ManyInst409.O41.type] = KindlingsYamlEncoder.derived[ManyInst409.O41.type]
  implicit val iEncO42: KindlingsYamlEncoder[ManyInst409.O42.type] = KindlingsYamlEncoder.derived[ManyInst409.O42.type]
  implicit val iEncO43: KindlingsYamlEncoder[ManyInst409.O43.type] = KindlingsYamlEncoder.derived[ManyInst409.O43.type]
  implicit val iEncO44: KindlingsYamlEncoder[ManyInst409.O44.type] = KindlingsYamlEncoder.derived[ManyInst409.O44.type]
  implicit val iEncO45: KindlingsYamlEncoder[ManyInst409.O45.type] = KindlingsYamlEncoder.derived[ManyInst409.O45.type]
  implicit val iEncO46: KindlingsYamlEncoder[ManyInst409.O46.type] = KindlingsYamlEncoder.derived[ManyInst409.O46.type]
  implicit val iEncO47: KindlingsYamlEncoder[ManyInst409.O47.type] = KindlingsYamlEncoder.derived[ManyInst409.O47.type]
  implicit val iEncO48: KindlingsYamlEncoder[ManyInst409.O48.type] = KindlingsYamlEncoder.derived[ManyInst409.O48.type]
  implicit val iEncO49: KindlingsYamlEncoder[ManyInst409.O49.type] = KindlingsYamlEncoder.derived[ManyInst409.O49.type]
  implicit val iEncO50: KindlingsYamlEncoder[ManyInst409.O50.type] = KindlingsYamlEncoder.derived[ManyInst409.O50.type]
  implicit val iEncO51: KindlingsYamlEncoder[ManyInst409.O51.type] = KindlingsYamlEncoder.derived[ManyInst409.O51.type]
  implicit val iEncO52: KindlingsYamlEncoder[ManyInst409.O52.type] = KindlingsYamlEncoder.derived[ManyInst409.O52.type]
  implicit val iEncO53: KindlingsYamlEncoder[ManyInst409.O53.type] = KindlingsYamlEncoder.derived[ManyInst409.O53.type]
  implicit val iEncO54: KindlingsYamlEncoder[ManyInst409.O54.type] = KindlingsYamlEncoder.derived[ManyInst409.O54.type]
  implicit val iEncO55: KindlingsYamlEncoder[ManyInst409.O55.type] = KindlingsYamlEncoder.derived[ManyInst409.O55.type]
  implicit val iEncO56: KindlingsYamlEncoder[ManyInst409.O56.type] = KindlingsYamlEncoder.derived[ManyInst409.O56.type]
  implicit val iEncO57: KindlingsYamlEncoder[ManyInst409.O57.type] = KindlingsYamlEncoder.derived[ManyInst409.O57.type]
  implicit val iEncO58: KindlingsYamlEncoder[ManyInst409.O58.type] = KindlingsYamlEncoder.derived[ManyInst409.O58.type]
  implicit val iEncO59: KindlingsYamlEncoder[ManyInst409.O59.type] = KindlingsYamlEncoder.derived[ManyInst409.O59.type]
  implicit val iEncO60: KindlingsYamlEncoder[ManyInst409.O60.type] = KindlingsYamlEncoder.derived[ManyInst409.O60.type]
  implicit val iEncO61: KindlingsYamlEncoder[ManyInst409.O61.type] = KindlingsYamlEncoder.derived[ManyInst409.O61.type]
  implicit val iEncO62: KindlingsYamlEncoder[ManyInst409.O62.type] = KindlingsYamlEncoder.derived[ManyInst409.O62.type]
  implicit val iEncO63: KindlingsYamlEncoder[ManyInst409.O63.type] = KindlingsYamlEncoder.derived[ManyInst409.O63.type]
  implicit val iEncO64: KindlingsYamlEncoder[ManyInst409.O64.type] = KindlingsYamlEncoder.derived[ManyInst409.O64.type]
  implicit val iEncO65: KindlingsYamlEncoder[ManyInst409.O65.type] = KindlingsYamlEncoder.derived[ManyInst409.O65.type]
  implicit val iEncO66: KindlingsYamlEncoder[ManyInst409.O66.type] = KindlingsYamlEncoder.derived[ManyInst409.O66.type]
  implicit val iEncO67: KindlingsYamlEncoder[ManyInst409.O67.type] = KindlingsYamlEncoder.derived[ManyInst409.O67.type]
  implicit val iEncO68: KindlingsYamlEncoder[ManyInst409.O68.type] = KindlingsYamlEncoder.derived[ManyInst409.O68.type]
  implicit val iEncO69: KindlingsYamlEncoder[ManyInst409.O69.type] = KindlingsYamlEncoder.derived[ManyInst409.O69.type]
  implicit val iEncO70: KindlingsYamlEncoder[ManyInst409.O70.type] = KindlingsYamlEncoder.derived[ManyInst409.O70.type]
  implicit val iEncO71: KindlingsYamlEncoder[ManyInst409.O71.type] = KindlingsYamlEncoder.derived[ManyInst409.O71.type]
  implicit val iEncO72: KindlingsYamlEncoder[ManyInst409.O72.type] = KindlingsYamlEncoder.derived[ManyInst409.O72.type]
  implicit val iEncO73: KindlingsYamlEncoder[ManyInst409.O73.type] = KindlingsYamlEncoder.derived[ManyInst409.O73.type]
  implicit val iEncO74: KindlingsYamlEncoder[ManyInst409.O74.type] = KindlingsYamlEncoder.derived[ManyInst409.O74.type]
  implicit val iEncO75: KindlingsYamlEncoder[ManyInst409.O75.type] = KindlingsYamlEncoder.derived[ManyInst409.O75.type]
  implicit val iEncO76: KindlingsYamlEncoder[ManyInst409.O76.type] = KindlingsYamlEncoder.derived[ManyInst409.O76.type]
  implicit val iEncO77: KindlingsYamlEncoder[ManyInst409.O77.type] = KindlingsYamlEncoder.derived[ManyInst409.O77.type]
  implicit val iEncO78: KindlingsYamlEncoder[ManyInst409.O78.type] = KindlingsYamlEncoder.derived[ManyInst409.O78.type]
  implicit val iEncO79: KindlingsYamlEncoder[ManyInst409.O79.type] = KindlingsYamlEncoder.derived[ManyInst409.O79.type]
  implicit val iEncO80: KindlingsYamlEncoder[ManyInst409.O80.type] = KindlingsYamlEncoder.derived[ManyInst409.O80.type]
  implicit val iEncO81: KindlingsYamlEncoder[ManyInst409.O81.type] = KindlingsYamlEncoder.derived[ManyInst409.O81.type]
  implicit val iEncO82: KindlingsYamlEncoder[ManyInst409.O82.type] = KindlingsYamlEncoder.derived[ManyInst409.O82.type]
  implicit val iEncO83: KindlingsYamlEncoder[ManyInst409.O83.type] = KindlingsYamlEncoder.derived[ManyInst409.O83.type]
  implicit val iEncO84: KindlingsYamlEncoder[ManyInst409.O84.type] = KindlingsYamlEncoder.derived[ManyInst409.O84.type]
  implicit val iEncO85: KindlingsYamlEncoder[ManyInst409.O85.type] = KindlingsYamlEncoder.derived[ManyInst409.O85.type]
  implicit val iEncO86: KindlingsYamlEncoder[ManyInst409.O86.type] = KindlingsYamlEncoder.derived[ManyInst409.O86.type]
  implicit val iEncO87: KindlingsYamlEncoder[ManyInst409.O87.type] = KindlingsYamlEncoder.derived[ManyInst409.O87.type]
  implicit val iEncO88: KindlingsYamlEncoder[ManyInst409.O88.type] = KindlingsYamlEncoder.derived[ManyInst409.O88.type]
  implicit val iEncO89: KindlingsYamlEncoder[ManyInst409.O89.type] = KindlingsYamlEncoder.derived[ManyInst409.O89.type]
  implicit val iEncO90: KindlingsYamlEncoder[ManyInst409.O90.type] = KindlingsYamlEncoder.derived[ManyInst409.O90.type]
  implicit val iEncO91: KindlingsYamlEncoder[ManyInst409.O91.type] = KindlingsYamlEncoder.derived[ManyInst409.O91.type]
  implicit val iEncO92: KindlingsYamlEncoder[ManyInst409.O92.type] = KindlingsYamlEncoder.derived[ManyInst409.O92.type]
  implicit val iEncO93: KindlingsYamlEncoder[ManyInst409.O93.type] = KindlingsYamlEncoder.derived[ManyInst409.O93.type]
  implicit val iEncO94: KindlingsYamlEncoder[ManyInst409.O94.type] = KindlingsYamlEncoder.derived[ManyInst409.O94.type]
  implicit val iEncO95: KindlingsYamlEncoder[ManyInst409.O95.type] = KindlingsYamlEncoder.derived[ManyInst409.O95.type]
  implicit val iEncO96: KindlingsYamlEncoder[ManyInst409.O96.type] = KindlingsYamlEncoder.derived[ManyInst409.O96.type]
  implicit val iEncO97: KindlingsYamlEncoder[ManyInst409.O97.type] = KindlingsYamlEncoder.derived[ManyInst409.O97.type]
  implicit val iEncO98: KindlingsYamlEncoder[ManyInst409.O98.type] = KindlingsYamlEncoder.derived[ManyInst409.O98.type]
  implicit val iEncO99: KindlingsYamlEncoder[ManyInst409.O99.type] = KindlingsYamlEncoder.derived[ManyInst409.O99.type]
  implicit val iEncO100: KindlingsYamlEncoder[ManyInst409.O100.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O100.type]
  implicit val iEncO101: KindlingsYamlEncoder[ManyInst409.O101.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O101.type]
  implicit val iEncO102: KindlingsYamlEncoder[ManyInst409.O102.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O102.type]
  implicit val iEncO103: KindlingsYamlEncoder[ManyInst409.O103.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O103.type]
  implicit val iEncO104: KindlingsYamlEncoder[ManyInst409.O104.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O104.type]
  implicit val iEncO105: KindlingsYamlEncoder[ManyInst409.O105.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O105.type]
  implicit val iEncO106: KindlingsYamlEncoder[ManyInst409.O106.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O106.type]
  implicit val iEncO107: KindlingsYamlEncoder[ManyInst409.O107.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O107.type]
  implicit val iEncO108: KindlingsYamlEncoder[ManyInst409.O108.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O108.type]
  implicit val iEncO109: KindlingsYamlEncoder[ManyInst409.O109.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O109.type]
  implicit val iEncO110: KindlingsYamlEncoder[ManyInst409.O110.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O110.type]
  implicit val iEncO111: KindlingsYamlEncoder[ManyInst409.O111.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O111.type]
  implicit val iEncO112: KindlingsYamlEncoder[ManyInst409.O112.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O112.type]
  implicit val iEncO113: KindlingsYamlEncoder[ManyInst409.O113.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O113.type]
  implicit val iEncO114: KindlingsYamlEncoder[ManyInst409.O114.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O114.type]
  implicit val iEncO115: KindlingsYamlEncoder[ManyInst409.O115.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O115.type]
  implicit val iEncO116: KindlingsYamlEncoder[ManyInst409.O116.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O116.type]
  implicit val iEncO117: KindlingsYamlEncoder[ManyInst409.O117.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O117.type]
  implicit val iEncO118: KindlingsYamlEncoder[ManyInst409.O118.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O118.type]
  implicit val iEncO119: KindlingsYamlEncoder[ManyInst409.O119.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O119.type]
  implicit val iEncO120: KindlingsYamlEncoder[ManyInst409.O120.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O120.type]
  implicit val iEncO121: KindlingsYamlEncoder[ManyInst409.O121.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O121.type]
  implicit val iEncO122: KindlingsYamlEncoder[ManyInst409.O122.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O122.type]
  implicit val iEncO123: KindlingsYamlEncoder[ManyInst409.O123.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O123.type]
  implicit val iEncO124: KindlingsYamlEncoder[ManyInst409.O124.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O124.type]
  implicit val iEncO125: KindlingsYamlEncoder[ManyInst409.O125.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O125.type]
  implicit val iEncO126: KindlingsYamlEncoder[ManyInst409.O126.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O126.type]
  implicit val iEncO127: KindlingsYamlEncoder[ManyInst409.O127.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O127.type]
  implicit val iEncO128: KindlingsYamlEncoder[ManyInst409.O128.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O128.type]
  implicit val iEncO129: KindlingsYamlEncoder[ManyInst409.O129.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O129.type]
  implicit val iEncO130: KindlingsYamlEncoder[ManyInst409.O130.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O130.type]
  implicit val iEncO131: KindlingsYamlEncoder[ManyInst409.O131.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O131.type]
  implicit val iEncO132: KindlingsYamlEncoder[ManyInst409.O132.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O132.type]
  implicit val iEncO133: KindlingsYamlEncoder[ManyInst409.O133.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O133.type]
  implicit val iEncO134: KindlingsYamlEncoder[ManyInst409.O134.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O134.type]
  implicit val iEncO135: KindlingsYamlEncoder[ManyInst409.O135.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O135.type]
  implicit val iEncO136: KindlingsYamlEncoder[ManyInst409.O136.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O136.type]
  implicit val iEncO137: KindlingsYamlEncoder[ManyInst409.O137.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O137.type]
  implicit val iEncO138: KindlingsYamlEncoder[ManyInst409.O138.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O138.type]
  implicit val iEncO139: KindlingsYamlEncoder[ManyInst409.O139.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O139.type]
  implicit val iEncO140: KindlingsYamlEncoder[ManyInst409.O140.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O140.type]
  implicit val iEncO141: KindlingsYamlEncoder[ManyInst409.O141.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O141.type]
  implicit val iEncO142: KindlingsYamlEncoder[ManyInst409.O142.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O142.type]
  implicit val iEncO143: KindlingsYamlEncoder[ManyInst409.O143.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O143.type]
  implicit val iEncO144: KindlingsYamlEncoder[ManyInst409.O144.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O144.type]
  implicit val iEncO145: KindlingsYamlEncoder[ManyInst409.O145.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O145.type]
  implicit val iEncO146: KindlingsYamlEncoder[ManyInst409.O146.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O146.type]
  implicit val iEncO147: KindlingsYamlEncoder[ManyInst409.O147.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O147.type]
  implicit val iEncO148: KindlingsYamlEncoder[ManyInst409.O148.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O148.type]
  implicit val iEncO149: KindlingsYamlEncoder[ManyInst409.O149.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O149.type]
  implicit val iEncO150: KindlingsYamlEncoder[ManyInst409.O150.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O150.type]
  implicit val iEncO151: KindlingsYamlEncoder[ManyInst409.O151.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O151.type]
  implicit val iEncO152: KindlingsYamlEncoder[ManyInst409.O152.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O152.type]
  implicit val iEncO153: KindlingsYamlEncoder[ManyInst409.O153.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O153.type]
  implicit val iEncO154: KindlingsYamlEncoder[ManyInst409.O154.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O154.type]
  implicit val iEncO155: KindlingsYamlEncoder[ManyInst409.O155.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O155.type]
  implicit val iEncO156: KindlingsYamlEncoder[ManyInst409.O156.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O156.type]
  implicit val iEncO157: KindlingsYamlEncoder[ManyInst409.O157.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O157.type]
  implicit val iEncO158: KindlingsYamlEncoder[ManyInst409.O158.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O158.type]
  implicit val iEncO159: KindlingsYamlEncoder[ManyInst409.O159.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O159.type]
  implicit val iEncO160: KindlingsYamlEncoder[ManyInst409.O160.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O160.type]
  implicit val iEncO161: KindlingsYamlEncoder[ManyInst409.O161.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O161.type]
  implicit val iEncO162: KindlingsYamlEncoder[ManyInst409.O162.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O162.type]
  implicit val iEncO163: KindlingsYamlEncoder[ManyInst409.O163.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O163.type]
  implicit val iEncO164: KindlingsYamlEncoder[ManyInst409.O164.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O164.type]
  implicit val iEncO165: KindlingsYamlEncoder[ManyInst409.O165.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O165.type]
  implicit val iEncO166: KindlingsYamlEncoder[ManyInst409.O166.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O166.type]
  implicit val iEncO167: KindlingsYamlEncoder[ManyInst409.O167.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O167.type]
  implicit val iEncO168: KindlingsYamlEncoder[ManyInst409.O168.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O168.type]
  implicit val iEncO169: KindlingsYamlEncoder[ManyInst409.O169.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O169.type]
  implicit val iEncO170: KindlingsYamlEncoder[ManyInst409.O170.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O170.type]
  implicit val iEncO171: KindlingsYamlEncoder[ManyInst409.O171.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O171.type]
  implicit val iEncO172: KindlingsYamlEncoder[ManyInst409.O172.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O172.type]
  implicit val iEncO173: KindlingsYamlEncoder[ManyInst409.O173.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O173.type]
  implicit val iEncO174: KindlingsYamlEncoder[ManyInst409.O174.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O174.type]
  implicit val iEncO175: KindlingsYamlEncoder[ManyInst409.O175.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O175.type]
  implicit val iEncO176: KindlingsYamlEncoder[ManyInst409.O176.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O176.type]
  implicit val iEncO177: KindlingsYamlEncoder[ManyInst409.O177.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O177.type]
  implicit val iEncO178: KindlingsYamlEncoder[ManyInst409.O178.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O178.type]
  implicit val iEncO179: KindlingsYamlEncoder[ManyInst409.O179.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O179.type]
  implicit val iEncO180: KindlingsYamlEncoder[ManyInst409.O180.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O180.type]
  implicit val iEncO181: KindlingsYamlEncoder[ManyInst409.O181.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O181.type]
  implicit val iEncO182: KindlingsYamlEncoder[ManyInst409.O182.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O182.type]
  implicit val iEncO183: KindlingsYamlEncoder[ManyInst409.O183.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O183.type]
  implicit val iEncO184: KindlingsYamlEncoder[ManyInst409.O184.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O184.type]
  implicit val iEncO185: KindlingsYamlEncoder[ManyInst409.O185.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O185.type]
  implicit val iEncO186: KindlingsYamlEncoder[ManyInst409.O186.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O186.type]
  implicit val iEncO187: KindlingsYamlEncoder[ManyInst409.O187.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O187.type]
  implicit val iEncO188: KindlingsYamlEncoder[ManyInst409.O188.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O188.type]
  implicit val iEncO189: KindlingsYamlEncoder[ManyInst409.O189.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O189.type]
  implicit val iEncO190: KindlingsYamlEncoder[ManyInst409.O190.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O190.type]
  implicit val iEncO191: KindlingsYamlEncoder[ManyInst409.O191.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O191.type]
  implicit val iEncO192: KindlingsYamlEncoder[ManyInst409.O192.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O192.type]
  implicit val iEncO193: KindlingsYamlEncoder[ManyInst409.O193.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O193.type]
  implicit val iEncO194: KindlingsYamlEncoder[ManyInst409.O194.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O194.type]
  implicit val iEncO195: KindlingsYamlEncoder[ManyInst409.O195.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O195.type]
  implicit val iEncO196: KindlingsYamlEncoder[ManyInst409.O196.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O196.type]
  implicit val iEncO197: KindlingsYamlEncoder[ManyInst409.O197.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O197.type]
  implicit val iEncO198: KindlingsYamlEncoder[ManyInst409.O198.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O198.type]
  implicit val iEncO199: KindlingsYamlEncoder[ManyInst409.O199.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O199.type]
  implicit val iEncO200: KindlingsYamlEncoder[ManyInst409.O200.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O200.type]
  implicit val iEncO201: KindlingsYamlEncoder[ManyInst409.O201.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O201.type]
  implicit val iEncO202: KindlingsYamlEncoder[ManyInst409.O202.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O202.type]
  implicit val iEncO203: KindlingsYamlEncoder[ManyInst409.O203.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O203.type]
  implicit val iEncO204: KindlingsYamlEncoder[ManyInst409.O204.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O204.type]
  implicit val iEncO205: KindlingsYamlEncoder[ManyInst409.O205.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O205.type]
  implicit val iEncO206: KindlingsYamlEncoder[ManyInst409.O206.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O206.type]
  implicit val iEncO207: KindlingsYamlEncoder[ManyInst409.O207.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O207.type]
  implicit val iEncO208: KindlingsYamlEncoder[ManyInst409.O208.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O208.type]
  implicit val iEncO209: KindlingsYamlEncoder[ManyInst409.O209.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O209.type]
  implicit val iEncO210: KindlingsYamlEncoder[ManyInst409.O210.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O210.type]
  implicit val iEncO211: KindlingsYamlEncoder[ManyInst409.O211.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O211.type]
  implicit val iEncO212: KindlingsYamlEncoder[ManyInst409.O212.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O212.type]
  implicit val iEncO213: KindlingsYamlEncoder[ManyInst409.O213.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O213.type]
  implicit val iEncO214: KindlingsYamlEncoder[ManyInst409.O214.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O214.type]
  implicit val iEncO215: KindlingsYamlEncoder[ManyInst409.O215.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O215.type]
  implicit val iEncO216: KindlingsYamlEncoder[ManyInst409.O216.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O216.type]
  implicit val iEncO217: KindlingsYamlEncoder[ManyInst409.O217.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O217.type]
  implicit val iEncO218: KindlingsYamlEncoder[ManyInst409.O218.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O218.type]
  implicit val iEncO219: KindlingsYamlEncoder[ManyInst409.O219.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O219.type]
  implicit val iEncO220: KindlingsYamlEncoder[ManyInst409.O220.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O220.type]
  implicit val iEncO221: KindlingsYamlEncoder[ManyInst409.O221.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O221.type]
  implicit val iEncO222: KindlingsYamlEncoder[ManyInst409.O222.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O222.type]
  implicit val iEncO223: KindlingsYamlEncoder[ManyInst409.O223.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O223.type]
  implicit val iEncO224: KindlingsYamlEncoder[ManyInst409.O224.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O224.type]
  implicit val iEncO225: KindlingsYamlEncoder[ManyInst409.O225.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O225.type]
  implicit val iEncO226: KindlingsYamlEncoder[ManyInst409.O226.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O226.type]
  implicit val iEncO227: KindlingsYamlEncoder[ManyInst409.O227.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O227.type]
  implicit val iEncO228: KindlingsYamlEncoder[ManyInst409.O228.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O228.type]
  implicit val iEncO229: KindlingsYamlEncoder[ManyInst409.O229.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O229.type]
  implicit val iEncO230: KindlingsYamlEncoder[ManyInst409.O230.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O230.type]
  implicit val iEncO231: KindlingsYamlEncoder[ManyInst409.O231.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O231.type]
  implicit val iEncO232: KindlingsYamlEncoder[ManyInst409.O232.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O232.type]
  implicit val iEncO233: KindlingsYamlEncoder[ManyInst409.O233.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O233.type]
  implicit val iEncO234: KindlingsYamlEncoder[ManyInst409.O234.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O234.type]
  implicit val iEncO235: KindlingsYamlEncoder[ManyInst409.O235.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O235.type]
  implicit val iEncO236: KindlingsYamlEncoder[ManyInst409.O236.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O236.type]
  implicit val iEncO237: KindlingsYamlEncoder[ManyInst409.O237.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O237.type]
  implicit val iEncO238: KindlingsYamlEncoder[ManyInst409.O238.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O238.type]
  implicit val iEncO239: KindlingsYamlEncoder[ManyInst409.O239.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O239.type]
  implicit val iEncO240: KindlingsYamlEncoder[ManyInst409.O240.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O240.type]
  implicit val iEncO241: KindlingsYamlEncoder[ManyInst409.O241.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O241.type]
  implicit val iEncO242: KindlingsYamlEncoder[ManyInst409.O242.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O242.type]
  implicit val iEncO243: KindlingsYamlEncoder[ManyInst409.O243.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O243.type]
  implicit val iEncO244: KindlingsYamlEncoder[ManyInst409.O244.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O244.type]
  implicit val iEncO245: KindlingsYamlEncoder[ManyInst409.O245.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O245.type]
  implicit val iEncO246: KindlingsYamlEncoder[ManyInst409.O246.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O246.type]
  implicit val iEncO247: KindlingsYamlEncoder[ManyInst409.O247.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O247.type]
  implicit val iEncO248: KindlingsYamlEncoder[ManyInst409.O248.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O248.type]
  implicit val iEncO249: KindlingsYamlEncoder[ManyInst409.O249.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O249.type]
  implicit val iEncO250: KindlingsYamlEncoder[ManyInst409.O250.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O250.type]
  implicit val iEncO251: KindlingsYamlEncoder[ManyInst409.O251.type] =
    KindlingsYamlEncoder.derived[ManyInst409.O251.type]
  implicit val iDecK1: KindlingsYamlDecoder[ManyInst409.K1] = KindlingsYamlDecoder.derived[ManyInst409.K1]
  implicit val iDecO1: KindlingsYamlDecoder[ManyInst409.O1.type] = KindlingsYamlDecoder.derived[ManyInst409.O1.type]
  implicit val iDecO2: KindlingsYamlDecoder[ManyInst409.O2.type] = KindlingsYamlDecoder.derived[ManyInst409.O2.type]
  implicit val iDecO3: KindlingsYamlDecoder[ManyInst409.O3.type] = KindlingsYamlDecoder.derived[ManyInst409.O3.type]
  implicit val iDecO4: KindlingsYamlDecoder[ManyInst409.O4.type] = KindlingsYamlDecoder.derived[ManyInst409.O4.type]
  implicit val iDecO5: KindlingsYamlDecoder[ManyInst409.O5.type] = KindlingsYamlDecoder.derived[ManyInst409.O5.type]
  implicit val iDecO6: KindlingsYamlDecoder[ManyInst409.O6.type] = KindlingsYamlDecoder.derived[ManyInst409.O6.type]
  implicit val iDecO7: KindlingsYamlDecoder[ManyInst409.O7.type] = KindlingsYamlDecoder.derived[ManyInst409.O7.type]
  implicit val iDecO8: KindlingsYamlDecoder[ManyInst409.O8.type] = KindlingsYamlDecoder.derived[ManyInst409.O8.type]
  implicit val iDecO9: KindlingsYamlDecoder[ManyInst409.O9.type] = KindlingsYamlDecoder.derived[ManyInst409.O9.type]
  implicit val iDecO10: KindlingsYamlDecoder[ManyInst409.O10.type] = KindlingsYamlDecoder.derived[ManyInst409.O10.type]
  implicit val iDecO11: KindlingsYamlDecoder[ManyInst409.O11.type] = KindlingsYamlDecoder.derived[ManyInst409.O11.type]
  implicit val iDecO12: KindlingsYamlDecoder[ManyInst409.O12.type] = KindlingsYamlDecoder.derived[ManyInst409.O12.type]
  implicit val iDecO13: KindlingsYamlDecoder[ManyInst409.O13.type] = KindlingsYamlDecoder.derived[ManyInst409.O13.type]
  implicit val iDecO14: KindlingsYamlDecoder[ManyInst409.O14.type] = KindlingsYamlDecoder.derived[ManyInst409.O14.type]
  implicit val iDecO15: KindlingsYamlDecoder[ManyInst409.O15.type] = KindlingsYamlDecoder.derived[ManyInst409.O15.type]
  implicit val iDecO16: KindlingsYamlDecoder[ManyInst409.O16.type] = KindlingsYamlDecoder.derived[ManyInst409.O16.type]
  implicit val iDecO17: KindlingsYamlDecoder[ManyInst409.O17.type] = KindlingsYamlDecoder.derived[ManyInst409.O17.type]
  implicit val iDecO18: KindlingsYamlDecoder[ManyInst409.O18.type] = KindlingsYamlDecoder.derived[ManyInst409.O18.type]
  implicit val iDecO19: KindlingsYamlDecoder[ManyInst409.O19.type] = KindlingsYamlDecoder.derived[ManyInst409.O19.type]
  implicit val iDecO20: KindlingsYamlDecoder[ManyInst409.O20.type] = KindlingsYamlDecoder.derived[ManyInst409.O20.type]
  implicit val iDecO21: KindlingsYamlDecoder[ManyInst409.O21.type] = KindlingsYamlDecoder.derived[ManyInst409.O21.type]
  implicit val iDecO22: KindlingsYamlDecoder[ManyInst409.O22.type] = KindlingsYamlDecoder.derived[ManyInst409.O22.type]
  implicit val iDecO23: KindlingsYamlDecoder[ManyInst409.O23.type] = KindlingsYamlDecoder.derived[ManyInst409.O23.type]
  implicit val iDecO24: KindlingsYamlDecoder[ManyInst409.O24.type] = KindlingsYamlDecoder.derived[ManyInst409.O24.type]
  implicit val iDecO25: KindlingsYamlDecoder[ManyInst409.O25.type] = KindlingsYamlDecoder.derived[ManyInst409.O25.type]
  implicit val iDecO26: KindlingsYamlDecoder[ManyInst409.O26.type] = KindlingsYamlDecoder.derived[ManyInst409.O26.type]
  implicit val iDecO27: KindlingsYamlDecoder[ManyInst409.O27.type] = KindlingsYamlDecoder.derived[ManyInst409.O27.type]
  implicit val iDecO28: KindlingsYamlDecoder[ManyInst409.O28.type] = KindlingsYamlDecoder.derived[ManyInst409.O28.type]
  implicit val iDecO29: KindlingsYamlDecoder[ManyInst409.O29.type] = KindlingsYamlDecoder.derived[ManyInst409.O29.type]
  implicit val iDecO30: KindlingsYamlDecoder[ManyInst409.O30.type] = KindlingsYamlDecoder.derived[ManyInst409.O30.type]
  implicit val iDecO31: KindlingsYamlDecoder[ManyInst409.O31.type] = KindlingsYamlDecoder.derived[ManyInst409.O31.type]
  implicit val iDecO32: KindlingsYamlDecoder[ManyInst409.O32.type] = KindlingsYamlDecoder.derived[ManyInst409.O32.type]
  implicit val iDecO33: KindlingsYamlDecoder[ManyInst409.O33.type] = KindlingsYamlDecoder.derived[ManyInst409.O33.type]
  implicit val iDecO34: KindlingsYamlDecoder[ManyInst409.O34.type] = KindlingsYamlDecoder.derived[ManyInst409.O34.type]
  implicit val iDecO35: KindlingsYamlDecoder[ManyInst409.O35.type] = KindlingsYamlDecoder.derived[ManyInst409.O35.type]
  implicit val iDecO36: KindlingsYamlDecoder[ManyInst409.O36.type] = KindlingsYamlDecoder.derived[ManyInst409.O36.type]
  implicit val iDecO37: KindlingsYamlDecoder[ManyInst409.O37.type] = KindlingsYamlDecoder.derived[ManyInst409.O37.type]
  implicit val iDecO38: KindlingsYamlDecoder[ManyInst409.O38.type] = KindlingsYamlDecoder.derived[ManyInst409.O38.type]
  implicit val iDecO39: KindlingsYamlDecoder[ManyInst409.O39.type] = KindlingsYamlDecoder.derived[ManyInst409.O39.type]
  implicit val iDecO40: KindlingsYamlDecoder[ManyInst409.O40.type] = KindlingsYamlDecoder.derived[ManyInst409.O40.type]
  implicit val iDecO41: KindlingsYamlDecoder[ManyInst409.O41.type] = KindlingsYamlDecoder.derived[ManyInst409.O41.type]
  implicit val iDecO42: KindlingsYamlDecoder[ManyInst409.O42.type] = KindlingsYamlDecoder.derived[ManyInst409.O42.type]
  implicit val iDecO43: KindlingsYamlDecoder[ManyInst409.O43.type] = KindlingsYamlDecoder.derived[ManyInst409.O43.type]
  implicit val iDecO44: KindlingsYamlDecoder[ManyInst409.O44.type] = KindlingsYamlDecoder.derived[ManyInst409.O44.type]
  implicit val iDecO45: KindlingsYamlDecoder[ManyInst409.O45.type] = KindlingsYamlDecoder.derived[ManyInst409.O45.type]
  implicit val iDecO46: KindlingsYamlDecoder[ManyInst409.O46.type] = KindlingsYamlDecoder.derived[ManyInst409.O46.type]
  implicit val iDecO47: KindlingsYamlDecoder[ManyInst409.O47.type] = KindlingsYamlDecoder.derived[ManyInst409.O47.type]
  implicit val iDecO48: KindlingsYamlDecoder[ManyInst409.O48.type] = KindlingsYamlDecoder.derived[ManyInst409.O48.type]
  implicit val iDecO49: KindlingsYamlDecoder[ManyInst409.O49.type] = KindlingsYamlDecoder.derived[ManyInst409.O49.type]
  implicit val iDecO50: KindlingsYamlDecoder[ManyInst409.O50.type] = KindlingsYamlDecoder.derived[ManyInst409.O50.type]
  implicit val iDecO51: KindlingsYamlDecoder[ManyInst409.O51.type] = KindlingsYamlDecoder.derived[ManyInst409.O51.type]
  implicit val iDecO52: KindlingsYamlDecoder[ManyInst409.O52.type] = KindlingsYamlDecoder.derived[ManyInst409.O52.type]
  implicit val iDecO53: KindlingsYamlDecoder[ManyInst409.O53.type] = KindlingsYamlDecoder.derived[ManyInst409.O53.type]
  implicit val iDecO54: KindlingsYamlDecoder[ManyInst409.O54.type] = KindlingsYamlDecoder.derived[ManyInst409.O54.type]
  implicit val iDecO55: KindlingsYamlDecoder[ManyInst409.O55.type] = KindlingsYamlDecoder.derived[ManyInst409.O55.type]
  implicit val iDecO56: KindlingsYamlDecoder[ManyInst409.O56.type] = KindlingsYamlDecoder.derived[ManyInst409.O56.type]
  implicit val iDecO57: KindlingsYamlDecoder[ManyInst409.O57.type] = KindlingsYamlDecoder.derived[ManyInst409.O57.type]
  implicit val iDecO58: KindlingsYamlDecoder[ManyInst409.O58.type] = KindlingsYamlDecoder.derived[ManyInst409.O58.type]
  implicit val iDecO59: KindlingsYamlDecoder[ManyInst409.O59.type] = KindlingsYamlDecoder.derived[ManyInst409.O59.type]
  implicit val iDecO60: KindlingsYamlDecoder[ManyInst409.O60.type] = KindlingsYamlDecoder.derived[ManyInst409.O60.type]
  implicit val iDecO61: KindlingsYamlDecoder[ManyInst409.O61.type] = KindlingsYamlDecoder.derived[ManyInst409.O61.type]
  implicit val iDecO62: KindlingsYamlDecoder[ManyInst409.O62.type] = KindlingsYamlDecoder.derived[ManyInst409.O62.type]
  implicit val iDecO63: KindlingsYamlDecoder[ManyInst409.O63.type] = KindlingsYamlDecoder.derived[ManyInst409.O63.type]
  implicit val iDecO64: KindlingsYamlDecoder[ManyInst409.O64.type] = KindlingsYamlDecoder.derived[ManyInst409.O64.type]
  implicit val iDecO65: KindlingsYamlDecoder[ManyInst409.O65.type] = KindlingsYamlDecoder.derived[ManyInst409.O65.type]
  implicit val iDecO66: KindlingsYamlDecoder[ManyInst409.O66.type] = KindlingsYamlDecoder.derived[ManyInst409.O66.type]
  implicit val iDecO67: KindlingsYamlDecoder[ManyInst409.O67.type] = KindlingsYamlDecoder.derived[ManyInst409.O67.type]
  implicit val iDecO68: KindlingsYamlDecoder[ManyInst409.O68.type] = KindlingsYamlDecoder.derived[ManyInst409.O68.type]
  implicit val iDecO69: KindlingsYamlDecoder[ManyInst409.O69.type] = KindlingsYamlDecoder.derived[ManyInst409.O69.type]
  implicit val iDecO70: KindlingsYamlDecoder[ManyInst409.O70.type] = KindlingsYamlDecoder.derived[ManyInst409.O70.type]
  implicit val iDecO71: KindlingsYamlDecoder[ManyInst409.O71.type] = KindlingsYamlDecoder.derived[ManyInst409.O71.type]
  implicit val iDecO72: KindlingsYamlDecoder[ManyInst409.O72.type] = KindlingsYamlDecoder.derived[ManyInst409.O72.type]
  implicit val iDecO73: KindlingsYamlDecoder[ManyInst409.O73.type] = KindlingsYamlDecoder.derived[ManyInst409.O73.type]
  implicit val iDecO74: KindlingsYamlDecoder[ManyInst409.O74.type] = KindlingsYamlDecoder.derived[ManyInst409.O74.type]
  implicit val iDecO75: KindlingsYamlDecoder[ManyInst409.O75.type] = KindlingsYamlDecoder.derived[ManyInst409.O75.type]
  implicit val iDecO76: KindlingsYamlDecoder[ManyInst409.O76.type] = KindlingsYamlDecoder.derived[ManyInst409.O76.type]
  implicit val iDecO77: KindlingsYamlDecoder[ManyInst409.O77.type] = KindlingsYamlDecoder.derived[ManyInst409.O77.type]
  implicit val iDecO78: KindlingsYamlDecoder[ManyInst409.O78.type] = KindlingsYamlDecoder.derived[ManyInst409.O78.type]
  implicit val iDecO79: KindlingsYamlDecoder[ManyInst409.O79.type] = KindlingsYamlDecoder.derived[ManyInst409.O79.type]
  implicit val iDecO80: KindlingsYamlDecoder[ManyInst409.O80.type] = KindlingsYamlDecoder.derived[ManyInst409.O80.type]
  implicit val iDecO81: KindlingsYamlDecoder[ManyInst409.O81.type] = KindlingsYamlDecoder.derived[ManyInst409.O81.type]
  implicit val iDecO82: KindlingsYamlDecoder[ManyInst409.O82.type] = KindlingsYamlDecoder.derived[ManyInst409.O82.type]
  implicit val iDecO83: KindlingsYamlDecoder[ManyInst409.O83.type] = KindlingsYamlDecoder.derived[ManyInst409.O83.type]
  implicit val iDecO84: KindlingsYamlDecoder[ManyInst409.O84.type] = KindlingsYamlDecoder.derived[ManyInst409.O84.type]
  implicit val iDecO85: KindlingsYamlDecoder[ManyInst409.O85.type] = KindlingsYamlDecoder.derived[ManyInst409.O85.type]
  implicit val iDecO86: KindlingsYamlDecoder[ManyInst409.O86.type] = KindlingsYamlDecoder.derived[ManyInst409.O86.type]
  implicit val iDecO87: KindlingsYamlDecoder[ManyInst409.O87.type] = KindlingsYamlDecoder.derived[ManyInst409.O87.type]
  implicit val iDecO88: KindlingsYamlDecoder[ManyInst409.O88.type] = KindlingsYamlDecoder.derived[ManyInst409.O88.type]
  implicit val iDecO89: KindlingsYamlDecoder[ManyInst409.O89.type] = KindlingsYamlDecoder.derived[ManyInst409.O89.type]
  implicit val iDecO90: KindlingsYamlDecoder[ManyInst409.O90.type] = KindlingsYamlDecoder.derived[ManyInst409.O90.type]
  implicit val iDecO91: KindlingsYamlDecoder[ManyInst409.O91.type] = KindlingsYamlDecoder.derived[ManyInst409.O91.type]
  implicit val iDecO92: KindlingsYamlDecoder[ManyInst409.O92.type] = KindlingsYamlDecoder.derived[ManyInst409.O92.type]
  implicit val iDecO93: KindlingsYamlDecoder[ManyInst409.O93.type] = KindlingsYamlDecoder.derived[ManyInst409.O93.type]
  implicit val iDecO94: KindlingsYamlDecoder[ManyInst409.O94.type] = KindlingsYamlDecoder.derived[ManyInst409.O94.type]
  implicit val iDecO95: KindlingsYamlDecoder[ManyInst409.O95.type] = KindlingsYamlDecoder.derived[ManyInst409.O95.type]
  implicit val iDecO96: KindlingsYamlDecoder[ManyInst409.O96.type] = KindlingsYamlDecoder.derived[ManyInst409.O96.type]
  implicit val iDecO97: KindlingsYamlDecoder[ManyInst409.O97.type] = KindlingsYamlDecoder.derived[ManyInst409.O97.type]
  implicit val iDecO98: KindlingsYamlDecoder[ManyInst409.O98.type] = KindlingsYamlDecoder.derived[ManyInst409.O98.type]
  implicit val iDecO99: KindlingsYamlDecoder[ManyInst409.O99.type] = KindlingsYamlDecoder.derived[ManyInst409.O99.type]
  implicit val iDecO100: KindlingsYamlDecoder[ManyInst409.O100.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O100.type]
  implicit val iDecO101: KindlingsYamlDecoder[ManyInst409.O101.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O101.type]
  implicit val iDecO102: KindlingsYamlDecoder[ManyInst409.O102.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O102.type]
  implicit val iDecO103: KindlingsYamlDecoder[ManyInst409.O103.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O103.type]
  implicit val iDecO104: KindlingsYamlDecoder[ManyInst409.O104.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O104.type]
  implicit val iDecO105: KindlingsYamlDecoder[ManyInst409.O105.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O105.type]
  implicit val iDecO106: KindlingsYamlDecoder[ManyInst409.O106.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O106.type]
  implicit val iDecO107: KindlingsYamlDecoder[ManyInst409.O107.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O107.type]
  implicit val iDecO108: KindlingsYamlDecoder[ManyInst409.O108.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O108.type]
  implicit val iDecO109: KindlingsYamlDecoder[ManyInst409.O109.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O109.type]
  implicit val iDecO110: KindlingsYamlDecoder[ManyInst409.O110.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O110.type]
  implicit val iDecO111: KindlingsYamlDecoder[ManyInst409.O111.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O111.type]
  implicit val iDecO112: KindlingsYamlDecoder[ManyInst409.O112.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O112.type]
  implicit val iDecO113: KindlingsYamlDecoder[ManyInst409.O113.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O113.type]
  implicit val iDecO114: KindlingsYamlDecoder[ManyInst409.O114.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O114.type]
  implicit val iDecO115: KindlingsYamlDecoder[ManyInst409.O115.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O115.type]
  implicit val iDecO116: KindlingsYamlDecoder[ManyInst409.O116.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O116.type]
  implicit val iDecO117: KindlingsYamlDecoder[ManyInst409.O117.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O117.type]
  implicit val iDecO118: KindlingsYamlDecoder[ManyInst409.O118.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O118.type]
  implicit val iDecO119: KindlingsYamlDecoder[ManyInst409.O119.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O119.type]
  implicit val iDecO120: KindlingsYamlDecoder[ManyInst409.O120.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O120.type]
  implicit val iDecO121: KindlingsYamlDecoder[ManyInst409.O121.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O121.type]
  implicit val iDecO122: KindlingsYamlDecoder[ManyInst409.O122.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O122.type]
  implicit val iDecO123: KindlingsYamlDecoder[ManyInst409.O123.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O123.type]
  implicit val iDecO124: KindlingsYamlDecoder[ManyInst409.O124.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O124.type]
  implicit val iDecO125: KindlingsYamlDecoder[ManyInst409.O125.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O125.type]
  implicit val iDecO126: KindlingsYamlDecoder[ManyInst409.O126.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O126.type]
  implicit val iDecO127: KindlingsYamlDecoder[ManyInst409.O127.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O127.type]
  implicit val iDecO128: KindlingsYamlDecoder[ManyInst409.O128.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O128.type]
  implicit val iDecO129: KindlingsYamlDecoder[ManyInst409.O129.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O129.type]
  implicit val iDecO130: KindlingsYamlDecoder[ManyInst409.O130.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O130.type]
  implicit val iDecO131: KindlingsYamlDecoder[ManyInst409.O131.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O131.type]
  implicit val iDecO132: KindlingsYamlDecoder[ManyInst409.O132.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O132.type]
  implicit val iDecO133: KindlingsYamlDecoder[ManyInst409.O133.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O133.type]
  implicit val iDecO134: KindlingsYamlDecoder[ManyInst409.O134.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O134.type]
  implicit val iDecO135: KindlingsYamlDecoder[ManyInst409.O135.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O135.type]
  implicit val iDecO136: KindlingsYamlDecoder[ManyInst409.O136.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O136.type]
  implicit val iDecO137: KindlingsYamlDecoder[ManyInst409.O137.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O137.type]
  implicit val iDecO138: KindlingsYamlDecoder[ManyInst409.O138.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O138.type]
  implicit val iDecO139: KindlingsYamlDecoder[ManyInst409.O139.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O139.type]
  implicit val iDecO140: KindlingsYamlDecoder[ManyInst409.O140.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O140.type]
  implicit val iDecO141: KindlingsYamlDecoder[ManyInst409.O141.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O141.type]
  implicit val iDecO142: KindlingsYamlDecoder[ManyInst409.O142.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O142.type]
  implicit val iDecO143: KindlingsYamlDecoder[ManyInst409.O143.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O143.type]
  implicit val iDecO144: KindlingsYamlDecoder[ManyInst409.O144.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O144.type]
  implicit val iDecO145: KindlingsYamlDecoder[ManyInst409.O145.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O145.type]
  implicit val iDecO146: KindlingsYamlDecoder[ManyInst409.O146.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O146.type]
  implicit val iDecO147: KindlingsYamlDecoder[ManyInst409.O147.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O147.type]
  implicit val iDecO148: KindlingsYamlDecoder[ManyInst409.O148.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O148.type]
  implicit val iDecO149: KindlingsYamlDecoder[ManyInst409.O149.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O149.type]
  implicit val iDecO150: KindlingsYamlDecoder[ManyInst409.O150.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O150.type]
  implicit val iDecO151: KindlingsYamlDecoder[ManyInst409.O151.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O151.type]
  implicit val iDecO152: KindlingsYamlDecoder[ManyInst409.O152.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O152.type]
  implicit val iDecO153: KindlingsYamlDecoder[ManyInst409.O153.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O153.type]
  implicit val iDecO154: KindlingsYamlDecoder[ManyInst409.O154.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O154.type]
  implicit val iDecO155: KindlingsYamlDecoder[ManyInst409.O155.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O155.type]
  implicit val iDecO156: KindlingsYamlDecoder[ManyInst409.O156.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O156.type]
  implicit val iDecO157: KindlingsYamlDecoder[ManyInst409.O157.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O157.type]
  implicit val iDecO158: KindlingsYamlDecoder[ManyInst409.O158.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O158.type]
  implicit val iDecO159: KindlingsYamlDecoder[ManyInst409.O159.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O159.type]
  implicit val iDecO160: KindlingsYamlDecoder[ManyInst409.O160.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O160.type]
  implicit val iDecO161: KindlingsYamlDecoder[ManyInst409.O161.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O161.type]
  implicit val iDecO162: KindlingsYamlDecoder[ManyInst409.O162.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O162.type]
  implicit val iDecO163: KindlingsYamlDecoder[ManyInst409.O163.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O163.type]
  implicit val iDecO164: KindlingsYamlDecoder[ManyInst409.O164.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O164.type]
  implicit val iDecO165: KindlingsYamlDecoder[ManyInst409.O165.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O165.type]
  implicit val iDecO166: KindlingsYamlDecoder[ManyInst409.O166.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O166.type]
  implicit val iDecO167: KindlingsYamlDecoder[ManyInst409.O167.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O167.type]
  implicit val iDecO168: KindlingsYamlDecoder[ManyInst409.O168.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O168.type]
  implicit val iDecO169: KindlingsYamlDecoder[ManyInst409.O169.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O169.type]
  implicit val iDecO170: KindlingsYamlDecoder[ManyInst409.O170.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O170.type]
  implicit val iDecO171: KindlingsYamlDecoder[ManyInst409.O171.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O171.type]
  implicit val iDecO172: KindlingsYamlDecoder[ManyInst409.O172.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O172.type]
  implicit val iDecO173: KindlingsYamlDecoder[ManyInst409.O173.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O173.type]
  implicit val iDecO174: KindlingsYamlDecoder[ManyInst409.O174.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O174.type]
  implicit val iDecO175: KindlingsYamlDecoder[ManyInst409.O175.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O175.type]
  implicit val iDecO176: KindlingsYamlDecoder[ManyInst409.O176.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O176.type]
  implicit val iDecO177: KindlingsYamlDecoder[ManyInst409.O177.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O177.type]
  implicit val iDecO178: KindlingsYamlDecoder[ManyInst409.O178.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O178.type]
  implicit val iDecO179: KindlingsYamlDecoder[ManyInst409.O179.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O179.type]
  implicit val iDecO180: KindlingsYamlDecoder[ManyInst409.O180.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O180.type]
  implicit val iDecO181: KindlingsYamlDecoder[ManyInst409.O181.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O181.type]
  implicit val iDecO182: KindlingsYamlDecoder[ManyInst409.O182.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O182.type]
  implicit val iDecO183: KindlingsYamlDecoder[ManyInst409.O183.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O183.type]
  implicit val iDecO184: KindlingsYamlDecoder[ManyInst409.O184.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O184.type]
  implicit val iDecO185: KindlingsYamlDecoder[ManyInst409.O185.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O185.type]
  implicit val iDecO186: KindlingsYamlDecoder[ManyInst409.O186.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O186.type]
  implicit val iDecO187: KindlingsYamlDecoder[ManyInst409.O187.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O187.type]
  implicit val iDecO188: KindlingsYamlDecoder[ManyInst409.O188.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O188.type]
  implicit val iDecO189: KindlingsYamlDecoder[ManyInst409.O189.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O189.type]
  implicit val iDecO190: KindlingsYamlDecoder[ManyInst409.O190.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O190.type]
  implicit val iDecO191: KindlingsYamlDecoder[ManyInst409.O191.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O191.type]
  implicit val iDecO192: KindlingsYamlDecoder[ManyInst409.O192.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O192.type]
  implicit val iDecO193: KindlingsYamlDecoder[ManyInst409.O193.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O193.type]
  implicit val iDecO194: KindlingsYamlDecoder[ManyInst409.O194.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O194.type]
  implicit val iDecO195: KindlingsYamlDecoder[ManyInst409.O195.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O195.type]
  implicit val iDecO196: KindlingsYamlDecoder[ManyInst409.O196.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O196.type]
  implicit val iDecO197: KindlingsYamlDecoder[ManyInst409.O197.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O197.type]
  implicit val iDecO198: KindlingsYamlDecoder[ManyInst409.O198.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O198.type]
  implicit val iDecO199: KindlingsYamlDecoder[ManyInst409.O199.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O199.type]
  implicit val iDecO200: KindlingsYamlDecoder[ManyInst409.O200.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O200.type]
  implicit val iDecO201: KindlingsYamlDecoder[ManyInst409.O201.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O201.type]
  implicit val iDecO202: KindlingsYamlDecoder[ManyInst409.O202.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O202.type]
  implicit val iDecO203: KindlingsYamlDecoder[ManyInst409.O203.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O203.type]
  implicit val iDecO204: KindlingsYamlDecoder[ManyInst409.O204.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O204.type]
  implicit val iDecO205: KindlingsYamlDecoder[ManyInst409.O205.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O205.type]
  implicit val iDecO206: KindlingsYamlDecoder[ManyInst409.O206.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O206.type]
  implicit val iDecO207: KindlingsYamlDecoder[ManyInst409.O207.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O207.type]
  implicit val iDecO208: KindlingsYamlDecoder[ManyInst409.O208.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O208.type]
  implicit val iDecO209: KindlingsYamlDecoder[ManyInst409.O209.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O209.type]
  implicit val iDecO210: KindlingsYamlDecoder[ManyInst409.O210.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O210.type]
  implicit val iDecO211: KindlingsYamlDecoder[ManyInst409.O211.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O211.type]
  implicit val iDecO212: KindlingsYamlDecoder[ManyInst409.O212.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O212.type]
  implicit val iDecO213: KindlingsYamlDecoder[ManyInst409.O213.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O213.type]
  implicit val iDecO214: KindlingsYamlDecoder[ManyInst409.O214.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O214.type]
  implicit val iDecO215: KindlingsYamlDecoder[ManyInst409.O215.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O215.type]
  implicit val iDecO216: KindlingsYamlDecoder[ManyInst409.O216.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O216.type]
  implicit val iDecO217: KindlingsYamlDecoder[ManyInst409.O217.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O217.type]
  implicit val iDecO218: KindlingsYamlDecoder[ManyInst409.O218.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O218.type]
  implicit val iDecO219: KindlingsYamlDecoder[ManyInst409.O219.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O219.type]
  implicit val iDecO220: KindlingsYamlDecoder[ManyInst409.O220.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O220.type]
  implicit val iDecO221: KindlingsYamlDecoder[ManyInst409.O221.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O221.type]
  implicit val iDecO222: KindlingsYamlDecoder[ManyInst409.O222.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O222.type]
  implicit val iDecO223: KindlingsYamlDecoder[ManyInst409.O223.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O223.type]
  implicit val iDecO224: KindlingsYamlDecoder[ManyInst409.O224.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O224.type]
  implicit val iDecO225: KindlingsYamlDecoder[ManyInst409.O225.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O225.type]
  implicit val iDecO226: KindlingsYamlDecoder[ManyInst409.O226.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O226.type]
  implicit val iDecO227: KindlingsYamlDecoder[ManyInst409.O227.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O227.type]
  implicit val iDecO228: KindlingsYamlDecoder[ManyInst409.O228.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O228.type]
  implicit val iDecO229: KindlingsYamlDecoder[ManyInst409.O229.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O229.type]
  implicit val iDecO230: KindlingsYamlDecoder[ManyInst409.O230.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O230.type]
  implicit val iDecO231: KindlingsYamlDecoder[ManyInst409.O231.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O231.type]
  implicit val iDecO232: KindlingsYamlDecoder[ManyInst409.O232.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O232.type]
  implicit val iDecO233: KindlingsYamlDecoder[ManyInst409.O233.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O233.type]
  implicit val iDecO234: KindlingsYamlDecoder[ManyInst409.O234.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O234.type]
  implicit val iDecO235: KindlingsYamlDecoder[ManyInst409.O235.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O235.type]
  implicit val iDecO236: KindlingsYamlDecoder[ManyInst409.O236.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O236.type]
  implicit val iDecO237: KindlingsYamlDecoder[ManyInst409.O237.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O237.type]
  implicit val iDecO238: KindlingsYamlDecoder[ManyInst409.O238.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O238.type]
  implicit val iDecO239: KindlingsYamlDecoder[ManyInst409.O239.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O239.type]
  implicit val iDecO240: KindlingsYamlDecoder[ManyInst409.O240.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O240.type]
  implicit val iDecO241: KindlingsYamlDecoder[ManyInst409.O241.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O241.type]
  implicit val iDecO242: KindlingsYamlDecoder[ManyInst409.O242.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O242.type]
  implicit val iDecO243: KindlingsYamlDecoder[ManyInst409.O243.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O243.type]
  implicit val iDecO244: KindlingsYamlDecoder[ManyInst409.O244.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O244.type]
  implicit val iDecO245: KindlingsYamlDecoder[ManyInst409.O245.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O245.type]
  implicit val iDecO246: KindlingsYamlDecoder[ManyInst409.O246.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O246.type]
  implicit val iDecO247: KindlingsYamlDecoder[ManyInst409.O247.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O247.type]
  implicit val iDecO248: KindlingsYamlDecoder[ManyInst409.O248.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O248.type]
  implicit val iDecO249: KindlingsYamlDecoder[ManyInst409.O249.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O249.type]
  implicit val iDecO250: KindlingsYamlDecoder[ManyInst409.O250.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O250.type]
  implicit val iDecO251: KindlingsYamlDecoder[ManyInst409.O251.type] =
    KindlingsYamlDecoder.derived[ManyInst409.O251.type]
}
