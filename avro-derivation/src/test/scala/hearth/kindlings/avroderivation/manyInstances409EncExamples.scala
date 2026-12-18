package hearth.kindlings.avroderivation

// Issue #409: a sealed trait of 257 subtypes (K1 = an empty case class, Oi = case objects), each with an instance of its own.
// Plain, mechanically generated source. The instances of the whole trait are derived in files of their own (the Scala 3
// typer's stack use grows with the number of subtypes, and the repository builds with -Xss4M).

sealed trait ManyInst409Enc
object ManyInst409Enc {
  final case class K1() extends ManyInst409Enc
  case object O1 extends ManyInst409Enc
  case object O2 extends ManyInst409Enc
  case object O3 extends ManyInst409Enc
  case object O4 extends ManyInst409Enc
  case object O5 extends ManyInst409Enc
  case object O6 extends ManyInst409Enc
  case object O7 extends ManyInst409Enc
  case object O8 extends ManyInst409Enc
  case object O9 extends ManyInst409Enc
  case object O10 extends ManyInst409Enc
  case object O11 extends ManyInst409Enc
  case object O12 extends ManyInst409Enc
  case object O13 extends ManyInst409Enc
  case object O14 extends ManyInst409Enc
  case object O15 extends ManyInst409Enc
  case object O16 extends ManyInst409Enc
  case object O17 extends ManyInst409Enc
  case object O18 extends ManyInst409Enc
  case object O19 extends ManyInst409Enc
  case object O20 extends ManyInst409Enc
  case object O21 extends ManyInst409Enc
  case object O22 extends ManyInst409Enc
  case object O23 extends ManyInst409Enc
  case object O24 extends ManyInst409Enc
  case object O25 extends ManyInst409Enc
  case object O26 extends ManyInst409Enc
  case object O27 extends ManyInst409Enc
  case object O28 extends ManyInst409Enc
  case object O29 extends ManyInst409Enc
  case object O30 extends ManyInst409Enc
  case object O31 extends ManyInst409Enc
  case object O32 extends ManyInst409Enc
  case object O33 extends ManyInst409Enc
  case object O34 extends ManyInst409Enc
  case object O35 extends ManyInst409Enc
  case object O36 extends ManyInst409Enc
  case object O37 extends ManyInst409Enc
  case object O38 extends ManyInst409Enc
  case object O39 extends ManyInst409Enc
  case object O40 extends ManyInst409Enc
  case object O41 extends ManyInst409Enc
  case object O42 extends ManyInst409Enc
  case object O43 extends ManyInst409Enc
  case object O44 extends ManyInst409Enc
  case object O45 extends ManyInst409Enc
  case object O46 extends ManyInst409Enc
  case object O47 extends ManyInst409Enc
  case object O48 extends ManyInst409Enc
  case object O49 extends ManyInst409Enc
  case object O50 extends ManyInst409Enc
  case object O51 extends ManyInst409Enc
  case object O52 extends ManyInst409Enc
  case object O53 extends ManyInst409Enc
  case object O54 extends ManyInst409Enc
  case object O55 extends ManyInst409Enc
  case object O56 extends ManyInst409Enc
  case object O57 extends ManyInst409Enc
  case object O58 extends ManyInst409Enc
  case object O59 extends ManyInst409Enc
  case object O60 extends ManyInst409Enc
  case object O61 extends ManyInst409Enc
  case object O62 extends ManyInst409Enc
  case object O63 extends ManyInst409Enc
  case object O64 extends ManyInst409Enc
  case object O65 extends ManyInst409Enc
  case object O66 extends ManyInst409Enc
  case object O67 extends ManyInst409Enc
  case object O68 extends ManyInst409Enc
  case object O69 extends ManyInst409Enc
  case object O70 extends ManyInst409Enc
  case object O71 extends ManyInst409Enc
  case object O72 extends ManyInst409Enc
  case object O73 extends ManyInst409Enc
  case object O74 extends ManyInst409Enc
  case object O75 extends ManyInst409Enc
  case object O76 extends ManyInst409Enc
  case object O77 extends ManyInst409Enc
  case object O78 extends ManyInst409Enc
  case object O79 extends ManyInst409Enc
  case object O80 extends ManyInst409Enc
  case object O81 extends ManyInst409Enc
  case object O82 extends ManyInst409Enc
  case object O83 extends ManyInst409Enc
  case object O84 extends ManyInst409Enc
  case object O85 extends ManyInst409Enc
  case object O86 extends ManyInst409Enc
  case object O87 extends ManyInst409Enc
  case object O88 extends ManyInst409Enc
  case object O89 extends ManyInst409Enc
  case object O90 extends ManyInst409Enc
  case object O91 extends ManyInst409Enc
  case object O92 extends ManyInst409Enc
  case object O93 extends ManyInst409Enc
  case object O94 extends ManyInst409Enc
  case object O95 extends ManyInst409Enc
  case object O96 extends ManyInst409Enc
  case object O97 extends ManyInst409Enc
  case object O98 extends ManyInst409Enc
  case object O99 extends ManyInst409Enc
  case object O100 extends ManyInst409Enc
  case object O101 extends ManyInst409Enc
  case object O102 extends ManyInst409Enc
  case object O103 extends ManyInst409Enc
  case object O104 extends ManyInst409Enc
  case object O105 extends ManyInst409Enc
  case object O106 extends ManyInst409Enc
  case object O107 extends ManyInst409Enc
  case object O108 extends ManyInst409Enc
  case object O109 extends ManyInst409Enc
  case object O110 extends ManyInst409Enc
  case object O111 extends ManyInst409Enc
  case object O112 extends ManyInst409Enc
  case object O113 extends ManyInst409Enc
  case object O114 extends ManyInst409Enc
  case object O115 extends ManyInst409Enc
  case object O116 extends ManyInst409Enc
  case object O117 extends ManyInst409Enc
  case object O118 extends ManyInst409Enc
  case object O119 extends ManyInst409Enc
  case object O120 extends ManyInst409Enc
  case object O121 extends ManyInst409Enc
  case object O122 extends ManyInst409Enc
  case object O123 extends ManyInst409Enc
  case object O124 extends ManyInst409Enc
  case object O125 extends ManyInst409Enc
  case object O126 extends ManyInst409Enc
  case object O127 extends ManyInst409Enc
  case object O128 extends ManyInst409Enc
  case object O129 extends ManyInst409Enc
  case object O130 extends ManyInst409Enc
  case object O131 extends ManyInst409Enc
  case object O132 extends ManyInst409Enc
  case object O133 extends ManyInst409Enc
  case object O134 extends ManyInst409Enc
  case object O135 extends ManyInst409Enc
  case object O136 extends ManyInst409Enc
  case object O137 extends ManyInst409Enc
  case object O138 extends ManyInst409Enc
  case object O139 extends ManyInst409Enc
  case object O140 extends ManyInst409Enc
  case object O141 extends ManyInst409Enc
  case object O142 extends ManyInst409Enc
  case object O143 extends ManyInst409Enc
  case object O144 extends ManyInst409Enc
  case object O145 extends ManyInst409Enc
  case object O146 extends ManyInst409Enc
  case object O147 extends ManyInst409Enc
  case object O148 extends ManyInst409Enc
  case object O149 extends ManyInst409Enc
  case object O150 extends ManyInst409Enc
  case object O151 extends ManyInst409Enc
  case object O152 extends ManyInst409Enc
  case object O153 extends ManyInst409Enc
  case object O154 extends ManyInst409Enc
  case object O155 extends ManyInst409Enc
  case object O156 extends ManyInst409Enc
  case object O157 extends ManyInst409Enc
  case object O158 extends ManyInst409Enc
  case object O159 extends ManyInst409Enc
  case object O160 extends ManyInst409Enc
  case object O161 extends ManyInst409Enc
  case object O162 extends ManyInst409Enc
  case object O163 extends ManyInst409Enc
  case object O164 extends ManyInst409Enc
  case object O165 extends ManyInst409Enc
  case object O166 extends ManyInst409Enc
  case object O167 extends ManyInst409Enc
  case object O168 extends ManyInst409Enc
  case object O169 extends ManyInst409Enc
  case object O170 extends ManyInst409Enc
  case object O171 extends ManyInst409Enc
  case object O172 extends ManyInst409Enc
  case object O173 extends ManyInst409Enc
  case object O174 extends ManyInst409Enc
  case object O175 extends ManyInst409Enc
  case object O176 extends ManyInst409Enc
  case object O177 extends ManyInst409Enc
  case object O178 extends ManyInst409Enc
  case object O179 extends ManyInst409Enc
  case object O180 extends ManyInst409Enc
  case object O181 extends ManyInst409Enc
  case object O182 extends ManyInst409Enc
  case object O183 extends ManyInst409Enc
  case object O184 extends ManyInst409Enc
  case object O185 extends ManyInst409Enc
  case object O186 extends ManyInst409Enc
  case object O187 extends ManyInst409Enc
  case object O188 extends ManyInst409Enc
  case object O189 extends ManyInst409Enc
  case object O190 extends ManyInst409Enc
  case object O191 extends ManyInst409Enc
  case object O192 extends ManyInst409Enc
  case object O193 extends ManyInst409Enc
  case object O194 extends ManyInst409Enc
  case object O195 extends ManyInst409Enc
  case object O196 extends ManyInst409Enc
  case object O197 extends ManyInst409Enc
  case object O198 extends ManyInst409Enc
  case object O199 extends ManyInst409Enc
  case object O200 extends ManyInst409Enc
  case object O201 extends ManyInst409Enc
  case object O202 extends ManyInst409Enc
  case object O203 extends ManyInst409Enc
  case object O204 extends ManyInst409Enc
  case object O205 extends ManyInst409Enc
  case object O206 extends ManyInst409Enc
  case object O207 extends ManyInst409Enc
  case object O208 extends ManyInst409Enc
  case object O209 extends ManyInst409Enc
  case object O210 extends ManyInst409Enc
  case object O211 extends ManyInst409Enc
  case object O212 extends ManyInst409Enc
  case object O213 extends ManyInst409Enc
  case object O214 extends ManyInst409Enc
  case object O215 extends ManyInst409Enc
  case object O216 extends ManyInst409Enc
  case object O217 extends ManyInst409Enc
  case object O218 extends ManyInst409Enc
  case object O219 extends ManyInst409Enc
  case object O220 extends ManyInst409Enc
  case object O221 extends ManyInst409Enc
  case object O222 extends ManyInst409Enc
  case object O223 extends ManyInst409Enc
  case object O224 extends ManyInst409Enc
  case object O225 extends ManyInst409Enc
  case object O226 extends ManyInst409Enc
  case object O227 extends ManyInst409Enc
  case object O228 extends ManyInst409Enc
  case object O229 extends ManyInst409Enc
  case object O230 extends ManyInst409Enc
  case object O231 extends ManyInst409Enc
  case object O232 extends ManyInst409Enc
  case object O233 extends ManyInst409Enc
  case object O234 extends ManyInst409Enc
  case object O235 extends ManyInst409Enc
  case object O236 extends ManyInst409Enc
  case object O237 extends ManyInst409Enc
  case object O238 extends ManyInst409Enc
  case object O239 extends ManyInst409Enc
  case object O240 extends ManyInst409Enc
  case object O241 extends ManyInst409Enc
  case object O242 extends ManyInst409Enc
  case object O243 extends ManyInst409Enc
  case object O244 extends ManyInst409Enc
  case object O245 extends ManyInst409Enc
  case object O246 extends ManyInst409Enc
  case object O247 extends ManyInst409Enc
  case object O248 extends ManyInst409Enc
  case object O249 extends ManyInst409Enc
  case object O250 extends ManyInst409Enc
  case object O251 extends ManyInst409Enc
  implicit val iEncK1: AvroEncoder[ManyInst409Enc.K1] = AvroEncoder.derived[ManyInst409Enc.K1]
  implicit val iEncO1: AvroEncoder[ManyInst409Enc.O1.type] = AvroEncoder.derived[ManyInst409Enc.O1.type]
  implicit val iEncO2: AvroEncoder[ManyInst409Enc.O2.type] = AvroEncoder.derived[ManyInst409Enc.O2.type]
  implicit val iEncO3: AvroEncoder[ManyInst409Enc.O3.type] = AvroEncoder.derived[ManyInst409Enc.O3.type]
  implicit val iEncO4: AvroEncoder[ManyInst409Enc.O4.type] = AvroEncoder.derived[ManyInst409Enc.O4.type]
  implicit val iEncO5: AvroEncoder[ManyInst409Enc.O5.type] = AvroEncoder.derived[ManyInst409Enc.O5.type]
  implicit val iEncO6: AvroEncoder[ManyInst409Enc.O6.type] = AvroEncoder.derived[ManyInst409Enc.O6.type]
  implicit val iEncO7: AvroEncoder[ManyInst409Enc.O7.type] = AvroEncoder.derived[ManyInst409Enc.O7.type]
  implicit val iEncO8: AvroEncoder[ManyInst409Enc.O8.type] = AvroEncoder.derived[ManyInst409Enc.O8.type]
  implicit val iEncO9: AvroEncoder[ManyInst409Enc.O9.type] = AvroEncoder.derived[ManyInst409Enc.O9.type]
  implicit val iEncO10: AvroEncoder[ManyInst409Enc.O10.type] = AvroEncoder.derived[ManyInst409Enc.O10.type]
  implicit val iEncO11: AvroEncoder[ManyInst409Enc.O11.type] = AvroEncoder.derived[ManyInst409Enc.O11.type]
  implicit val iEncO12: AvroEncoder[ManyInst409Enc.O12.type] = AvroEncoder.derived[ManyInst409Enc.O12.type]
  implicit val iEncO13: AvroEncoder[ManyInst409Enc.O13.type] = AvroEncoder.derived[ManyInst409Enc.O13.type]
  implicit val iEncO14: AvroEncoder[ManyInst409Enc.O14.type] = AvroEncoder.derived[ManyInst409Enc.O14.type]
  implicit val iEncO15: AvroEncoder[ManyInst409Enc.O15.type] = AvroEncoder.derived[ManyInst409Enc.O15.type]
  implicit val iEncO16: AvroEncoder[ManyInst409Enc.O16.type] = AvroEncoder.derived[ManyInst409Enc.O16.type]
  implicit val iEncO17: AvroEncoder[ManyInst409Enc.O17.type] = AvroEncoder.derived[ManyInst409Enc.O17.type]
  implicit val iEncO18: AvroEncoder[ManyInst409Enc.O18.type] = AvroEncoder.derived[ManyInst409Enc.O18.type]
  implicit val iEncO19: AvroEncoder[ManyInst409Enc.O19.type] = AvroEncoder.derived[ManyInst409Enc.O19.type]
  implicit val iEncO20: AvroEncoder[ManyInst409Enc.O20.type] = AvroEncoder.derived[ManyInst409Enc.O20.type]
  implicit val iEncO21: AvroEncoder[ManyInst409Enc.O21.type] = AvroEncoder.derived[ManyInst409Enc.O21.type]
  implicit val iEncO22: AvroEncoder[ManyInst409Enc.O22.type] = AvroEncoder.derived[ManyInst409Enc.O22.type]
  implicit val iEncO23: AvroEncoder[ManyInst409Enc.O23.type] = AvroEncoder.derived[ManyInst409Enc.O23.type]
  implicit val iEncO24: AvroEncoder[ManyInst409Enc.O24.type] = AvroEncoder.derived[ManyInst409Enc.O24.type]
  implicit val iEncO25: AvroEncoder[ManyInst409Enc.O25.type] = AvroEncoder.derived[ManyInst409Enc.O25.type]
  implicit val iEncO26: AvroEncoder[ManyInst409Enc.O26.type] = AvroEncoder.derived[ManyInst409Enc.O26.type]
  implicit val iEncO27: AvroEncoder[ManyInst409Enc.O27.type] = AvroEncoder.derived[ManyInst409Enc.O27.type]
  implicit val iEncO28: AvroEncoder[ManyInst409Enc.O28.type] = AvroEncoder.derived[ManyInst409Enc.O28.type]
  implicit val iEncO29: AvroEncoder[ManyInst409Enc.O29.type] = AvroEncoder.derived[ManyInst409Enc.O29.type]
  implicit val iEncO30: AvroEncoder[ManyInst409Enc.O30.type] = AvroEncoder.derived[ManyInst409Enc.O30.type]
  implicit val iEncO31: AvroEncoder[ManyInst409Enc.O31.type] = AvroEncoder.derived[ManyInst409Enc.O31.type]
  implicit val iEncO32: AvroEncoder[ManyInst409Enc.O32.type] = AvroEncoder.derived[ManyInst409Enc.O32.type]
  implicit val iEncO33: AvroEncoder[ManyInst409Enc.O33.type] = AvroEncoder.derived[ManyInst409Enc.O33.type]
  implicit val iEncO34: AvroEncoder[ManyInst409Enc.O34.type] = AvroEncoder.derived[ManyInst409Enc.O34.type]
  implicit val iEncO35: AvroEncoder[ManyInst409Enc.O35.type] = AvroEncoder.derived[ManyInst409Enc.O35.type]
  implicit val iEncO36: AvroEncoder[ManyInst409Enc.O36.type] = AvroEncoder.derived[ManyInst409Enc.O36.type]
  implicit val iEncO37: AvroEncoder[ManyInst409Enc.O37.type] = AvroEncoder.derived[ManyInst409Enc.O37.type]
  implicit val iEncO38: AvroEncoder[ManyInst409Enc.O38.type] = AvroEncoder.derived[ManyInst409Enc.O38.type]
  implicit val iEncO39: AvroEncoder[ManyInst409Enc.O39.type] = AvroEncoder.derived[ManyInst409Enc.O39.type]
  implicit val iEncO40: AvroEncoder[ManyInst409Enc.O40.type] = AvroEncoder.derived[ManyInst409Enc.O40.type]
  implicit val iEncO41: AvroEncoder[ManyInst409Enc.O41.type] = AvroEncoder.derived[ManyInst409Enc.O41.type]
  implicit val iEncO42: AvroEncoder[ManyInst409Enc.O42.type] = AvroEncoder.derived[ManyInst409Enc.O42.type]
  implicit val iEncO43: AvroEncoder[ManyInst409Enc.O43.type] = AvroEncoder.derived[ManyInst409Enc.O43.type]
  implicit val iEncO44: AvroEncoder[ManyInst409Enc.O44.type] = AvroEncoder.derived[ManyInst409Enc.O44.type]
  implicit val iEncO45: AvroEncoder[ManyInst409Enc.O45.type] = AvroEncoder.derived[ManyInst409Enc.O45.type]
  implicit val iEncO46: AvroEncoder[ManyInst409Enc.O46.type] = AvroEncoder.derived[ManyInst409Enc.O46.type]
  implicit val iEncO47: AvroEncoder[ManyInst409Enc.O47.type] = AvroEncoder.derived[ManyInst409Enc.O47.type]
  implicit val iEncO48: AvroEncoder[ManyInst409Enc.O48.type] = AvroEncoder.derived[ManyInst409Enc.O48.type]
  implicit val iEncO49: AvroEncoder[ManyInst409Enc.O49.type] = AvroEncoder.derived[ManyInst409Enc.O49.type]
  implicit val iEncO50: AvroEncoder[ManyInst409Enc.O50.type] = AvroEncoder.derived[ManyInst409Enc.O50.type]
  implicit val iEncO51: AvroEncoder[ManyInst409Enc.O51.type] = AvroEncoder.derived[ManyInst409Enc.O51.type]
  implicit val iEncO52: AvroEncoder[ManyInst409Enc.O52.type] = AvroEncoder.derived[ManyInst409Enc.O52.type]
  implicit val iEncO53: AvroEncoder[ManyInst409Enc.O53.type] = AvroEncoder.derived[ManyInst409Enc.O53.type]
  implicit val iEncO54: AvroEncoder[ManyInst409Enc.O54.type] = AvroEncoder.derived[ManyInst409Enc.O54.type]
  implicit val iEncO55: AvroEncoder[ManyInst409Enc.O55.type] = AvroEncoder.derived[ManyInst409Enc.O55.type]
  implicit val iEncO56: AvroEncoder[ManyInst409Enc.O56.type] = AvroEncoder.derived[ManyInst409Enc.O56.type]
  implicit val iEncO57: AvroEncoder[ManyInst409Enc.O57.type] = AvroEncoder.derived[ManyInst409Enc.O57.type]
  implicit val iEncO58: AvroEncoder[ManyInst409Enc.O58.type] = AvroEncoder.derived[ManyInst409Enc.O58.type]
  implicit val iEncO59: AvroEncoder[ManyInst409Enc.O59.type] = AvroEncoder.derived[ManyInst409Enc.O59.type]
  implicit val iEncO60: AvroEncoder[ManyInst409Enc.O60.type] = AvroEncoder.derived[ManyInst409Enc.O60.type]
  implicit val iEncO61: AvroEncoder[ManyInst409Enc.O61.type] = AvroEncoder.derived[ManyInst409Enc.O61.type]
  implicit val iEncO62: AvroEncoder[ManyInst409Enc.O62.type] = AvroEncoder.derived[ManyInst409Enc.O62.type]
  implicit val iEncO63: AvroEncoder[ManyInst409Enc.O63.type] = AvroEncoder.derived[ManyInst409Enc.O63.type]
  implicit val iEncO64: AvroEncoder[ManyInst409Enc.O64.type] = AvroEncoder.derived[ManyInst409Enc.O64.type]
  implicit val iEncO65: AvroEncoder[ManyInst409Enc.O65.type] = AvroEncoder.derived[ManyInst409Enc.O65.type]
  implicit val iEncO66: AvroEncoder[ManyInst409Enc.O66.type] = AvroEncoder.derived[ManyInst409Enc.O66.type]
  implicit val iEncO67: AvroEncoder[ManyInst409Enc.O67.type] = AvroEncoder.derived[ManyInst409Enc.O67.type]
  implicit val iEncO68: AvroEncoder[ManyInst409Enc.O68.type] = AvroEncoder.derived[ManyInst409Enc.O68.type]
  implicit val iEncO69: AvroEncoder[ManyInst409Enc.O69.type] = AvroEncoder.derived[ManyInst409Enc.O69.type]
  implicit val iEncO70: AvroEncoder[ManyInst409Enc.O70.type] = AvroEncoder.derived[ManyInst409Enc.O70.type]
  implicit val iEncO71: AvroEncoder[ManyInst409Enc.O71.type] = AvroEncoder.derived[ManyInst409Enc.O71.type]
  implicit val iEncO72: AvroEncoder[ManyInst409Enc.O72.type] = AvroEncoder.derived[ManyInst409Enc.O72.type]
  implicit val iEncO73: AvroEncoder[ManyInst409Enc.O73.type] = AvroEncoder.derived[ManyInst409Enc.O73.type]
  implicit val iEncO74: AvroEncoder[ManyInst409Enc.O74.type] = AvroEncoder.derived[ManyInst409Enc.O74.type]
  implicit val iEncO75: AvroEncoder[ManyInst409Enc.O75.type] = AvroEncoder.derived[ManyInst409Enc.O75.type]
  implicit val iEncO76: AvroEncoder[ManyInst409Enc.O76.type] = AvroEncoder.derived[ManyInst409Enc.O76.type]
  implicit val iEncO77: AvroEncoder[ManyInst409Enc.O77.type] = AvroEncoder.derived[ManyInst409Enc.O77.type]
  implicit val iEncO78: AvroEncoder[ManyInst409Enc.O78.type] = AvroEncoder.derived[ManyInst409Enc.O78.type]
  implicit val iEncO79: AvroEncoder[ManyInst409Enc.O79.type] = AvroEncoder.derived[ManyInst409Enc.O79.type]
  implicit val iEncO80: AvroEncoder[ManyInst409Enc.O80.type] = AvroEncoder.derived[ManyInst409Enc.O80.type]
  implicit val iEncO81: AvroEncoder[ManyInst409Enc.O81.type] = AvroEncoder.derived[ManyInst409Enc.O81.type]
  implicit val iEncO82: AvroEncoder[ManyInst409Enc.O82.type] = AvroEncoder.derived[ManyInst409Enc.O82.type]
  implicit val iEncO83: AvroEncoder[ManyInst409Enc.O83.type] = AvroEncoder.derived[ManyInst409Enc.O83.type]
  implicit val iEncO84: AvroEncoder[ManyInst409Enc.O84.type] = AvroEncoder.derived[ManyInst409Enc.O84.type]
  implicit val iEncO85: AvroEncoder[ManyInst409Enc.O85.type] = AvroEncoder.derived[ManyInst409Enc.O85.type]
  implicit val iEncO86: AvroEncoder[ManyInst409Enc.O86.type] = AvroEncoder.derived[ManyInst409Enc.O86.type]
  implicit val iEncO87: AvroEncoder[ManyInst409Enc.O87.type] = AvroEncoder.derived[ManyInst409Enc.O87.type]
  implicit val iEncO88: AvroEncoder[ManyInst409Enc.O88.type] = AvroEncoder.derived[ManyInst409Enc.O88.type]
  implicit val iEncO89: AvroEncoder[ManyInst409Enc.O89.type] = AvroEncoder.derived[ManyInst409Enc.O89.type]
  implicit val iEncO90: AvroEncoder[ManyInst409Enc.O90.type] = AvroEncoder.derived[ManyInst409Enc.O90.type]
  implicit val iEncO91: AvroEncoder[ManyInst409Enc.O91.type] = AvroEncoder.derived[ManyInst409Enc.O91.type]
  implicit val iEncO92: AvroEncoder[ManyInst409Enc.O92.type] = AvroEncoder.derived[ManyInst409Enc.O92.type]
  implicit val iEncO93: AvroEncoder[ManyInst409Enc.O93.type] = AvroEncoder.derived[ManyInst409Enc.O93.type]
  implicit val iEncO94: AvroEncoder[ManyInst409Enc.O94.type] = AvroEncoder.derived[ManyInst409Enc.O94.type]
  implicit val iEncO95: AvroEncoder[ManyInst409Enc.O95.type] = AvroEncoder.derived[ManyInst409Enc.O95.type]
  implicit val iEncO96: AvroEncoder[ManyInst409Enc.O96.type] = AvroEncoder.derived[ManyInst409Enc.O96.type]
  implicit val iEncO97: AvroEncoder[ManyInst409Enc.O97.type] = AvroEncoder.derived[ManyInst409Enc.O97.type]
  implicit val iEncO98: AvroEncoder[ManyInst409Enc.O98.type] = AvroEncoder.derived[ManyInst409Enc.O98.type]
  implicit val iEncO99: AvroEncoder[ManyInst409Enc.O99.type] = AvroEncoder.derived[ManyInst409Enc.O99.type]
  implicit val iEncO100: AvroEncoder[ManyInst409Enc.O100.type] = AvroEncoder.derived[ManyInst409Enc.O100.type]
  implicit val iEncO101: AvroEncoder[ManyInst409Enc.O101.type] = AvroEncoder.derived[ManyInst409Enc.O101.type]
  implicit val iEncO102: AvroEncoder[ManyInst409Enc.O102.type] = AvroEncoder.derived[ManyInst409Enc.O102.type]
  implicit val iEncO103: AvroEncoder[ManyInst409Enc.O103.type] = AvroEncoder.derived[ManyInst409Enc.O103.type]
  implicit val iEncO104: AvroEncoder[ManyInst409Enc.O104.type] = AvroEncoder.derived[ManyInst409Enc.O104.type]
  implicit val iEncO105: AvroEncoder[ManyInst409Enc.O105.type] = AvroEncoder.derived[ManyInst409Enc.O105.type]
  implicit val iEncO106: AvroEncoder[ManyInst409Enc.O106.type] = AvroEncoder.derived[ManyInst409Enc.O106.type]
  implicit val iEncO107: AvroEncoder[ManyInst409Enc.O107.type] = AvroEncoder.derived[ManyInst409Enc.O107.type]
  implicit val iEncO108: AvroEncoder[ManyInst409Enc.O108.type] = AvroEncoder.derived[ManyInst409Enc.O108.type]
  implicit val iEncO109: AvroEncoder[ManyInst409Enc.O109.type] = AvroEncoder.derived[ManyInst409Enc.O109.type]
  implicit val iEncO110: AvroEncoder[ManyInst409Enc.O110.type] = AvroEncoder.derived[ManyInst409Enc.O110.type]
  implicit val iEncO111: AvroEncoder[ManyInst409Enc.O111.type] = AvroEncoder.derived[ManyInst409Enc.O111.type]
  implicit val iEncO112: AvroEncoder[ManyInst409Enc.O112.type] = AvroEncoder.derived[ManyInst409Enc.O112.type]
  implicit val iEncO113: AvroEncoder[ManyInst409Enc.O113.type] = AvroEncoder.derived[ManyInst409Enc.O113.type]
  implicit val iEncO114: AvroEncoder[ManyInst409Enc.O114.type] = AvroEncoder.derived[ManyInst409Enc.O114.type]
  implicit val iEncO115: AvroEncoder[ManyInst409Enc.O115.type] = AvroEncoder.derived[ManyInst409Enc.O115.type]
  implicit val iEncO116: AvroEncoder[ManyInst409Enc.O116.type] = AvroEncoder.derived[ManyInst409Enc.O116.type]
  implicit val iEncO117: AvroEncoder[ManyInst409Enc.O117.type] = AvroEncoder.derived[ManyInst409Enc.O117.type]
  implicit val iEncO118: AvroEncoder[ManyInst409Enc.O118.type] = AvroEncoder.derived[ManyInst409Enc.O118.type]
  implicit val iEncO119: AvroEncoder[ManyInst409Enc.O119.type] = AvroEncoder.derived[ManyInst409Enc.O119.type]
  implicit val iEncO120: AvroEncoder[ManyInst409Enc.O120.type] = AvroEncoder.derived[ManyInst409Enc.O120.type]
  implicit val iEncO121: AvroEncoder[ManyInst409Enc.O121.type] = AvroEncoder.derived[ManyInst409Enc.O121.type]
  implicit val iEncO122: AvroEncoder[ManyInst409Enc.O122.type] = AvroEncoder.derived[ManyInst409Enc.O122.type]
  implicit val iEncO123: AvroEncoder[ManyInst409Enc.O123.type] = AvroEncoder.derived[ManyInst409Enc.O123.type]
  implicit val iEncO124: AvroEncoder[ManyInst409Enc.O124.type] = AvroEncoder.derived[ManyInst409Enc.O124.type]
  implicit val iEncO125: AvroEncoder[ManyInst409Enc.O125.type] = AvroEncoder.derived[ManyInst409Enc.O125.type]
  implicit val iEncO126: AvroEncoder[ManyInst409Enc.O126.type] = AvroEncoder.derived[ManyInst409Enc.O126.type]
  implicit val iEncO127: AvroEncoder[ManyInst409Enc.O127.type] = AvroEncoder.derived[ManyInst409Enc.O127.type]
  implicit val iEncO128: AvroEncoder[ManyInst409Enc.O128.type] = AvroEncoder.derived[ManyInst409Enc.O128.type]
  implicit val iEncO129: AvroEncoder[ManyInst409Enc.O129.type] = AvroEncoder.derived[ManyInst409Enc.O129.type]
  implicit val iEncO130: AvroEncoder[ManyInst409Enc.O130.type] = AvroEncoder.derived[ManyInst409Enc.O130.type]
  implicit val iEncO131: AvroEncoder[ManyInst409Enc.O131.type] = AvroEncoder.derived[ManyInst409Enc.O131.type]
  implicit val iEncO132: AvroEncoder[ManyInst409Enc.O132.type] = AvroEncoder.derived[ManyInst409Enc.O132.type]
  implicit val iEncO133: AvroEncoder[ManyInst409Enc.O133.type] = AvroEncoder.derived[ManyInst409Enc.O133.type]
  implicit val iEncO134: AvroEncoder[ManyInst409Enc.O134.type] = AvroEncoder.derived[ManyInst409Enc.O134.type]
  implicit val iEncO135: AvroEncoder[ManyInst409Enc.O135.type] = AvroEncoder.derived[ManyInst409Enc.O135.type]
  implicit val iEncO136: AvroEncoder[ManyInst409Enc.O136.type] = AvroEncoder.derived[ManyInst409Enc.O136.type]
  implicit val iEncO137: AvroEncoder[ManyInst409Enc.O137.type] = AvroEncoder.derived[ManyInst409Enc.O137.type]
  implicit val iEncO138: AvroEncoder[ManyInst409Enc.O138.type] = AvroEncoder.derived[ManyInst409Enc.O138.type]
  implicit val iEncO139: AvroEncoder[ManyInst409Enc.O139.type] = AvroEncoder.derived[ManyInst409Enc.O139.type]
  implicit val iEncO140: AvroEncoder[ManyInst409Enc.O140.type] = AvroEncoder.derived[ManyInst409Enc.O140.type]
  implicit val iEncO141: AvroEncoder[ManyInst409Enc.O141.type] = AvroEncoder.derived[ManyInst409Enc.O141.type]
  implicit val iEncO142: AvroEncoder[ManyInst409Enc.O142.type] = AvroEncoder.derived[ManyInst409Enc.O142.type]
  implicit val iEncO143: AvroEncoder[ManyInst409Enc.O143.type] = AvroEncoder.derived[ManyInst409Enc.O143.type]
  implicit val iEncO144: AvroEncoder[ManyInst409Enc.O144.type] = AvroEncoder.derived[ManyInst409Enc.O144.type]
  implicit val iEncO145: AvroEncoder[ManyInst409Enc.O145.type] = AvroEncoder.derived[ManyInst409Enc.O145.type]
  implicit val iEncO146: AvroEncoder[ManyInst409Enc.O146.type] = AvroEncoder.derived[ManyInst409Enc.O146.type]
  implicit val iEncO147: AvroEncoder[ManyInst409Enc.O147.type] = AvroEncoder.derived[ManyInst409Enc.O147.type]
  implicit val iEncO148: AvroEncoder[ManyInst409Enc.O148.type] = AvroEncoder.derived[ManyInst409Enc.O148.type]
  implicit val iEncO149: AvroEncoder[ManyInst409Enc.O149.type] = AvroEncoder.derived[ManyInst409Enc.O149.type]
  implicit val iEncO150: AvroEncoder[ManyInst409Enc.O150.type] = AvroEncoder.derived[ManyInst409Enc.O150.type]
  implicit val iEncO151: AvroEncoder[ManyInst409Enc.O151.type] = AvroEncoder.derived[ManyInst409Enc.O151.type]
  implicit val iEncO152: AvroEncoder[ManyInst409Enc.O152.type] = AvroEncoder.derived[ManyInst409Enc.O152.type]
  implicit val iEncO153: AvroEncoder[ManyInst409Enc.O153.type] = AvroEncoder.derived[ManyInst409Enc.O153.type]
  implicit val iEncO154: AvroEncoder[ManyInst409Enc.O154.type] = AvroEncoder.derived[ManyInst409Enc.O154.type]
  implicit val iEncO155: AvroEncoder[ManyInst409Enc.O155.type] = AvroEncoder.derived[ManyInst409Enc.O155.type]
  implicit val iEncO156: AvroEncoder[ManyInst409Enc.O156.type] = AvroEncoder.derived[ManyInst409Enc.O156.type]
  implicit val iEncO157: AvroEncoder[ManyInst409Enc.O157.type] = AvroEncoder.derived[ManyInst409Enc.O157.type]
  implicit val iEncO158: AvroEncoder[ManyInst409Enc.O158.type] = AvroEncoder.derived[ManyInst409Enc.O158.type]
  implicit val iEncO159: AvroEncoder[ManyInst409Enc.O159.type] = AvroEncoder.derived[ManyInst409Enc.O159.type]
  implicit val iEncO160: AvroEncoder[ManyInst409Enc.O160.type] = AvroEncoder.derived[ManyInst409Enc.O160.type]
  implicit val iEncO161: AvroEncoder[ManyInst409Enc.O161.type] = AvroEncoder.derived[ManyInst409Enc.O161.type]
  implicit val iEncO162: AvroEncoder[ManyInst409Enc.O162.type] = AvroEncoder.derived[ManyInst409Enc.O162.type]
  implicit val iEncO163: AvroEncoder[ManyInst409Enc.O163.type] = AvroEncoder.derived[ManyInst409Enc.O163.type]
  implicit val iEncO164: AvroEncoder[ManyInst409Enc.O164.type] = AvroEncoder.derived[ManyInst409Enc.O164.type]
  implicit val iEncO165: AvroEncoder[ManyInst409Enc.O165.type] = AvroEncoder.derived[ManyInst409Enc.O165.type]
  implicit val iEncO166: AvroEncoder[ManyInst409Enc.O166.type] = AvroEncoder.derived[ManyInst409Enc.O166.type]
  implicit val iEncO167: AvroEncoder[ManyInst409Enc.O167.type] = AvroEncoder.derived[ManyInst409Enc.O167.type]
  implicit val iEncO168: AvroEncoder[ManyInst409Enc.O168.type] = AvroEncoder.derived[ManyInst409Enc.O168.type]
  implicit val iEncO169: AvroEncoder[ManyInst409Enc.O169.type] = AvroEncoder.derived[ManyInst409Enc.O169.type]
  implicit val iEncO170: AvroEncoder[ManyInst409Enc.O170.type] = AvroEncoder.derived[ManyInst409Enc.O170.type]
  implicit val iEncO171: AvroEncoder[ManyInst409Enc.O171.type] = AvroEncoder.derived[ManyInst409Enc.O171.type]
  implicit val iEncO172: AvroEncoder[ManyInst409Enc.O172.type] = AvroEncoder.derived[ManyInst409Enc.O172.type]
  implicit val iEncO173: AvroEncoder[ManyInst409Enc.O173.type] = AvroEncoder.derived[ManyInst409Enc.O173.type]
  implicit val iEncO174: AvroEncoder[ManyInst409Enc.O174.type] = AvroEncoder.derived[ManyInst409Enc.O174.type]
  implicit val iEncO175: AvroEncoder[ManyInst409Enc.O175.type] = AvroEncoder.derived[ManyInst409Enc.O175.type]
  implicit val iEncO176: AvroEncoder[ManyInst409Enc.O176.type] = AvroEncoder.derived[ManyInst409Enc.O176.type]
  implicit val iEncO177: AvroEncoder[ManyInst409Enc.O177.type] = AvroEncoder.derived[ManyInst409Enc.O177.type]
  implicit val iEncO178: AvroEncoder[ManyInst409Enc.O178.type] = AvroEncoder.derived[ManyInst409Enc.O178.type]
  implicit val iEncO179: AvroEncoder[ManyInst409Enc.O179.type] = AvroEncoder.derived[ManyInst409Enc.O179.type]
  implicit val iEncO180: AvroEncoder[ManyInst409Enc.O180.type] = AvroEncoder.derived[ManyInst409Enc.O180.type]
  implicit val iEncO181: AvroEncoder[ManyInst409Enc.O181.type] = AvroEncoder.derived[ManyInst409Enc.O181.type]
  implicit val iEncO182: AvroEncoder[ManyInst409Enc.O182.type] = AvroEncoder.derived[ManyInst409Enc.O182.type]
  implicit val iEncO183: AvroEncoder[ManyInst409Enc.O183.type] = AvroEncoder.derived[ManyInst409Enc.O183.type]
  implicit val iEncO184: AvroEncoder[ManyInst409Enc.O184.type] = AvroEncoder.derived[ManyInst409Enc.O184.type]
  implicit val iEncO185: AvroEncoder[ManyInst409Enc.O185.type] = AvroEncoder.derived[ManyInst409Enc.O185.type]
  implicit val iEncO186: AvroEncoder[ManyInst409Enc.O186.type] = AvroEncoder.derived[ManyInst409Enc.O186.type]
  implicit val iEncO187: AvroEncoder[ManyInst409Enc.O187.type] = AvroEncoder.derived[ManyInst409Enc.O187.type]
  implicit val iEncO188: AvroEncoder[ManyInst409Enc.O188.type] = AvroEncoder.derived[ManyInst409Enc.O188.type]
  implicit val iEncO189: AvroEncoder[ManyInst409Enc.O189.type] = AvroEncoder.derived[ManyInst409Enc.O189.type]
  implicit val iEncO190: AvroEncoder[ManyInst409Enc.O190.type] = AvroEncoder.derived[ManyInst409Enc.O190.type]
  implicit val iEncO191: AvroEncoder[ManyInst409Enc.O191.type] = AvroEncoder.derived[ManyInst409Enc.O191.type]
  implicit val iEncO192: AvroEncoder[ManyInst409Enc.O192.type] = AvroEncoder.derived[ManyInst409Enc.O192.type]
  implicit val iEncO193: AvroEncoder[ManyInst409Enc.O193.type] = AvroEncoder.derived[ManyInst409Enc.O193.type]
  implicit val iEncO194: AvroEncoder[ManyInst409Enc.O194.type] = AvroEncoder.derived[ManyInst409Enc.O194.type]
  implicit val iEncO195: AvroEncoder[ManyInst409Enc.O195.type] = AvroEncoder.derived[ManyInst409Enc.O195.type]
  implicit val iEncO196: AvroEncoder[ManyInst409Enc.O196.type] = AvroEncoder.derived[ManyInst409Enc.O196.type]
  implicit val iEncO197: AvroEncoder[ManyInst409Enc.O197.type] = AvroEncoder.derived[ManyInst409Enc.O197.type]
  implicit val iEncO198: AvroEncoder[ManyInst409Enc.O198.type] = AvroEncoder.derived[ManyInst409Enc.O198.type]
  implicit val iEncO199: AvroEncoder[ManyInst409Enc.O199.type] = AvroEncoder.derived[ManyInst409Enc.O199.type]
  implicit val iEncO200: AvroEncoder[ManyInst409Enc.O200.type] = AvroEncoder.derived[ManyInst409Enc.O200.type]
  implicit val iEncO201: AvroEncoder[ManyInst409Enc.O201.type] = AvroEncoder.derived[ManyInst409Enc.O201.type]
  implicit val iEncO202: AvroEncoder[ManyInst409Enc.O202.type] = AvroEncoder.derived[ManyInst409Enc.O202.type]
  implicit val iEncO203: AvroEncoder[ManyInst409Enc.O203.type] = AvroEncoder.derived[ManyInst409Enc.O203.type]
  implicit val iEncO204: AvroEncoder[ManyInst409Enc.O204.type] = AvroEncoder.derived[ManyInst409Enc.O204.type]
  implicit val iEncO205: AvroEncoder[ManyInst409Enc.O205.type] = AvroEncoder.derived[ManyInst409Enc.O205.type]
  implicit val iEncO206: AvroEncoder[ManyInst409Enc.O206.type] = AvroEncoder.derived[ManyInst409Enc.O206.type]
  implicit val iEncO207: AvroEncoder[ManyInst409Enc.O207.type] = AvroEncoder.derived[ManyInst409Enc.O207.type]
  implicit val iEncO208: AvroEncoder[ManyInst409Enc.O208.type] = AvroEncoder.derived[ManyInst409Enc.O208.type]
  implicit val iEncO209: AvroEncoder[ManyInst409Enc.O209.type] = AvroEncoder.derived[ManyInst409Enc.O209.type]
  implicit val iEncO210: AvroEncoder[ManyInst409Enc.O210.type] = AvroEncoder.derived[ManyInst409Enc.O210.type]
  implicit val iEncO211: AvroEncoder[ManyInst409Enc.O211.type] = AvroEncoder.derived[ManyInst409Enc.O211.type]
  implicit val iEncO212: AvroEncoder[ManyInst409Enc.O212.type] = AvroEncoder.derived[ManyInst409Enc.O212.type]
  implicit val iEncO213: AvroEncoder[ManyInst409Enc.O213.type] = AvroEncoder.derived[ManyInst409Enc.O213.type]
  implicit val iEncO214: AvroEncoder[ManyInst409Enc.O214.type] = AvroEncoder.derived[ManyInst409Enc.O214.type]
  implicit val iEncO215: AvroEncoder[ManyInst409Enc.O215.type] = AvroEncoder.derived[ManyInst409Enc.O215.type]
  implicit val iEncO216: AvroEncoder[ManyInst409Enc.O216.type] = AvroEncoder.derived[ManyInst409Enc.O216.type]
  implicit val iEncO217: AvroEncoder[ManyInst409Enc.O217.type] = AvroEncoder.derived[ManyInst409Enc.O217.type]
  implicit val iEncO218: AvroEncoder[ManyInst409Enc.O218.type] = AvroEncoder.derived[ManyInst409Enc.O218.type]
  implicit val iEncO219: AvroEncoder[ManyInst409Enc.O219.type] = AvroEncoder.derived[ManyInst409Enc.O219.type]
  implicit val iEncO220: AvroEncoder[ManyInst409Enc.O220.type] = AvroEncoder.derived[ManyInst409Enc.O220.type]
  implicit val iEncO221: AvroEncoder[ManyInst409Enc.O221.type] = AvroEncoder.derived[ManyInst409Enc.O221.type]
  implicit val iEncO222: AvroEncoder[ManyInst409Enc.O222.type] = AvroEncoder.derived[ManyInst409Enc.O222.type]
  implicit val iEncO223: AvroEncoder[ManyInst409Enc.O223.type] = AvroEncoder.derived[ManyInst409Enc.O223.type]
  implicit val iEncO224: AvroEncoder[ManyInst409Enc.O224.type] = AvroEncoder.derived[ManyInst409Enc.O224.type]
  implicit val iEncO225: AvroEncoder[ManyInst409Enc.O225.type] = AvroEncoder.derived[ManyInst409Enc.O225.type]
  implicit val iEncO226: AvroEncoder[ManyInst409Enc.O226.type] = AvroEncoder.derived[ManyInst409Enc.O226.type]
  implicit val iEncO227: AvroEncoder[ManyInst409Enc.O227.type] = AvroEncoder.derived[ManyInst409Enc.O227.type]
  implicit val iEncO228: AvroEncoder[ManyInst409Enc.O228.type] = AvroEncoder.derived[ManyInst409Enc.O228.type]
  implicit val iEncO229: AvroEncoder[ManyInst409Enc.O229.type] = AvroEncoder.derived[ManyInst409Enc.O229.type]
  implicit val iEncO230: AvroEncoder[ManyInst409Enc.O230.type] = AvroEncoder.derived[ManyInst409Enc.O230.type]
  implicit val iEncO231: AvroEncoder[ManyInst409Enc.O231.type] = AvroEncoder.derived[ManyInst409Enc.O231.type]
  implicit val iEncO232: AvroEncoder[ManyInst409Enc.O232.type] = AvroEncoder.derived[ManyInst409Enc.O232.type]
  implicit val iEncO233: AvroEncoder[ManyInst409Enc.O233.type] = AvroEncoder.derived[ManyInst409Enc.O233.type]
  implicit val iEncO234: AvroEncoder[ManyInst409Enc.O234.type] = AvroEncoder.derived[ManyInst409Enc.O234.type]
  implicit val iEncO235: AvroEncoder[ManyInst409Enc.O235.type] = AvroEncoder.derived[ManyInst409Enc.O235.type]
  implicit val iEncO236: AvroEncoder[ManyInst409Enc.O236.type] = AvroEncoder.derived[ManyInst409Enc.O236.type]
  implicit val iEncO237: AvroEncoder[ManyInst409Enc.O237.type] = AvroEncoder.derived[ManyInst409Enc.O237.type]
  implicit val iEncO238: AvroEncoder[ManyInst409Enc.O238.type] = AvroEncoder.derived[ManyInst409Enc.O238.type]
  implicit val iEncO239: AvroEncoder[ManyInst409Enc.O239.type] = AvroEncoder.derived[ManyInst409Enc.O239.type]
  implicit val iEncO240: AvroEncoder[ManyInst409Enc.O240.type] = AvroEncoder.derived[ManyInst409Enc.O240.type]
  implicit val iEncO241: AvroEncoder[ManyInst409Enc.O241.type] = AvroEncoder.derived[ManyInst409Enc.O241.type]
  implicit val iEncO242: AvroEncoder[ManyInst409Enc.O242.type] = AvroEncoder.derived[ManyInst409Enc.O242.type]
  implicit val iEncO243: AvroEncoder[ManyInst409Enc.O243.type] = AvroEncoder.derived[ManyInst409Enc.O243.type]
  implicit val iEncO244: AvroEncoder[ManyInst409Enc.O244.type] = AvroEncoder.derived[ManyInst409Enc.O244.type]
  implicit val iEncO245: AvroEncoder[ManyInst409Enc.O245.type] = AvroEncoder.derived[ManyInst409Enc.O245.type]
  implicit val iEncO246: AvroEncoder[ManyInst409Enc.O246.type] = AvroEncoder.derived[ManyInst409Enc.O246.type]
  implicit val iEncO247: AvroEncoder[ManyInst409Enc.O247.type] = AvroEncoder.derived[ManyInst409Enc.O247.type]
  implicit val iEncO248: AvroEncoder[ManyInst409Enc.O248.type] = AvroEncoder.derived[ManyInst409Enc.O248.type]
  implicit val iEncO249: AvroEncoder[ManyInst409Enc.O249.type] = AvroEncoder.derived[ManyInst409Enc.O249.type]
  implicit val iEncO250: AvroEncoder[ManyInst409Enc.O250.type] = AvroEncoder.derived[ManyInst409Enc.O250.type]
  implicit val iEncO251: AvroEncoder[ManyInst409Enc.O251.type] = AvroEncoder.derived[ManyInst409Enc.O251.type]
}
