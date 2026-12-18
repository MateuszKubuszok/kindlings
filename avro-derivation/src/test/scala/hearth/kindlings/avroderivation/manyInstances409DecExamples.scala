package hearth.kindlings.avroderivation

// Issue #409: a sealed trait of 257 subtypes (K1 = an empty case class, Oi = case objects), each with an instance of its own.
// Plain, mechanically generated source. The instances of the whole trait are derived in files of their own (the Scala 3
// typer's stack use grows with the number of subtypes, and the repository builds with -Xss4M).

sealed trait ManyInst409Dec
object ManyInst409Dec {
  final case class K1() extends ManyInst409Dec
  case object O1 extends ManyInst409Dec
  case object O2 extends ManyInst409Dec
  case object O3 extends ManyInst409Dec
  case object O4 extends ManyInst409Dec
  case object O5 extends ManyInst409Dec
  case object O6 extends ManyInst409Dec
  case object O7 extends ManyInst409Dec
  case object O8 extends ManyInst409Dec
  case object O9 extends ManyInst409Dec
  case object O10 extends ManyInst409Dec
  case object O11 extends ManyInst409Dec
  case object O12 extends ManyInst409Dec
  case object O13 extends ManyInst409Dec
  case object O14 extends ManyInst409Dec
  case object O15 extends ManyInst409Dec
  case object O16 extends ManyInst409Dec
  case object O17 extends ManyInst409Dec
  case object O18 extends ManyInst409Dec
  case object O19 extends ManyInst409Dec
  case object O20 extends ManyInst409Dec
  case object O21 extends ManyInst409Dec
  case object O22 extends ManyInst409Dec
  case object O23 extends ManyInst409Dec
  case object O24 extends ManyInst409Dec
  case object O25 extends ManyInst409Dec
  case object O26 extends ManyInst409Dec
  case object O27 extends ManyInst409Dec
  case object O28 extends ManyInst409Dec
  case object O29 extends ManyInst409Dec
  case object O30 extends ManyInst409Dec
  case object O31 extends ManyInst409Dec
  case object O32 extends ManyInst409Dec
  case object O33 extends ManyInst409Dec
  case object O34 extends ManyInst409Dec
  case object O35 extends ManyInst409Dec
  case object O36 extends ManyInst409Dec
  case object O37 extends ManyInst409Dec
  case object O38 extends ManyInst409Dec
  case object O39 extends ManyInst409Dec
  case object O40 extends ManyInst409Dec
  case object O41 extends ManyInst409Dec
  case object O42 extends ManyInst409Dec
  case object O43 extends ManyInst409Dec
  case object O44 extends ManyInst409Dec
  case object O45 extends ManyInst409Dec
  case object O46 extends ManyInst409Dec
  case object O47 extends ManyInst409Dec
  case object O48 extends ManyInst409Dec
  case object O49 extends ManyInst409Dec
  case object O50 extends ManyInst409Dec
  case object O51 extends ManyInst409Dec
  case object O52 extends ManyInst409Dec
  case object O53 extends ManyInst409Dec
  case object O54 extends ManyInst409Dec
  case object O55 extends ManyInst409Dec
  case object O56 extends ManyInst409Dec
  case object O57 extends ManyInst409Dec
  case object O58 extends ManyInst409Dec
  case object O59 extends ManyInst409Dec
  case object O60 extends ManyInst409Dec
  case object O61 extends ManyInst409Dec
  case object O62 extends ManyInst409Dec
  case object O63 extends ManyInst409Dec
  case object O64 extends ManyInst409Dec
  case object O65 extends ManyInst409Dec
  case object O66 extends ManyInst409Dec
  case object O67 extends ManyInst409Dec
  case object O68 extends ManyInst409Dec
  case object O69 extends ManyInst409Dec
  case object O70 extends ManyInst409Dec
  case object O71 extends ManyInst409Dec
  case object O72 extends ManyInst409Dec
  case object O73 extends ManyInst409Dec
  case object O74 extends ManyInst409Dec
  case object O75 extends ManyInst409Dec
  case object O76 extends ManyInst409Dec
  case object O77 extends ManyInst409Dec
  case object O78 extends ManyInst409Dec
  case object O79 extends ManyInst409Dec
  case object O80 extends ManyInst409Dec
  case object O81 extends ManyInst409Dec
  case object O82 extends ManyInst409Dec
  case object O83 extends ManyInst409Dec
  case object O84 extends ManyInst409Dec
  case object O85 extends ManyInst409Dec
  case object O86 extends ManyInst409Dec
  case object O87 extends ManyInst409Dec
  case object O88 extends ManyInst409Dec
  case object O89 extends ManyInst409Dec
  case object O90 extends ManyInst409Dec
  case object O91 extends ManyInst409Dec
  case object O92 extends ManyInst409Dec
  case object O93 extends ManyInst409Dec
  case object O94 extends ManyInst409Dec
  case object O95 extends ManyInst409Dec
  case object O96 extends ManyInst409Dec
  case object O97 extends ManyInst409Dec
  case object O98 extends ManyInst409Dec
  case object O99 extends ManyInst409Dec
  case object O100 extends ManyInst409Dec
  case object O101 extends ManyInst409Dec
  case object O102 extends ManyInst409Dec
  case object O103 extends ManyInst409Dec
  case object O104 extends ManyInst409Dec
  case object O105 extends ManyInst409Dec
  case object O106 extends ManyInst409Dec
  case object O107 extends ManyInst409Dec
  case object O108 extends ManyInst409Dec
  case object O109 extends ManyInst409Dec
  case object O110 extends ManyInst409Dec
  case object O111 extends ManyInst409Dec
  case object O112 extends ManyInst409Dec
  case object O113 extends ManyInst409Dec
  case object O114 extends ManyInst409Dec
  case object O115 extends ManyInst409Dec
  case object O116 extends ManyInst409Dec
  case object O117 extends ManyInst409Dec
  case object O118 extends ManyInst409Dec
  case object O119 extends ManyInst409Dec
  case object O120 extends ManyInst409Dec
  case object O121 extends ManyInst409Dec
  case object O122 extends ManyInst409Dec
  case object O123 extends ManyInst409Dec
  case object O124 extends ManyInst409Dec
  case object O125 extends ManyInst409Dec
  case object O126 extends ManyInst409Dec
  case object O127 extends ManyInst409Dec
  case object O128 extends ManyInst409Dec
  case object O129 extends ManyInst409Dec
  case object O130 extends ManyInst409Dec
  case object O131 extends ManyInst409Dec
  case object O132 extends ManyInst409Dec
  case object O133 extends ManyInst409Dec
  case object O134 extends ManyInst409Dec
  case object O135 extends ManyInst409Dec
  case object O136 extends ManyInst409Dec
  case object O137 extends ManyInst409Dec
  case object O138 extends ManyInst409Dec
  case object O139 extends ManyInst409Dec
  case object O140 extends ManyInst409Dec
  case object O141 extends ManyInst409Dec
  case object O142 extends ManyInst409Dec
  case object O143 extends ManyInst409Dec
  case object O144 extends ManyInst409Dec
  case object O145 extends ManyInst409Dec
  case object O146 extends ManyInst409Dec
  case object O147 extends ManyInst409Dec
  case object O148 extends ManyInst409Dec
  case object O149 extends ManyInst409Dec
  case object O150 extends ManyInst409Dec
  case object O151 extends ManyInst409Dec
  case object O152 extends ManyInst409Dec
  case object O153 extends ManyInst409Dec
  case object O154 extends ManyInst409Dec
  case object O155 extends ManyInst409Dec
  case object O156 extends ManyInst409Dec
  case object O157 extends ManyInst409Dec
  case object O158 extends ManyInst409Dec
  case object O159 extends ManyInst409Dec
  case object O160 extends ManyInst409Dec
  case object O161 extends ManyInst409Dec
  case object O162 extends ManyInst409Dec
  case object O163 extends ManyInst409Dec
  case object O164 extends ManyInst409Dec
  case object O165 extends ManyInst409Dec
  case object O166 extends ManyInst409Dec
  case object O167 extends ManyInst409Dec
  case object O168 extends ManyInst409Dec
  case object O169 extends ManyInst409Dec
  case object O170 extends ManyInst409Dec
  case object O171 extends ManyInst409Dec
  case object O172 extends ManyInst409Dec
  case object O173 extends ManyInst409Dec
  case object O174 extends ManyInst409Dec
  case object O175 extends ManyInst409Dec
  case object O176 extends ManyInst409Dec
  case object O177 extends ManyInst409Dec
  case object O178 extends ManyInst409Dec
  case object O179 extends ManyInst409Dec
  case object O180 extends ManyInst409Dec
  case object O181 extends ManyInst409Dec
  case object O182 extends ManyInst409Dec
  case object O183 extends ManyInst409Dec
  case object O184 extends ManyInst409Dec
  case object O185 extends ManyInst409Dec
  case object O186 extends ManyInst409Dec
  case object O187 extends ManyInst409Dec
  case object O188 extends ManyInst409Dec
  case object O189 extends ManyInst409Dec
  case object O190 extends ManyInst409Dec
  case object O191 extends ManyInst409Dec
  case object O192 extends ManyInst409Dec
  case object O193 extends ManyInst409Dec
  case object O194 extends ManyInst409Dec
  case object O195 extends ManyInst409Dec
  case object O196 extends ManyInst409Dec
  case object O197 extends ManyInst409Dec
  case object O198 extends ManyInst409Dec
  case object O199 extends ManyInst409Dec
  case object O200 extends ManyInst409Dec
  case object O201 extends ManyInst409Dec
  case object O202 extends ManyInst409Dec
  case object O203 extends ManyInst409Dec
  case object O204 extends ManyInst409Dec
  case object O205 extends ManyInst409Dec
  case object O206 extends ManyInst409Dec
  case object O207 extends ManyInst409Dec
  case object O208 extends ManyInst409Dec
  case object O209 extends ManyInst409Dec
  case object O210 extends ManyInst409Dec
  case object O211 extends ManyInst409Dec
  case object O212 extends ManyInst409Dec
  case object O213 extends ManyInst409Dec
  case object O214 extends ManyInst409Dec
  case object O215 extends ManyInst409Dec
  case object O216 extends ManyInst409Dec
  case object O217 extends ManyInst409Dec
  case object O218 extends ManyInst409Dec
  case object O219 extends ManyInst409Dec
  case object O220 extends ManyInst409Dec
  case object O221 extends ManyInst409Dec
  case object O222 extends ManyInst409Dec
  case object O223 extends ManyInst409Dec
  case object O224 extends ManyInst409Dec
  case object O225 extends ManyInst409Dec
  case object O226 extends ManyInst409Dec
  case object O227 extends ManyInst409Dec
  case object O228 extends ManyInst409Dec
  case object O229 extends ManyInst409Dec
  case object O230 extends ManyInst409Dec
  case object O231 extends ManyInst409Dec
  case object O232 extends ManyInst409Dec
  case object O233 extends ManyInst409Dec
  case object O234 extends ManyInst409Dec
  case object O235 extends ManyInst409Dec
  case object O236 extends ManyInst409Dec
  case object O237 extends ManyInst409Dec
  case object O238 extends ManyInst409Dec
  case object O239 extends ManyInst409Dec
  case object O240 extends ManyInst409Dec
  case object O241 extends ManyInst409Dec
  case object O242 extends ManyInst409Dec
  case object O243 extends ManyInst409Dec
  case object O244 extends ManyInst409Dec
  case object O245 extends ManyInst409Dec
  case object O246 extends ManyInst409Dec
  case object O247 extends ManyInst409Dec
  case object O248 extends ManyInst409Dec
  case object O249 extends ManyInst409Dec
  case object O250 extends ManyInst409Dec
  case object O251 extends ManyInst409Dec
  implicit val iDecK1: AvroDecoder[ManyInst409Dec.K1] = AvroDecoder.derived[ManyInst409Dec.K1]
  implicit val iDecO1: AvroDecoder[ManyInst409Dec.O1.type] = AvroDecoder.derived[ManyInst409Dec.O1.type]
  implicit val iDecO2: AvroDecoder[ManyInst409Dec.O2.type] = AvroDecoder.derived[ManyInst409Dec.O2.type]
  implicit val iDecO3: AvroDecoder[ManyInst409Dec.O3.type] = AvroDecoder.derived[ManyInst409Dec.O3.type]
  implicit val iDecO4: AvroDecoder[ManyInst409Dec.O4.type] = AvroDecoder.derived[ManyInst409Dec.O4.type]
  implicit val iDecO5: AvroDecoder[ManyInst409Dec.O5.type] = AvroDecoder.derived[ManyInst409Dec.O5.type]
  implicit val iDecO6: AvroDecoder[ManyInst409Dec.O6.type] = AvroDecoder.derived[ManyInst409Dec.O6.type]
  implicit val iDecO7: AvroDecoder[ManyInst409Dec.O7.type] = AvroDecoder.derived[ManyInst409Dec.O7.type]
  implicit val iDecO8: AvroDecoder[ManyInst409Dec.O8.type] = AvroDecoder.derived[ManyInst409Dec.O8.type]
  implicit val iDecO9: AvroDecoder[ManyInst409Dec.O9.type] = AvroDecoder.derived[ManyInst409Dec.O9.type]
  implicit val iDecO10: AvroDecoder[ManyInst409Dec.O10.type] = AvroDecoder.derived[ManyInst409Dec.O10.type]
  implicit val iDecO11: AvroDecoder[ManyInst409Dec.O11.type] = AvroDecoder.derived[ManyInst409Dec.O11.type]
  implicit val iDecO12: AvroDecoder[ManyInst409Dec.O12.type] = AvroDecoder.derived[ManyInst409Dec.O12.type]
  implicit val iDecO13: AvroDecoder[ManyInst409Dec.O13.type] = AvroDecoder.derived[ManyInst409Dec.O13.type]
  implicit val iDecO14: AvroDecoder[ManyInst409Dec.O14.type] = AvroDecoder.derived[ManyInst409Dec.O14.type]
  implicit val iDecO15: AvroDecoder[ManyInst409Dec.O15.type] = AvroDecoder.derived[ManyInst409Dec.O15.type]
  implicit val iDecO16: AvroDecoder[ManyInst409Dec.O16.type] = AvroDecoder.derived[ManyInst409Dec.O16.type]
  implicit val iDecO17: AvroDecoder[ManyInst409Dec.O17.type] = AvroDecoder.derived[ManyInst409Dec.O17.type]
  implicit val iDecO18: AvroDecoder[ManyInst409Dec.O18.type] = AvroDecoder.derived[ManyInst409Dec.O18.type]
  implicit val iDecO19: AvroDecoder[ManyInst409Dec.O19.type] = AvroDecoder.derived[ManyInst409Dec.O19.type]
  implicit val iDecO20: AvroDecoder[ManyInst409Dec.O20.type] = AvroDecoder.derived[ManyInst409Dec.O20.type]
  implicit val iDecO21: AvroDecoder[ManyInst409Dec.O21.type] = AvroDecoder.derived[ManyInst409Dec.O21.type]
  implicit val iDecO22: AvroDecoder[ManyInst409Dec.O22.type] = AvroDecoder.derived[ManyInst409Dec.O22.type]
  implicit val iDecO23: AvroDecoder[ManyInst409Dec.O23.type] = AvroDecoder.derived[ManyInst409Dec.O23.type]
  implicit val iDecO24: AvroDecoder[ManyInst409Dec.O24.type] = AvroDecoder.derived[ManyInst409Dec.O24.type]
  implicit val iDecO25: AvroDecoder[ManyInst409Dec.O25.type] = AvroDecoder.derived[ManyInst409Dec.O25.type]
  implicit val iDecO26: AvroDecoder[ManyInst409Dec.O26.type] = AvroDecoder.derived[ManyInst409Dec.O26.type]
  implicit val iDecO27: AvroDecoder[ManyInst409Dec.O27.type] = AvroDecoder.derived[ManyInst409Dec.O27.type]
  implicit val iDecO28: AvroDecoder[ManyInst409Dec.O28.type] = AvroDecoder.derived[ManyInst409Dec.O28.type]
  implicit val iDecO29: AvroDecoder[ManyInst409Dec.O29.type] = AvroDecoder.derived[ManyInst409Dec.O29.type]
  implicit val iDecO30: AvroDecoder[ManyInst409Dec.O30.type] = AvroDecoder.derived[ManyInst409Dec.O30.type]
  implicit val iDecO31: AvroDecoder[ManyInst409Dec.O31.type] = AvroDecoder.derived[ManyInst409Dec.O31.type]
  implicit val iDecO32: AvroDecoder[ManyInst409Dec.O32.type] = AvroDecoder.derived[ManyInst409Dec.O32.type]
  implicit val iDecO33: AvroDecoder[ManyInst409Dec.O33.type] = AvroDecoder.derived[ManyInst409Dec.O33.type]
  implicit val iDecO34: AvroDecoder[ManyInst409Dec.O34.type] = AvroDecoder.derived[ManyInst409Dec.O34.type]
  implicit val iDecO35: AvroDecoder[ManyInst409Dec.O35.type] = AvroDecoder.derived[ManyInst409Dec.O35.type]
  implicit val iDecO36: AvroDecoder[ManyInst409Dec.O36.type] = AvroDecoder.derived[ManyInst409Dec.O36.type]
  implicit val iDecO37: AvroDecoder[ManyInst409Dec.O37.type] = AvroDecoder.derived[ManyInst409Dec.O37.type]
  implicit val iDecO38: AvroDecoder[ManyInst409Dec.O38.type] = AvroDecoder.derived[ManyInst409Dec.O38.type]
  implicit val iDecO39: AvroDecoder[ManyInst409Dec.O39.type] = AvroDecoder.derived[ManyInst409Dec.O39.type]
  implicit val iDecO40: AvroDecoder[ManyInst409Dec.O40.type] = AvroDecoder.derived[ManyInst409Dec.O40.type]
  implicit val iDecO41: AvroDecoder[ManyInst409Dec.O41.type] = AvroDecoder.derived[ManyInst409Dec.O41.type]
  implicit val iDecO42: AvroDecoder[ManyInst409Dec.O42.type] = AvroDecoder.derived[ManyInst409Dec.O42.type]
  implicit val iDecO43: AvroDecoder[ManyInst409Dec.O43.type] = AvroDecoder.derived[ManyInst409Dec.O43.type]
  implicit val iDecO44: AvroDecoder[ManyInst409Dec.O44.type] = AvroDecoder.derived[ManyInst409Dec.O44.type]
  implicit val iDecO45: AvroDecoder[ManyInst409Dec.O45.type] = AvroDecoder.derived[ManyInst409Dec.O45.type]
  implicit val iDecO46: AvroDecoder[ManyInst409Dec.O46.type] = AvroDecoder.derived[ManyInst409Dec.O46.type]
  implicit val iDecO47: AvroDecoder[ManyInst409Dec.O47.type] = AvroDecoder.derived[ManyInst409Dec.O47.type]
  implicit val iDecO48: AvroDecoder[ManyInst409Dec.O48.type] = AvroDecoder.derived[ManyInst409Dec.O48.type]
  implicit val iDecO49: AvroDecoder[ManyInst409Dec.O49.type] = AvroDecoder.derived[ManyInst409Dec.O49.type]
  implicit val iDecO50: AvroDecoder[ManyInst409Dec.O50.type] = AvroDecoder.derived[ManyInst409Dec.O50.type]
  implicit val iDecO51: AvroDecoder[ManyInst409Dec.O51.type] = AvroDecoder.derived[ManyInst409Dec.O51.type]
  implicit val iDecO52: AvroDecoder[ManyInst409Dec.O52.type] = AvroDecoder.derived[ManyInst409Dec.O52.type]
  implicit val iDecO53: AvroDecoder[ManyInst409Dec.O53.type] = AvroDecoder.derived[ManyInst409Dec.O53.type]
  implicit val iDecO54: AvroDecoder[ManyInst409Dec.O54.type] = AvroDecoder.derived[ManyInst409Dec.O54.type]
  implicit val iDecO55: AvroDecoder[ManyInst409Dec.O55.type] = AvroDecoder.derived[ManyInst409Dec.O55.type]
  implicit val iDecO56: AvroDecoder[ManyInst409Dec.O56.type] = AvroDecoder.derived[ManyInst409Dec.O56.type]
  implicit val iDecO57: AvroDecoder[ManyInst409Dec.O57.type] = AvroDecoder.derived[ManyInst409Dec.O57.type]
  implicit val iDecO58: AvroDecoder[ManyInst409Dec.O58.type] = AvroDecoder.derived[ManyInst409Dec.O58.type]
  implicit val iDecO59: AvroDecoder[ManyInst409Dec.O59.type] = AvroDecoder.derived[ManyInst409Dec.O59.type]
  implicit val iDecO60: AvroDecoder[ManyInst409Dec.O60.type] = AvroDecoder.derived[ManyInst409Dec.O60.type]
  implicit val iDecO61: AvroDecoder[ManyInst409Dec.O61.type] = AvroDecoder.derived[ManyInst409Dec.O61.type]
  implicit val iDecO62: AvroDecoder[ManyInst409Dec.O62.type] = AvroDecoder.derived[ManyInst409Dec.O62.type]
  implicit val iDecO63: AvroDecoder[ManyInst409Dec.O63.type] = AvroDecoder.derived[ManyInst409Dec.O63.type]
  implicit val iDecO64: AvroDecoder[ManyInst409Dec.O64.type] = AvroDecoder.derived[ManyInst409Dec.O64.type]
  implicit val iDecO65: AvroDecoder[ManyInst409Dec.O65.type] = AvroDecoder.derived[ManyInst409Dec.O65.type]
  implicit val iDecO66: AvroDecoder[ManyInst409Dec.O66.type] = AvroDecoder.derived[ManyInst409Dec.O66.type]
  implicit val iDecO67: AvroDecoder[ManyInst409Dec.O67.type] = AvroDecoder.derived[ManyInst409Dec.O67.type]
  implicit val iDecO68: AvroDecoder[ManyInst409Dec.O68.type] = AvroDecoder.derived[ManyInst409Dec.O68.type]
  implicit val iDecO69: AvroDecoder[ManyInst409Dec.O69.type] = AvroDecoder.derived[ManyInst409Dec.O69.type]
  implicit val iDecO70: AvroDecoder[ManyInst409Dec.O70.type] = AvroDecoder.derived[ManyInst409Dec.O70.type]
  implicit val iDecO71: AvroDecoder[ManyInst409Dec.O71.type] = AvroDecoder.derived[ManyInst409Dec.O71.type]
  implicit val iDecO72: AvroDecoder[ManyInst409Dec.O72.type] = AvroDecoder.derived[ManyInst409Dec.O72.type]
  implicit val iDecO73: AvroDecoder[ManyInst409Dec.O73.type] = AvroDecoder.derived[ManyInst409Dec.O73.type]
  implicit val iDecO74: AvroDecoder[ManyInst409Dec.O74.type] = AvroDecoder.derived[ManyInst409Dec.O74.type]
  implicit val iDecO75: AvroDecoder[ManyInst409Dec.O75.type] = AvroDecoder.derived[ManyInst409Dec.O75.type]
  implicit val iDecO76: AvroDecoder[ManyInst409Dec.O76.type] = AvroDecoder.derived[ManyInst409Dec.O76.type]
  implicit val iDecO77: AvroDecoder[ManyInst409Dec.O77.type] = AvroDecoder.derived[ManyInst409Dec.O77.type]
  implicit val iDecO78: AvroDecoder[ManyInst409Dec.O78.type] = AvroDecoder.derived[ManyInst409Dec.O78.type]
  implicit val iDecO79: AvroDecoder[ManyInst409Dec.O79.type] = AvroDecoder.derived[ManyInst409Dec.O79.type]
  implicit val iDecO80: AvroDecoder[ManyInst409Dec.O80.type] = AvroDecoder.derived[ManyInst409Dec.O80.type]
  implicit val iDecO81: AvroDecoder[ManyInst409Dec.O81.type] = AvroDecoder.derived[ManyInst409Dec.O81.type]
  implicit val iDecO82: AvroDecoder[ManyInst409Dec.O82.type] = AvroDecoder.derived[ManyInst409Dec.O82.type]
  implicit val iDecO83: AvroDecoder[ManyInst409Dec.O83.type] = AvroDecoder.derived[ManyInst409Dec.O83.type]
  implicit val iDecO84: AvroDecoder[ManyInst409Dec.O84.type] = AvroDecoder.derived[ManyInst409Dec.O84.type]
  implicit val iDecO85: AvroDecoder[ManyInst409Dec.O85.type] = AvroDecoder.derived[ManyInst409Dec.O85.type]
  implicit val iDecO86: AvroDecoder[ManyInst409Dec.O86.type] = AvroDecoder.derived[ManyInst409Dec.O86.type]
  implicit val iDecO87: AvroDecoder[ManyInst409Dec.O87.type] = AvroDecoder.derived[ManyInst409Dec.O87.type]
  implicit val iDecO88: AvroDecoder[ManyInst409Dec.O88.type] = AvroDecoder.derived[ManyInst409Dec.O88.type]
  implicit val iDecO89: AvroDecoder[ManyInst409Dec.O89.type] = AvroDecoder.derived[ManyInst409Dec.O89.type]
  implicit val iDecO90: AvroDecoder[ManyInst409Dec.O90.type] = AvroDecoder.derived[ManyInst409Dec.O90.type]
  implicit val iDecO91: AvroDecoder[ManyInst409Dec.O91.type] = AvroDecoder.derived[ManyInst409Dec.O91.type]
  implicit val iDecO92: AvroDecoder[ManyInst409Dec.O92.type] = AvroDecoder.derived[ManyInst409Dec.O92.type]
  implicit val iDecO93: AvroDecoder[ManyInst409Dec.O93.type] = AvroDecoder.derived[ManyInst409Dec.O93.type]
  implicit val iDecO94: AvroDecoder[ManyInst409Dec.O94.type] = AvroDecoder.derived[ManyInst409Dec.O94.type]
  implicit val iDecO95: AvroDecoder[ManyInst409Dec.O95.type] = AvroDecoder.derived[ManyInst409Dec.O95.type]
  implicit val iDecO96: AvroDecoder[ManyInst409Dec.O96.type] = AvroDecoder.derived[ManyInst409Dec.O96.type]
  implicit val iDecO97: AvroDecoder[ManyInst409Dec.O97.type] = AvroDecoder.derived[ManyInst409Dec.O97.type]
  implicit val iDecO98: AvroDecoder[ManyInst409Dec.O98.type] = AvroDecoder.derived[ManyInst409Dec.O98.type]
  implicit val iDecO99: AvroDecoder[ManyInst409Dec.O99.type] = AvroDecoder.derived[ManyInst409Dec.O99.type]
  implicit val iDecO100: AvroDecoder[ManyInst409Dec.O100.type] = AvroDecoder.derived[ManyInst409Dec.O100.type]
  implicit val iDecO101: AvroDecoder[ManyInst409Dec.O101.type] = AvroDecoder.derived[ManyInst409Dec.O101.type]
  implicit val iDecO102: AvroDecoder[ManyInst409Dec.O102.type] = AvroDecoder.derived[ManyInst409Dec.O102.type]
  implicit val iDecO103: AvroDecoder[ManyInst409Dec.O103.type] = AvroDecoder.derived[ManyInst409Dec.O103.type]
  implicit val iDecO104: AvroDecoder[ManyInst409Dec.O104.type] = AvroDecoder.derived[ManyInst409Dec.O104.type]
  implicit val iDecO105: AvroDecoder[ManyInst409Dec.O105.type] = AvroDecoder.derived[ManyInst409Dec.O105.type]
  implicit val iDecO106: AvroDecoder[ManyInst409Dec.O106.type] = AvroDecoder.derived[ManyInst409Dec.O106.type]
  implicit val iDecO107: AvroDecoder[ManyInst409Dec.O107.type] = AvroDecoder.derived[ManyInst409Dec.O107.type]
  implicit val iDecO108: AvroDecoder[ManyInst409Dec.O108.type] = AvroDecoder.derived[ManyInst409Dec.O108.type]
  implicit val iDecO109: AvroDecoder[ManyInst409Dec.O109.type] = AvroDecoder.derived[ManyInst409Dec.O109.type]
  implicit val iDecO110: AvroDecoder[ManyInst409Dec.O110.type] = AvroDecoder.derived[ManyInst409Dec.O110.type]
  implicit val iDecO111: AvroDecoder[ManyInst409Dec.O111.type] = AvroDecoder.derived[ManyInst409Dec.O111.type]
  implicit val iDecO112: AvroDecoder[ManyInst409Dec.O112.type] = AvroDecoder.derived[ManyInst409Dec.O112.type]
  implicit val iDecO113: AvroDecoder[ManyInst409Dec.O113.type] = AvroDecoder.derived[ManyInst409Dec.O113.type]
  implicit val iDecO114: AvroDecoder[ManyInst409Dec.O114.type] = AvroDecoder.derived[ManyInst409Dec.O114.type]
  implicit val iDecO115: AvroDecoder[ManyInst409Dec.O115.type] = AvroDecoder.derived[ManyInst409Dec.O115.type]
  implicit val iDecO116: AvroDecoder[ManyInst409Dec.O116.type] = AvroDecoder.derived[ManyInst409Dec.O116.type]
  implicit val iDecO117: AvroDecoder[ManyInst409Dec.O117.type] = AvroDecoder.derived[ManyInst409Dec.O117.type]
  implicit val iDecO118: AvroDecoder[ManyInst409Dec.O118.type] = AvroDecoder.derived[ManyInst409Dec.O118.type]
  implicit val iDecO119: AvroDecoder[ManyInst409Dec.O119.type] = AvroDecoder.derived[ManyInst409Dec.O119.type]
  implicit val iDecO120: AvroDecoder[ManyInst409Dec.O120.type] = AvroDecoder.derived[ManyInst409Dec.O120.type]
  implicit val iDecO121: AvroDecoder[ManyInst409Dec.O121.type] = AvroDecoder.derived[ManyInst409Dec.O121.type]
  implicit val iDecO122: AvroDecoder[ManyInst409Dec.O122.type] = AvroDecoder.derived[ManyInst409Dec.O122.type]
  implicit val iDecO123: AvroDecoder[ManyInst409Dec.O123.type] = AvroDecoder.derived[ManyInst409Dec.O123.type]
  implicit val iDecO124: AvroDecoder[ManyInst409Dec.O124.type] = AvroDecoder.derived[ManyInst409Dec.O124.type]
  implicit val iDecO125: AvroDecoder[ManyInst409Dec.O125.type] = AvroDecoder.derived[ManyInst409Dec.O125.type]
  implicit val iDecO126: AvroDecoder[ManyInst409Dec.O126.type] = AvroDecoder.derived[ManyInst409Dec.O126.type]
  implicit val iDecO127: AvroDecoder[ManyInst409Dec.O127.type] = AvroDecoder.derived[ManyInst409Dec.O127.type]
  implicit val iDecO128: AvroDecoder[ManyInst409Dec.O128.type] = AvroDecoder.derived[ManyInst409Dec.O128.type]
  implicit val iDecO129: AvroDecoder[ManyInst409Dec.O129.type] = AvroDecoder.derived[ManyInst409Dec.O129.type]
  implicit val iDecO130: AvroDecoder[ManyInst409Dec.O130.type] = AvroDecoder.derived[ManyInst409Dec.O130.type]
  implicit val iDecO131: AvroDecoder[ManyInst409Dec.O131.type] = AvroDecoder.derived[ManyInst409Dec.O131.type]
  implicit val iDecO132: AvroDecoder[ManyInst409Dec.O132.type] = AvroDecoder.derived[ManyInst409Dec.O132.type]
  implicit val iDecO133: AvroDecoder[ManyInst409Dec.O133.type] = AvroDecoder.derived[ManyInst409Dec.O133.type]
  implicit val iDecO134: AvroDecoder[ManyInst409Dec.O134.type] = AvroDecoder.derived[ManyInst409Dec.O134.type]
  implicit val iDecO135: AvroDecoder[ManyInst409Dec.O135.type] = AvroDecoder.derived[ManyInst409Dec.O135.type]
  implicit val iDecO136: AvroDecoder[ManyInst409Dec.O136.type] = AvroDecoder.derived[ManyInst409Dec.O136.type]
  implicit val iDecO137: AvroDecoder[ManyInst409Dec.O137.type] = AvroDecoder.derived[ManyInst409Dec.O137.type]
  implicit val iDecO138: AvroDecoder[ManyInst409Dec.O138.type] = AvroDecoder.derived[ManyInst409Dec.O138.type]
  implicit val iDecO139: AvroDecoder[ManyInst409Dec.O139.type] = AvroDecoder.derived[ManyInst409Dec.O139.type]
  implicit val iDecO140: AvroDecoder[ManyInst409Dec.O140.type] = AvroDecoder.derived[ManyInst409Dec.O140.type]
  implicit val iDecO141: AvroDecoder[ManyInst409Dec.O141.type] = AvroDecoder.derived[ManyInst409Dec.O141.type]
  implicit val iDecO142: AvroDecoder[ManyInst409Dec.O142.type] = AvroDecoder.derived[ManyInst409Dec.O142.type]
  implicit val iDecO143: AvroDecoder[ManyInst409Dec.O143.type] = AvroDecoder.derived[ManyInst409Dec.O143.type]
  implicit val iDecO144: AvroDecoder[ManyInst409Dec.O144.type] = AvroDecoder.derived[ManyInst409Dec.O144.type]
  implicit val iDecO145: AvroDecoder[ManyInst409Dec.O145.type] = AvroDecoder.derived[ManyInst409Dec.O145.type]
  implicit val iDecO146: AvroDecoder[ManyInst409Dec.O146.type] = AvroDecoder.derived[ManyInst409Dec.O146.type]
  implicit val iDecO147: AvroDecoder[ManyInst409Dec.O147.type] = AvroDecoder.derived[ManyInst409Dec.O147.type]
  implicit val iDecO148: AvroDecoder[ManyInst409Dec.O148.type] = AvroDecoder.derived[ManyInst409Dec.O148.type]
  implicit val iDecO149: AvroDecoder[ManyInst409Dec.O149.type] = AvroDecoder.derived[ManyInst409Dec.O149.type]
  implicit val iDecO150: AvroDecoder[ManyInst409Dec.O150.type] = AvroDecoder.derived[ManyInst409Dec.O150.type]
  implicit val iDecO151: AvroDecoder[ManyInst409Dec.O151.type] = AvroDecoder.derived[ManyInst409Dec.O151.type]
  implicit val iDecO152: AvroDecoder[ManyInst409Dec.O152.type] = AvroDecoder.derived[ManyInst409Dec.O152.type]
  implicit val iDecO153: AvroDecoder[ManyInst409Dec.O153.type] = AvroDecoder.derived[ManyInst409Dec.O153.type]
  implicit val iDecO154: AvroDecoder[ManyInst409Dec.O154.type] = AvroDecoder.derived[ManyInst409Dec.O154.type]
  implicit val iDecO155: AvroDecoder[ManyInst409Dec.O155.type] = AvroDecoder.derived[ManyInst409Dec.O155.type]
  implicit val iDecO156: AvroDecoder[ManyInst409Dec.O156.type] = AvroDecoder.derived[ManyInst409Dec.O156.type]
  implicit val iDecO157: AvroDecoder[ManyInst409Dec.O157.type] = AvroDecoder.derived[ManyInst409Dec.O157.type]
  implicit val iDecO158: AvroDecoder[ManyInst409Dec.O158.type] = AvroDecoder.derived[ManyInst409Dec.O158.type]
  implicit val iDecO159: AvroDecoder[ManyInst409Dec.O159.type] = AvroDecoder.derived[ManyInst409Dec.O159.type]
  implicit val iDecO160: AvroDecoder[ManyInst409Dec.O160.type] = AvroDecoder.derived[ManyInst409Dec.O160.type]
  implicit val iDecO161: AvroDecoder[ManyInst409Dec.O161.type] = AvroDecoder.derived[ManyInst409Dec.O161.type]
  implicit val iDecO162: AvroDecoder[ManyInst409Dec.O162.type] = AvroDecoder.derived[ManyInst409Dec.O162.type]
  implicit val iDecO163: AvroDecoder[ManyInst409Dec.O163.type] = AvroDecoder.derived[ManyInst409Dec.O163.type]
  implicit val iDecO164: AvroDecoder[ManyInst409Dec.O164.type] = AvroDecoder.derived[ManyInst409Dec.O164.type]
  implicit val iDecO165: AvroDecoder[ManyInst409Dec.O165.type] = AvroDecoder.derived[ManyInst409Dec.O165.type]
  implicit val iDecO166: AvroDecoder[ManyInst409Dec.O166.type] = AvroDecoder.derived[ManyInst409Dec.O166.type]
  implicit val iDecO167: AvroDecoder[ManyInst409Dec.O167.type] = AvroDecoder.derived[ManyInst409Dec.O167.type]
  implicit val iDecO168: AvroDecoder[ManyInst409Dec.O168.type] = AvroDecoder.derived[ManyInst409Dec.O168.type]
  implicit val iDecO169: AvroDecoder[ManyInst409Dec.O169.type] = AvroDecoder.derived[ManyInst409Dec.O169.type]
  implicit val iDecO170: AvroDecoder[ManyInst409Dec.O170.type] = AvroDecoder.derived[ManyInst409Dec.O170.type]
  implicit val iDecO171: AvroDecoder[ManyInst409Dec.O171.type] = AvroDecoder.derived[ManyInst409Dec.O171.type]
  implicit val iDecO172: AvroDecoder[ManyInst409Dec.O172.type] = AvroDecoder.derived[ManyInst409Dec.O172.type]
  implicit val iDecO173: AvroDecoder[ManyInst409Dec.O173.type] = AvroDecoder.derived[ManyInst409Dec.O173.type]
  implicit val iDecO174: AvroDecoder[ManyInst409Dec.O174.type] = AvroDecoder.derived[ManyInst409Dec.O174.type]
  implicit val iDecO175: AvroDecoder[ManyInst409Dec.O175.type] = AvroDecoder.derived[ManyInst409Dec.O175.type]
  implicit val iDecO176: AvroDecoder[ManyInst409Dec.O176.type] = AvroDecoder.derived[ManyInst409Dec.O176.type]
  implicit val iDecO177: AvroDecoder[ManyInst409Dec.O177.type] = AvroDecoder.derived[ManyInst409Dec.O177.type]
  implicit val iDecO178: AvroDecoder[ManyInst409Dec.O178.type] = AvroDecoder.derived[ManyInst409Dec.O178.type]
  implicit val iDecO179: AvroDecoder[ManyInst409Dec.O179.type] = AvroDecoder.derived[ManyInst409Dec.O179.type]
  implicit val iDecO180: AvroDecoder[ManyInst409Dec.O180.type] = AvroDecoder.derived[ManyInst409Dec.O180.type]
  implicit val iDecO181: AvroDecoder[ManyInst409Dec.O181.type] = AvroDecoder.derived[ManyInst409Dec.O181.type]
  implicit val iDecO182: AvroDecoder[ManyInst409Dec.O182.type] = AvroDecoder.derived[ManyInst409Dec.O182.type]
  implicit val iDecO183: AvroDecoder[ManyInst409Dec.O183.type] = AvroDecoder.derived[ManyInst409Dec.O183.type]
  implicit val iDecO184: AvroDecoder[ManyInst409Dec.O184.type] = AvroDecoder.derived[ManyInst409Dec.O184.type]
  implicit val iDecO185: AvroDecoder[ManyInst409Dec.O185.type] = AvroDecoder.derived[ManyInst409Dec.O185.type]
  implicit val iDecO186: AvroDecoder[ManyInst409Dec.O186.type] = AvroDecoder.derived[ManyInst409Dec.O186.type]
  implicit val iDecO187: AvroDecoder[ManyInst409Dec.O187.type] = AvroDecoder.derived[ManyInst409Dec.O187.type]
  implicit val iDecO188: AvroDecoder[ManyInst409Dec.O188.type] = AvroDecoder.derived[ManyInst409Dec.O188.type]
  implicit val iDecO189: AvroDecoder[ManyInst409Dec.O189.type] = AvroDecoder.derived[ManyInst409Dec.O189.type]
  implicit val iDecO190: AvroDecoder[ManyInst409Dec.O190.type] = AvroDecoder.derived[ManyInst409Dec.O190.type]
  implicit val iDecO191: AvroDecoder[ManyInst409Dec.O191.type] = AvroDecoder.derived[ManyInst409Dec.O191.type]
  implicit val iDecO192: AvroDecoder[ManyInst409Dec.O192.type] = AvroDecoder.derived[ManyInst409Dec.O192.type]
  implicit val iDecO193: AvroDecoder[ManyInst409Dec.O193.type] = AvroDecoder.derived[ManyInst409Dec.O193.type]
  implicit val iDecO194: AvroDecoder[ManyInst409Dec.O194.type] = AvroDecoder.derived[ManyInst409Dec.O194.type]
  implicit val iDecO195: AvroDecoder[ManyInst409Dec.O195.type] = AvroDecoder.derived[ManyInst409Dec.O195.type]
  implicit val iDecO196: AvroDecoder[ManyInst409Dec.O196.type] = AvroDecoder.derived[ManyInst409Dec.O196.type]
  implicit val iDecO197: AvroDecoder[ManyInst409Dec.O197.type] = AvroDecoder.derived[ManyInst409Dec.O197.type]
  implicit val iDecO198: AvroDecoder[ManyInst409Dec.O198.type] = AvroDecoder.derived[ManyInst409Dec.O198.type]
  implicit val iDecO199: AvroDecoder[ManyInst409Dec.O199.type] = AvroDecoder.derived[ManyInst409Dec.O199.type]
  implicit val iDecO200: AvroDecoder[ManyInst409Dec.O200.type] = AvroDecoder.derived[ManyInst409Dec.O200.type]
  implicit val iDecO201: AvroDecoder[ManyInst409Dec.O201.type] = AvroDecoder.derived[ManyInst409Dec.O201.type]
  implicit val iDecO202: AvroDecoder[ManyInst409Dec.O202.type] = AvroDecoder.derived[ManyInst409Dec.O202.type]
  implicit val iDecO203: AvroDecoder[ManyInst409Dec.O203.type] = AvroDecoder.derived[ManyInst409Dec.O203.type]
  implicit val iDecO204: AvroDecoder[ManyInst409Dec.O204.type] = AvroDecoder.derived[ManyInst409Dec.O204.type]
  implicit val iDecO205: AvroDecoder[ManyInst409Dec.O205.type] = AvroDecoder.derived[ManyInst409Dec.O205.type]
  implicit val iDecO206: AvroDecoder[ManyInst409Dec.O206.type] = AvroDecoder.derived[ManyInst409Dec.O206.type]
  implicit val iDecO207: AvroDecoder[ManyInst409Dec.O207.type] = AvroDecoder.derived[ManyInst409Dec.O207.type]
  implicit val iDecO208: AvroDecoder[ManyInst409Dec.O208.type] = AvroDecoder.derived[ManyInst409Dec.O208.type]
  implicit val iDecO209: AvroDecoder[ManyInst409Dec.O209.type] = AvroDecoder.derived[ManyInst409Dec.O209.type]
  implicit val iDecO210: AvroDecoder[ManyInst409Dec.O210.type] = AvroDecoder.derived[ManyInst409Dec.O210.type]
  implicit val iDecO211: AvroDecoder[ManyInst409Dec.O211.type] = AvroDecoder.derived[ManyInst409Dec.O211.type]
  implicit val iDecO212: AvroDecoder[ManyInst409Dec.O212.type] = AvroDecoder.derived[ManyInst409Dec.O212.type]
  implicit val iDecO213: AvroDecoder[ManyInst409Dec.O213.type] = AvroDecoder.derived[ManyInst409Dec.O213.type]
  implicit val iDecO214: AvroDecoder[ManyInst409Dec.O214.type] = AvroDecoder.derived[ManyInst409Dec.O214.type]
  implicit val iDecO215: AvroDecoder[ManyInst409Dec.O215.type] = AvroDecoder.derived[ManyInst409Dec.O215.type]
  implicit val iDecO216: AvroDecoder[ManyInst409Dec.O216.type] = AvroDecoder.derived[ManyInst409Dec.O216.type]
  implicit val iDecO217: AvroDecoder[ManyInst409Dec.O217.type] = AvroDecoder.derived[ManyInst409Dec.O217.type]
  implicit val iDecO218: AvroDecoder[ManyInst409Dec.O218.type] = AvroDecoder.derived[ManyInst409Dec.O218.type]
  implicit val iDecO219: AvroDecoder[ManyInst409Dec.O219.type] = AvroDecoder.derived[ManyInst409Dec.O219.type]
  implicit val iDecO220: AvroDecoder[ManyInst409Dec.O220.type] = AvroDecoder.derived[ManyInst409Dec.O220.type]
  implicit val iDecO221: AvroDecoder[ManyInst409Dec.O221.type] = AvroDecoder.derived[ManyInst409Dec.O221.type]
  implicit val iDecO222: AvroDecoder[ManyInst409Dec.O222.type] = AvroDecoder.derived[ManyInst409Dec.O222.type]
  implicit val iDecO223: AvroDecoder[ManyInst409Dec.O223.type] = AvroDecoder.derived[ManyInst409Dec.O223.type]
  implicit val iDecO224: AvroDecoder[ManyInst409Dec.O224.type] = AvroDecoder.derived[ManyInst409Dec.O224.type]
  implicit val iDecO225: AvroDecoder[ManyInst409Dec.O225.type] = AvroDecoder.derived[ManyInst409Dec.O225.type]
  implicit val iDecO226: AvroDecoder[ManyInst409Dec.O226.type] = AvroDecoder.derived[ManyInst409Dec.O226.type]
  implicit val iDecO227: AvroDecoder[ManyInst409Dec.O227.type] = AvroDecoder.derived[ManyInst409Dec.O227.type]
  implicit val iDecO228: AvroDecoder[ManyInst409Dec.O228.type] = AvroDecoder.derived[ManyInst409Dec.O228.type]
  implicit val iDecO229: AvroDecoder[ManyInst409Dec.O229.type] = AvroDecoder.derived[ManyInst409Dec.O229.type]
  implicit val iDecO230: AvroDecoder[ManyInst409Dec.O230.type] = AvroDecoder.derived[ManyInst409Dec.O230.type]
  implicit val iDecO231: AvroDecoder[ManyInst409Dec.O231.type] = AvroDecoder.derived[ManyInst409Dec.O231.type]
  implicit val iDecO232: AvroDecoder[ManyInst409Dec.O232.type] = AvroDecoder.derived[ManyInst409Dec.O232.type]
  implicit val iDecO233: AvroDecoder[ManyInst409Dec.O233.type] = AvroDecoder.derived[ManyInst409Dec.O233.type]
  implicit val iDecO234: AvroDecoder[ManyInst409Dec.O234.type] = AvroDecoder.derived[ManyInst409Dec.O234.type]
  implicit val iDecO235: AvroDecoder[ManyInst409Dec.O235.type] = AvroDecoder.derived[ManyInst409Dec.O235.type]
  implicit val iDecO236: AvroDecoder[ManyInst409Dec.O236.type] = AvroDecoder.derived[ManyInst409Dec.O236.type]
  implicit val iDecO237: AvroDecoder[ManyInst409Dec.O237.type] = AvroDecoder.derived[ManyInst409Dec.O237.type]
  implicit val iDecO238: AvroDecoder[ManyInst409Dec.O238.type] = AvroDecoder.derived[ManyInst409Dec.O238.type]
  implicit val iDecO239: AvroDecoder[ManyInst409Dec.O239.type] = AvroDecoder.derived[ManyInst409Dec.O239.type]
  implicit val iDecO240: AvroDecoder[ManyInst409Dec.O240.type] = AvroDecoder.derived[ManyInst409Dec.O240.type]
  implicit val iDecO241: AvroDecoder[ManyInst409Dec.O241.type] = AvroDecoder.derived[ManyInst409Dec.O241.type]
  implicit val iDecO242: AvroDecoder[ManyInst409Dec.O242.type] = AvroDecoder.derived[ManyInst409Dec.O242.type]
  implicit val iDecO243: AvroDecoder[ManyInst409Dec.O243.type] = AvroDecoder.derived[ManyInst409Dec.O243.type]
  implicit val iDecO244: AvroDecoder[ManyInst409Dec.O244.type] = AvroDecoder.derived[ManyInst409Dec.O244.type]
  implicit val iDecO245: AvroDecoder[ManyInst409Dec.O245.type] = AvroDecoder.derived[ManyInst409Dec.O245.type]
  implicit val iDecO246: AvroDecoder[ManyInst409Dec.O246.type] = AvroDecoder.derived[ManyInst409Dec.O246.type]
  implicit val iDecO247: AvroDecoder[ManyInst409Dec.O247.type] = AvroDecoder.derived[ManyInst409Dec.O247.type]
  implicit val iDecO248: AvroDecoder[ManyInst409Dec.O248.type] = AvroDecoder.derived[ManyInst409Dec.O248.type]
  implicit val iDecO249: AvroDecoder[ManyInst409Dec.O249.type] = AvroDecoder.derived[ManyInst409Dec.O249.type]
  implicit val iDecO250: AvroDecoder[ManyInst409Dec.O250.type] = AvroDecoder.derived[ManyInst409Dec.O250.type]
  implicit val iDecO251: AvroDecoder[ManyInst409Dec.O251.type] = AvroDecoder.derived[ManyInst409Dec.O251.type]
}
