package hearth.kindlings.tapirschemaderivation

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
  implicit val iScK1: sttp.tapir.Schema[ManyInst409.K1] = KindlingsSchema.derived[ManyInst409.K1].schema
  implicit val iScO1: sttp.tapir.Schema[ManyInst409.O1.type] = KindlingsSchema.derived[ManyInst409.O1.type].schema
  implicit val iScO2: sttp.tapir.Schema[ManyInst409.O2.type] = KindlingsSchema.derived[ManyInst409.O2.type].schema
  implicit val iScO3: sttp.tapir.Schema[ManyInst409.O3.type] = KindlingsSchema.derived[ManyInst409.O3.type].schema
  implicit val iScO4: sttp.tapir.Schema[ManyInst409.O4.type] = KindlingsSchema.derived[ManyInst409.O4.type].schema
  implicit val iScO5: sttp.tapir.Schema[ManyInst409.O5.type] = KindlingsSchema.derived[ManyInst409.O5.type].schema
  implicit val iScO6: sttp.tapir.Schema[ManyInst409.O6.type] = KindlingsSchema.derived[ManyInst409.O6.type].schema
  implicit val iScO7: sttp.tapir.Schema[ManyInst409.O7.type] = KindlingsSchema.derived[ManyInst409.O7.type].schema
  implicit val iScO8: sttp.tapir.Schema[ManyInst409.O8.type] = KindlingsSchema.derived[ManyInst409.O8.type].schema
  implicit val iScO9: sttp.tapir.Schema[ManyInst409.O9.type] = KindlingsSchema.derived[ManyInst409.O9.type].schema
  implicit val iScO10: sttp.tapir.Schema[ManyInst409.O10.type] = KindlingsSchema.derived[ManyInst409.O10.type].schema
  implicit val iScO11: sttp.tapir.Schema[ManyInst409.O11.type] = KindlingsSchema.derived[ManyInst409.O11.type].schema
  implicit val iScO12: sttp.tapir.Schema[ManyInst409.O12.type] = KindlingsSchema.derived[ManyInst409.O12.type].schema
  implicit val iScO13: sttp.tapir.Schema[ManyInst409.O13.type] = KindlingsSchema.derived[ManyInst409.O13.type].schema
  implicit val iScO14: sttp.tapir.Schema[ManyInst409.O14.type] = KindlingsSchema.derived[ManyInst409.O14.type].schema
  implicit val iScO15: sttp.tapir.Schema[ManyInst409.O15.type] = KindlingsSchema.derived[ManyInst409.O15.type].schema
  implicit val iScO16: sttp.tapir.Schema[ManyInst409.O16.type] = KindlingsSchema.derived[ManyInst409.O16.type].schema
  implicit val iScO17: sttp.tapir.Schema[ManyInst409.O17.type] = KindlingsSchema.derived[ManyInst409.O17.type].schema
  implicit val iScO18: sttp.tapir.Schema[ManyInst409.O18.type] = KindlingsSchema.derived[ManyInst409.O18.type].schema
  implicit val iScO19: sttp.tapir.Schema[ManyInst409.O19.type] = KindlingsSchema.derived[ManyInst409.O19.type].schema
  implicit val iScO20: sttp.tapir.Schema[ManyInst409.O20.type] = KindlingsSchema.derived[ManyInst409.O20.type].schema
  implicit val iScO21: sttp.tapir.Schema[ManyInst409.O21.type] = KindlingsSchema.derived[ManyInst409.O21.type].schema
  implicit val iScO22: sttp.tapir.Schema[ManyInst409.O22.type] = KindlingsSchema.derived[ManyInst409.O22.type].schema
  implicit val iScO23: sttp.tapir.Schema[ManyInst409.O23.type] = KindlingsSchema.derived[ManyInst409.O23.type].schema
  implicit val iScO24: sttp.tapir.Schema[ManyInst409.O24.type] = KindlingsSchema.derived[ManyInst409.O24.type].schema
  implicit val iScO25: sttp.tapir.Schema[ManyInst409.O25.type] = KindlingsSchema.derived[ManyInst409.O25.type].schema
  implicit val iScO26: sttp.tapir.Schema[ManyInst409.O26.type] = KindlingsSchema.derived[ManyInst409.O26.type].schema
  implicit val iScO27: sttp.tapir.Schema[ManyInst409.O27.type] = KindlingsSchema.derived[ManyInst409.O27.type].schema
  implicit val iScO28: sttp.tapir.Schema[ManyInst409.O28.type] = KindlingsSchema.derived[ManyInst409.O28.type].schema
  implicit val iScO29: sttp.tapir.Schema[ManyInst409.O29.type] = KindlingsSchema.derived[ManyInst409.O29.type].schema
  implicit val iScO30: sttp.tapir.Schema[ManyInst409.O30.type] = KindlingsSchema.derived[ManyInst409.O30.type].schema
  implicit val iScO31: sttp.tapir.Schema[ManyInst409.O31.type] = KindlingsSchema.derived[ManyInst409.O31.type].schema
  implicit val iScO32: sttp.tapir.Schema[ManyInst409.O32.type] = KindlingsSchema.derived[ManyInst409.O32.type].schema
  implicit val iScO33: sttp.tapir.Schema[ManyInst409.O33.type] = KindlingsSchema.derived[ManyInst409.O33.type].schema
  implicit val iScO34: sttp.tapir.Schema[ManyInst409.O34.type] = KindlingsSchema.derived[ManyInst409.O34.type].schema
  implicit val iScO35: sttp.tapir.Schema[ManyInst409.O35.type] = KindlingsSchema.derived[ManyInst409.O35.type].schema
  implicit val iScO36: sttp.tapir.Schema[ManyInst409.O36.type] = KindlingsSchema.derived[ManyInst409.O36.type].schema
  implicit val iScO37: sttp.tapir.Schema[ManyInst409.O37.type] = KindlingsSchema.derived[ManyInst409.O37.type].schema
  implicit val iScO38: sttp.tapir.Schema[ManyInst409.O38.type] = KindlingsSchema.derived[ManyInst409.O38.type].schema
  implicit val iScO39: sttp.tapir.Schema[ManyInst409.O39.type] = KindlingsSchema.derived[ManyInst409.O39.type].schema
  implicit val iScO40: sttp.tapir.Schema[ManyInst409.O40.type] = KindlingsSchema.derived[ManyInst409.O40.type].schema
  implicit val iScO41: sttp.tapir.Schema[ManyInst409.O41.type] = KindlingsSchema.derived[ManyInst409.O41.type].schema
  implicit val iScO42: sttp.tapir.Schema[ManyInst409.O42.type] = KindlingsSchema.derived[ManyInst409.O42.type].schema
  implicit val iScO43: sttp.tapir.Schema[ManyInst409.O43.type] = KindlingsSchema.derived[ManyInst409.O43.type].schema
  implicit val iScO44: sttp.tapir.Schema[ManyInst409.O44.type] = KindlingsSchema.derived[ManyInst409.O44.type].schema
  implicit val iScO45: sttp.tapir.Schema[ManyInst409.O45.type] = KindlingsSchema.derived[ManyInst409.O45.type].schema
  implicit val iScO46: sttp.tapir.Schema[ManyInst409.O46.type] = KindlingsSchema.derived[ManyInst409.O46.type].schema
  implicit val iScO47: sttp.tapir.Schema[ManyInst409.O47.type] = KindlingsSchema.derived[ManyInst409.O47.type].schema
  implicit val iScO48: sttp.tapir.Schema[ManyInst409.O48.type] = KindlingsSchema.derived[ManyInst409.O48.type].schema
  implicit val iScO49: sttp.tapir.Schema[ManyInst409.O49.type] = KindlingsSchema.derived[ManyInst409.O49.type].schema
  implicit val iScO50: sttp.tapir.Schema[ManyInst409.O50.type] = KindlingsSchema.derived[ManyInst409.O50.type].schema
  implicit val iScO51: sttp.tapir.Schema[ManyInst409.O51.type] = KindlingsSchema.derived[ManyInst409.O51.type].schema
  implicit val iScO52: sttp.tapir.Schema[ManyInst409.O52.type] = KindlingsSchema.derived[ManyInst409.O52.type].schema
  implicit val iScO53: sttp.tapir.Schema[ManyInst409.O53.type] = KindlingsSchema.derived[ManyInst409.O53.type].schema
  implicit val iScO54: sttp.tapir.Schema[ManyInst409.O54.type] = KindlingsSchema.derived[ManyInst409.O54.type].schema
  implicit val iScO55: sttp.tapir.Schema[ManyInst409.O55.type] = KindlingsSchema.derived[ManyInst409.O55.type].schema
  implicit val iScO56: sttp.tapir.Schema[ManyInst409.O56.type] = KindlingsSchema.derived[ManyInst409.O56.type].schema
  implicit val iScO57: sttp.tapir.Schema[ManyInst409.O57.type] = KindlingsSchema.derived[ManyInst409.O57.type].schema
  implicit val iScO58: sttp.tapir.Schema[ManyInst409.O58.type] = KindlingsSchema.derived[ManyInst409.O58.type].schema
  implicit val iScO59: sttp.tapir.Schema[ManyInst409.O59.type] = KindlingsSchema.derived[ManyInst409.O59.type].schema
  implicit val iScO60: sttp.tapir.Schema[ManyInst409.O60.type] = KindlingsSchema.derived[ManyInst409.O60.type].schema
  implicit val iScO61: sttp.tapir.Schema[ManyInst409.O61.type] = KindlingsSchema.derived[ManyInst409.O61.type].schema
  implicit val iScO62: sttp.tapir.Schema[ManyInst409.O62.type] = KindlingsSchema.derived[ManyInst409.O62.type].schema
  implicit val iScO63: sttp.tapir.Schema[ManyInst409.O63.type] = KindlingsSchema.derived[ManyInst409.O63.type].schema
  implicit val iScO64: sttp.tapir.Schema[ManyInst409.O64.type] = KindlingsSchema.derived[ManyInst409.O64.type].schema
  implicit val iScO65: sttp.tapir.Schema[ManyInst409.O65.type] = KindlingsSchema.derived[ManyInst409.O65.type].schema
  implicit val iScO66: sttp.tapir.Schema[ManyInst409.O66.type] = KindlingsSchema.derived[ManyInst409.O66.type].schema
  implicit val iScO67: sttp.tapir.Schema[ManyInst409.O67.type] = KindlingsSchema.derived[ManyInst409.O67.type].schema
  implicit val iScO68: sttp.tapir.Schema[ManyInst409.O68.type] = KindlingsSchema.derived[ManyInst409.O68.type].schema
  implicit val iScO69: sttp.tapir.Schema[ManyInst409.O69.type] = KindlingsSchema.derived[ManyInst409.O69.type].schema
  implicit val iScO70: sttp.tapir.Schema[ManyInst409.O70.type] = KindlingsSchema.derived[ManyInst409.O70.type].schema
  implicit val iScO71: sttp.tapir.Schema[ManyInst409.O71.type] = KindlingsSchema.derived[ManyInst409.O71.type].schema
  implicit val iScO72: sttp.tapir.Schema[ManyInst409.O72.type] = KindlingsSchema.derived[ManyInst409.O72.type].schema
  implicit val iScO73: sttp.tapir.Schema[ManyInst409.O73.type] = KindlingsSchema.derived[ManyInst409.O73.type].schema
  implicit val iScO74: sttp.tapir.Schema[ManyInst409.O74.type] = KindlingsSchema.derived[ManyInst409.O74.type].schema
  implicit val iScO75: sttp.tapir.Schema[ManyInst409.O75.type] = KindlingsSchema.derived[ManyInst409.O75.type].schema
  implicit val iScO76: sttp.tapir.Schema[ManyInst409.O76.type] = KindlingsSchema.derived[ManyInst409.O76.type].schema
  implicit val iScO77: sttp.tapir.Schema[ManyInst409.O77.type] = KindlingsSchema.derived[ManyInst409.O77.type].schema
  implicit val iScO78: sttp.tapir.Schema[ManyInst409.O78.type] = KindlingsSchema.derived[ManyInst409.O78.type].schema
  implicit val iScO79: sttp.tapir.Schema[ManyInst409.O79.type] = KindlingsSchema.derived[ManyInst409.O79.type].schema
  implicit val iScO80: sttp.tapir.Schema[ManyInst409.O80.type] = KindlingsSchema.derived[ManyInst409.O80.type].schema
  implicit val iScO81: sttp.tapir.Schema[ManyInst409.O81.type] = KindlingsSchema.derived[ManyInst409.O81.type].schema
  implicit val iScO82: sttp.tapir.Schema[ManyInst409.O82.type] = KindlingsSchema.derived[ManyInst409.O82.type].schema
  implicit val iScO83: sttp.tapir.Schema[ManyInst409.O83.type] = KindlingsSchema.derived[ManyInst409.O83.type].schema
  implicit val iScO84: sttp.tapir.Schema[ManyInst409.O84.type] = KindlingsSchema.derived[ManyInst409.O84.type].schema
  implicit val iScO85: sttp.tapir.Schema[ManyInst409.O85.type] = KindlingsSchema.derived[ManyInst409.O85.type].schema
  implicit val iScO86: sttp.tapir.Schema[ManyInst409.O86.type] = KindlingsSchema.derived[ManyInst409.O86.type].schema
  implicit val iScO87: sttp.tapir.Schema[ManyInst409.O87.type] = KindlingsSchema.derived[ManyInst409.O87.type].schema
  implicit val iScO88: sttp.tapir.Schema[ManyInst409.O88.type] = KindlingsSchema.derived[ManyInst409.O88.type].schema
  implicit val iScO89: sttp.tapir.Schema[ManyInst409.O89.type] = KindlingsSchema.derived[ManyInst409.O89.type].schema
  implicit val iScO90: sttp.tapir.Schema[ManyInst409.O90.type] = KindlingsSchema.derived[ManyInst409.O90.type].schema
  implicit val iScO91: sttp.tapir.Schema[ManyInst409.O91.type] = KindlingsSchema.derived[ManyInst409.O91.type].schema
  implicit val iScO92: sttp.tapir.Schema[ManyInst409.O92.type] = KindlingsSchema.derived[ManyInst409.O92.type].schema
  implicit val iScO93: sttp.tapir.Schema[ManyInst409.O93.type] = KindlingsSchema.derived[ManyInst409.O93.type].schema
  implicit val iScO94: sttp.tapir.Schema[ManyInst409.O94.type] = KindlingsSchema.derived[ManyInst409.O94.type].schema
  implicit val iScO95: sttp.tapir.Schema[ManyInst409.O95.type] = KindlingsSchema.derived[ManyInst409.O95.type].schema
  implicit val iScO96: sttp.tapir.Schema[ManyInst409.O96.type] = KindlingsSchema.derived[ManyInst409.O96.type].schema
  implicit val iScO97: sttp.tapir.Schema[ManyInst409.O97.type] = KindlingsSchema.derived[ManyInst409.O97.type].schema
  implicit val iScO98: sttp.tapir.Schema[ManyInst409.O98.type] = KindlingsSchema.derived[ManyInst409.O98.type].schema
  implicit val iScO99: sttp.tapir.Schema[ManyInst409.O99.type] = KindlingsSchema.derived[ManyInst409.O99.type].schema
  implicit val iScO100: sttp.tapir.Schema[ManyInst409.O100.type] = KindlingsSchema.derived[ManyInst409.O100.type].schema
  implicit val iScO101: sttp.tapir.Schema[ManyInst409.O101.type] = KindlingsSchema.derived[ManyInst409.O101.type].schema
  implicit val iScO102: sttp.tapir.Schema[ManyInst409.O102.type] = KindlingsSchema.derived[ManyInst409.O102.type].schema
  implicit val iScO103: sttp.tapir.Schema[ManyInst409.O103.type] = KindlingsSchema.derived[ManyInst409.O103.type].schema
  implicit val iScO104: sttp.tapir.Schema[ManyInst409.O104.type] = KindlingsSchema.derived[ManyInst409.O104.type].schema
  implicit val iScO105: sttp.tapir.Schema[ManyInst409.O105.type] = KindlingsSchema.derived[ManyInst409.O105.type].schema
  implicit val iScO106: sttp.tapir.Schema[ManyInst409.O106.type] = KindlingsSchema.derived[ManyInst409.O106.type].schema
  implicit val iScO107: sttp.tapir.Schema[ManyInst409.O107.type] = KindlingsSchema.derived[ManyInst409.O107.type].schema
  implicit val iScO108: sttp.tapir.Schema[ManyInst409.O108.type] = KindlingsSchema.derived[ManyInst409.O108.type].schema
  implicit val iScO109: sttp.tapir.Schema[ManyInst409.O109.type] = KindlingsSchema.derived[ManyInst409.O109.type].schema
  implicit val iScO110: sttp.tapir.Schema[ManyInst409.O110.type] = KindlingsSchema.derived[ManyInst409.O110.type].schema
  implicit val iScO111: sttp.tapir.Schema[ManyInst409.O111.type] = KindlingsSchema.derived[ManyInst409.O111.type].schema
  implicit val iScO112: sttp.tapir.Schema[ManyInst409.O112.type] = KindlingsSchema.derived[ManyInst409.O112.type].schema
  implicit val iScO113: sttp.tapir.Schema[ManyInst409.O113.type] = KindlingsSchema.derived[ManyInst409.O113.type].schema
  implicit val iScO114: sttp.tapir.Schema[ManyInst409.O114.type] = KindlingsSchema.derived[ManyInst409.O114.type].schema
  implicit val iScO115: sttp.tapir.Schema[ManyInst409.O115.type] = KindlingsSchema.derived[ManyInst409.O115.type].schema
  implicit val iScO116: sttp.tapir.Schema[ManyInst409.O116.type] = KindlingsSchema.derived[ManyInst409.O116.type].schema
  implicit val iScO117: sttp.tapir.Schema[ManyInst409.O117.type] = KindlingsSchema.derived[ManyInst409.O117.type].schema
  implicit val iScO118: sttp.tapir.Schema[ManyInst409.O118.type] = KindlingsSchema.derived[ManyInst409.O118.type].schema
  implicit val iScO119: sttp.tapir.Schema[ManyInst409.O119.type] = KindlingsSchema.derived[ManyInst409.O119.type].schema
  implicit val iScO120: sttp.tapir.Schema[ManyInst409.O120.type] = KindlingsSchema.derived[ManyInst409.O120.type].schema
  implicit val iScO121: sttp.tapir.Schema[ManyInst409.O121.type] = KindlingsSchema.derived[ManyInst409.O121.type].schema
  implicit val iScO122: sttp.tapir.Schema[ManyInst409.O122.type] = KindlingsSchema.derived[ManyInst409.O122.type].schema
  implicit val iScO123: sttp.tapir.Schema[ManyInst409.O123.type] = KindlingsSchema.derived[ManyInst409.O123.type].schema
  implicit val iScO124: sttp.tapir.Schema[ManyInst409.O124.type] = KindlingsSchema.derived[ManyInst409.O124.type].schema
  implicit val iScO125: sttp.tapir.Schema[ManyInst409.O125.type] = KindlingsSchema.derived[ManyInst409.O125.type].schema
  implicit val iScO126: sttp.tapir.Schema[ManyInst409.O126.type] = KindlingsSchema.derived[ManyInst409.O126.type].schema
  implicit val iScO127: sttp.tapir.Schema[ManyInst409.O127.type] = KindlingsSchema.derived[ManyInst409.O127.type].schema
  implicit val iScO128: sttp.tapir.Schema[ManyInst409.O128.type] = KindlingsSchema.derived[ManyInst409.O128.type].schema
  implicit val iScO129: sttp.tapir.Schema[ManyInst409.O129.type] = KindlingsSchema.derived[ManyInst409.O129.type].schema
  implicit val iScO130: sttp.tapir.Schema[ManyInst409.O130.type] = KindlingsSchema.derived[ManyInst409.O130.type].schema
  implicit val iScO131: sttp.tapir.Schema[ManyInst409.O131.type] = KindlingsSchema.derived[ManyInst409.O131.type].schema
  implicit val iScO132: sttp.tapir.Schema[ManyInst409.O132.type] = KindlingsSchema.derived[ManyInst409.O132.type].schema
  implicit val iScO133: sttp.tapir.Schema[ManyInst409.O133.type] = KindlingsSchema.derived[ManyInst409.O133.type].schema
  implicit val iScO134: sttp.tapir.Schema[ManyInst409.O134.type] = KindlingsSchema.derived[ManyInst409.O134.type].schema
  implicit val iScO135: sttp.tapir.Schema[ManyInst409.O135.type] = KindlingsSchema.derived[ManyInst409.O135.type].schema
  implicit val iScO136: sttp.tapir.Schema[ManyInst409.O136.type] = KindlingsSchema.derived[ManyInst409.O136.type].schema
  implicit val iScO137: sttp.tapir.Schema[ManyInst409.O137.type] = KindlingsSchema.derived[ManyInst409.O137.type].schema
  implicit val iScO138: sttp.tapir.Schema[ManyInst409.O138.type] = KindlingsSchema.derived[ManyInst409.O138.type].schema
  implicit val iScO139: sttp.tapir.Schema[ManyInst409.O139.type] = KindlingsSchema.derived[ManyInst409.O139.type].schema
  implicit val iScO140: sttp.tapir.Schema[ManyInst409.O140.type] = KindlingsSchema.derived[ManyInst409.O140.type].schema
  implicit val iScO141: sttp.tapir.Schema[ManyInst409.O141.type] = KindlingsSchema.derived[ManyInst409.O141.type].schema
  implicit val iScO142: sttp.tapir.Schema[ManyInst409.O142.type] = KindlingsSchema.derived[ManyInst409.O142.type].schema
  implicit val iScO143: sttp.tapir.Schema[ManyInst409.O143.type] = KindlingsSchema.derived[ManyInst409.O143.type].schema
  implicit val iScO144: sttp.tapir.Schema[ManyInst409.O144.type] = KindlingsSchema.derived[ManyInst409.O144.type].schema
  implicit val iScO145: sttp.tapir.Schema[ManyInst409.O145.type] = KindlingsSchema.derived[ManyInst409.O145.type].schema
  implicit val iScO146: sttp.tapir.Schema[ManyInst409.O146.type] = KindlingsSchema.derived[ManyInst409.O146.type].schema
  implicit val iScO147: sttp.tapir.Schema[ManyInst409.O147.type] = KindlingsSchema.derived[ManyInst409.O147.type].schema
  implicit val iScO148: sttp.tapir.Schema[ManyInst409.O148.type] = KindlingsSchema.derived[ManyInst409.O148.type].schema
  implicit val iScO149: sttp.tapir.Schema[ManyInst409.O149.type] = KindlingsSchema.derived[ManyInst409.O149.type].schema
  implicit val iScO150: sttp.tapir.Schema[ManyInst409.O150.type] = KindlingsSchema.derived[ManyInst409.O150.type].schema
  implicit val iScO151: sttp.tapir.Schema[ManyInst409.O151.type] = KindlingsSchema.derived[ManyInst409.O151.type].schema
  implicit val iScO152: sttp.tapir.Schema[ManyInst409.O152.type] = KindlingsSchema.derived[ManyInst409.O152.type].schema
  implicit val iScO153: sttp.tapir.Schema[ManyInst409.O153.type] = KindlingsSchema.derived[ManyInst409.O153.type].schema
  implicit val iScO154: sttp.tapir.Schema[ManyInst409.O154.type] = KindlingsSchema.derived[ManyInst409.O154.type].schema
  implicit val iScO155: sttp.tapir.Schema[ManyInst409.O155.type] = KindlingsSchema.derived[ManyInst409.O155.type].schema
  implicit val iScO156: sttp.tapir.Schema[ManyInst409.O156.type] = KindlingsSchema.derived[ManyInst409.O156.type].schema
  implicit val iScO157: sttp.tapir.Schema[ManyInst409.O157.type] = KindlingsSchema.derived[ManyInst409.O157.type].schema
  implicit val iScO158: sttp.tapir.Schema[ManyInst409.O158.type] = KindlingsSchema.derived[ManyInst409.O158.type].schema
  implicit val iScO159: sttp.tapir.Schema[ManyInst409.O159.type] = KindlingsSchema.derived[ManyInst409.O159.type].schema
  implicit val iScO160: sttp.tapir.Schema[ManyInst409.O160.type] = KindlingsSchema.derived[ManyInst409.O160.type].schema
  implicit val iScO161: sttp.tapir.Schema[ManyInst409.O161.type] = KindlingsSchema.derived[ManyInst409.O161.type].schema
  implicit val iScO162: sttp.tapir.Schema[ManyInst409.O162.type] = KindlingsSchema.derived[ManyInst409.O162.type].schema
  implicit val iScO163: sttp.tapir.Schema[ManyInst409.O163.type] = KindlingsSchema.derived[ManyInst409.O163.type].schema
  implicit val iScO164: sttp.tapir.Schema[ManyInst409.O164.type] = KindlingsSchema.derived[ManyInst409.O164.type].schema
  implicit val iScO165: sttp.tapir.Schema[ManyInst409.O165.type] = KindlingsSchema.derived[ManyInst409.O165.type].schema
  implicit val iScO166: sttp.tapir.Schema[ManyInst409.O166.type] = KindlingsSchema.derived[ManyInst409.O166.type].schema
  implicit val iScO167: sttp.tapir.Schema[ManyInst409.O167.type] = KindlingsSchema.derived[ManyInst409.O167.type].schema
  implicit val iScO168: sttp.tapir.Schema[ManyInst409.O168.type] = KindlingsSchema.derived[ManyInst409.O168.type].schema
  implicit val iScO169: sttp.tapir.Schema[ManyInst409.O169.type] = KindlingsSchema.derived[ManyInst409.O169.type].schema
  implicit val iScO170: sttp.tapir.Schema[ManyInst409.O170.type] = KindlingsSchema.derived[ManyInst409.O170.type].schema
  implicit val iScO171: sttp.tapir.Schema[ManyInst409.O171.type] = KindlingsSchema.derived[ManyInst409.O171.type].schema
  implicit val iScO172: sttp.tapir.Schema[ManyInst409.O172.type] = KindlingsSchema.derived[ManyInst409.O172.type].schema
  implicit val iScO173: sttp.tapir.Schema[ManyInst409.O173.type] = KindlingsSchema.derived[ManyInst409.O173.type].schema
  implicit val iScO174: sttp.tapir.Schema[ManyInst409.O174.type] = KindlingsSchema.derived[ManyInst409.O174.type].schema
  implicit val iScO175: sttp.tapir.Schema[ManyInst409.O175.type] = KindlingsSchema.derived[ManyInst409.O175.type].schema
  implicit val iScO176: sttp.tapir.Schema[ManyInst409.O176.type] = KindlingsSchema.derived[ManyInst409.O176.type].schema
  implicit val iScO177: sttp.tapir.Schema[ManyInst409.O177.type] = KindlingsSchema.derived[ManyInst409.O177.type].schema
  implicit val iScO178: sttp.tapir.Schema[ManyInst409.O178.type] = KindlingsSchema.derived[ManyInst409.O178.type].schema
  implicit val iScO179: sttp.tapir.Schema[ManyInst409.O179.type] = KindlingsSchema.derived[ManyInst409.O179.type].schema
  implicit val iScO180: sttp.tapir.Schema[ManyInst409.O180.type] = KindlingsSchema.derived[ManyInst409.O180.type].schema
  implicit val iScO181: sttp.tapir.Schema[ManyInst409.O181.type] = KindlingsSchema.derived[ManyInst409.O181.type].schema
  implicit val iScO182: sttp.tapir.Schema[ManyInst409.O182.type] = KindlingsSchema.derived[ManyInst409.O182.type].schema
  implicit val iScO183: sttp.tapir.Schema[ManyInst409.O183.type] = KindlingsSchema.derived[ManyInst409.O183.type].schema
  implicit val iScO184: sttp.tapir.Schema[ManyInst409.O184.type] = KindlingsSchema.derived[ManyInst409.O184.type].schema
  implicit val iScO185: sttp.tapir.Schema[ManyInst409.O185.type] = KindlingsSchema.derived[ManyInst409.O185.type].schema
  implicit val iScO186: sttp.tapir.Schema[ManyInst409.O186.type] = KindlingsSchema.derived[ManyInst409.O186.type].schema
  implicit val iScO187: sttp.tapir.Schema[ManyInst409.O187.type] = KindlingsSchema.derived[ManyInst409.O187.type].schema
  implicit val iScO188: sttp.tapir.Schema[ManyInst409.O188.type] = KindlingsSchema.derived[ManyInst409.O188.type].schema
  implicit val iScO189: sttp.tapir.Schema[ManyInst409.O189.type] = KindlingsSchema.derived[ManyInst409.O189.type].schema
  implicit val iScO190: sttp.tapir.Schema[ManyInst409.O190.type] = KindlingsSchema.derived[ManyInst409.O190.type].schema
  implicit val iScO191: sttp.tapir.Schema[ManyInst409.O191.type] = KindlingsSchema.derived[ManyInst409.O191.type].schema
  implicit val iScO192: sttp.tapir.Schema[ManyInst409.O192.type] = KindlingsSchema.derived[ManyInst409.O192.type].schema
  implicit val iScO193: sttp.tapir.Schema[ManyInst409.O193.type] = KindlingsSchema.derived[ManyInst409.O193.type].schema
  implicit val iScO194: sttp.tapir.Schema[ManyInst409.O194.type] = KindlingsSchema.derived[ManyInst409.O194.type].schema
  implicit val iScO195: sttp.tapir.Schema[ManyInst409.O195.type] = KindlingsSchema.derived[ManyInst409.O195.type].schema
  implicit val iScO196: sttp.tapir.Schema[ManyInst409.O196.type] = KindlingsSchema.derived[ManyInst409.O196.type].schema
  implicit val iScO197: sttp.tapir.Schema[ManyInst409.O197.type] = KindlingsSchema.derived[ManyInst409.O197.type].schema
  implicit val iScO198: sttp.tapir.Schema[ManyInst409.O198.type] = KindlingsSchema.derived[ManyInst409.O198.type].schema
  implicit val iScO199: sttp.tapir.Schema[ManyInst409.O199.type] = KindlingsSchema.derived[ManyInst409.O199.type].schema
  implicit val iScO200: sttp.tapir.Schema[ManyInst409.O200.type] = KindlingsSchema.derived[ManyInst409.O200.type].schema
  implicit val iScO201: sttp.tapir.Schema[ManyInst409.O201.type] = KindlingsSchema.derived[ManyInst409.O201.type].schema
  implicit val iScO202: sttp.tapir.Schema[ManyInst409.O202.type] = KindlingsSchema.derived[ManyInst409.O202.type].schema
  implicit val iScO203: sttp.tapir.Schema[ManyInst409.O203.type] = KindlingsSchema.derived[ManyInst409.O203.type].schema
  implicit val iScO204: sttp.tapir.Schema[ManyInst409.O204.type] = KindlingsSchema.derived[ManyInst409.O204.type].schema
  implicit val iScO205: sttp.tapir.Schema[ManyInst409.O205.type] = KindlingsSchema.derived[ManyInst409.O205.type].schema
  implicit val iScO206: sttp.tapir.Schema[ManyInst409.O206.type] = KindlingsSchema.derived[ManyInst409.O206.type].schema
  implicit val iScO207: sttp.tapir.Schema[ManyInst409.O207.type] = KindlingsSchema.derived[ManyInst409.O207.type].schema
  implicit val iScO208: sttp.tapir.Schema[ManyInst409.O208.type] = KindlingsSchema.derived[ManyInst409.O208.type].schema
  implicit val iScO209: sttp.tapir.Schema[ManyInst409.O209.type] = KindlingsSchema.derived[ManyInst409.O209.type].schema
  implicit val iScO210: sttp.tapir.Schema[ManyInst409.O210.type] = KindlingsSchema.derived[ManyInst409.O210.type].schema
  implicit val iScO211: sttp.tapir.Schema[ManyInst409.O211.type] = KindlingsSchema.derived[ManyInst409.O211.type].schema
  implicit val iScO212: sttp.tapir.Schema[ManyInst409.O212.type] = KindlingsSchema.derived[ManyInst409.O212.type].schema
  implicit val iScO213: sttp.tapir.Schema[ManyInst409.O213.type] = KindlingsSchema.derived[ManyInst409.O213.type].schema
  implicit val iScO214: sttp.tapir.Schema[ManyInst409.O214.type] = KindlingsSchema.derived[ManyInst409.O214.type].schema
  implicit val iScO215: sttp.tapir.Schema[ManyInst409.O215.type] = KindlingsSchema.derived[ManyInst409.O215.type].schema
  implicit val iScO216: sttp.tapir.Schema[ManyInst409.O216.type] = KindlingsSchema.derived[ManyInst409.O216.type].schema
  implicit val iScO217: sttp.tapir.Schema[ManyInst409.O217.type] = KindlingsSchema.derived[ManyInst409.O217.type].schema
  implicit val iScO218: sttp.tapir.Schema[ManyInst409.O218.type] = KindlingsSchema.derived[ManyInst409.O218.type].schema
  implicit val iScO219: sttp.tapir.Schema[ManyInst409.O219.type] = KindlingsSchema.derived[ManyInst409.O219.type].schema
  implicit val iScO220: sttp.tapir.Schema[ManyInst409.O220.type] = KindlingsSchema.derived[ManyInst409.O220.type].schema
  implicit val iScO221: sttp.tapir.Schema[ManyInst409.O221.type] = KindlingsSchema.derived[ManyInst409.O221.type].schema
  implicit val iScO222: sttp.tapir.Schema[ManyInst409.O222.type] = KindlingsSchema.derived[ManyInst409.O222.type].schema
  implicit val iScO223: sttp.tapir.Schema[ManyInst409.O223.type] = KindlingsSchema.derived[ManyInst409.O223.type].schema
  implicit val iScO224: sttp.tapir.Schema[ManyInst409.O224.type] = KindlingsSchema.derived[ManyInst409.O224.type].schema
  implicit val iScO225: sttp.tapir.Schema[ManyInst409.O225.type] = KindlingsSchema.derived[ManyInst409.O225.type].schema
  implicit val iScO226: sttp.tapir.Schema[ManyInst409.O226.type] = KindlingsSchema.derived[ManyInst409.O226.type].schema
  implicit val iScO227: sttp.tapir.Schema[ManyInst409.O227.type] = KindlingsSchema.derived[ManyInst409.O227.type].schema
  implicit val iScO228: sttp.tapir.Schema[ManyInst409.O228.type] = KindlingsSchema.derived[ManyInst409.O228.type].schema
  implicit val iScO229: sttp.tapir.Schema[ManyInst409.O229.type] = KindlingsSchema.derived[ManyInst409.O229.type].schema
  implicit val iScO230: sttp.tapir.Schema[ManyInst409.O230.type] = KindlingsSchema.derived[ManyInst409.O230.type].schema
  implicit val iScO231: sttp.tapir.Schema[ManyInst409.O231.type] = KindlingsSchema.derived[ManyInst409.O231.type].schema
  implicit val iScO232: sttp.tapir.Schema[ManyInst409.O232.type] = KindlingsSchema.derived[ManyInst409.O232.type].schema
  implicit val iScO233: sttp.tapir.Schema[ManyInst409.O233.type] = KindlingsSchema.derived[ManyInst409.O233.type].schema
  implicit val iScO234: sttp.tapir.Schema[ManyInst409.O234.type] = KindlingsSchema.derived[ManyInst409.O234.type].schema
  implicit val iScO235: sttp.tapir.Schema[ManyInst409.O235.type] = KindlingsSchema.derived[ManyInst409.O235.type].schema
  implicit val iScO236: sttp.tapir.Schema[ManyInst409.O236.type] = KindlingsSchema.derived[ManyInst409.O236.type].schema
  implicit val iScO237: sttp.tapir.Schema[ManyInst409.O237.type] = KindlingsSchema.derived[ManyInst409.O237.type].schema
  implicit val iScO238: sttp.tapir.Schema[ManyInst409.O238.type] = KindlingsSchema.derived[ManyInst409.O238.type].schema
  implicit val iScO239: sttp.tapir.Schema[ManyInst409.O239.type] = KindlingsSchema.derived[ManyInst409.O239.type].schema
  implicit val iScO240: sttp.tapir.Schema[ManyInst409.O240.type] = KindlingsSchema.derived[ManyInst409.O240.type].schema
  implicit val iScO241: sttp.tapir.Schema[ManyInst409.O241.type] = KindlingsSchema.derived[ManyInst409.O241.type].schema
  implicit val iScO242: sttp.tapir.Schema[ManyInst409.O242.type] = KindlingsSchema.derived[ManyInst409.O242.type].schema
  implicit val iScO243: sttp.tapir.Schema[ManyInst409.O243.type] = KindlingsSchema.derived[ManyInst409.O243.type].schema
  implicit val iScO244: sttp.tapir.Schema[ManyInst409.O244.type] = KindlingsSchema.derived[ManyInst409.O244.type].schema
  implicit val iScO245: sttp.tapir.Schema[ManyInst409.O245.type] = KindlingsSchema.derived[ManyInst409.O245.type].schema
  implicit val iScO246: sttp.tapir.Schema[ManyInst409.O246.type] = KindlingsSchema.derived[ManyInst409.O246.type].schema
  implicit val iScO247: sttp.tapir.Schema[ManyInst409.O247.type] = KindlingsSchema.derived[ManyInst409.O247.type].schema
  implicit val iScO248: sttp.tapir.Schema[ManyInst409.O248.type] = KindlingsSchema.derived[ManyInst409.O248.type].schema
  implicit val iScO249: sttp.tapir.Schema[ManyInst409.O249.type] = KindlingsSchema.derived[ManyInst409.O249.type].schema
  implicit val iScO250: sttp.tapir.Schema[ManyInst409.O250.type] = KindlingsSchema.derived[ManyInst409.O250.type].schema
  implicit val iScO251: sttp.tapir.Schema[ManyInst409.O251.type] = KindlingsSchema.derived[ManyInst409.O251.type].schema
}
