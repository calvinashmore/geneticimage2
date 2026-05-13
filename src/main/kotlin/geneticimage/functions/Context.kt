package geneticimage.functions

import geneticimage.annotation.FnCatalogue
import geneticimage.fn.Fn
import geneticimage.fn.FnContext
import geneticimage.fn.FnGroup
import geneticimage.fn.FnState
import geneticimage.fn.FnState.Params
import geneticimage.math.linear.LComplex
import geneticimage.math.linear.LDouble
import geneticimage.math.linear.LVect2d
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin

@FnCatalogue
object Context: FnGroup() {
  object XY: Fn {fun eval() = FnContext.pos}
  object X: Fn {fun eval() = LDouble(FnContext.pos.x)}
  object Y: Fn {fun eval() = LDouble(FnContext.pos.y)}
  object Magnitude: Fn {fun eval() = LDouble(FnContext.pos.norm())}
  object Theta: Fn {fun eval() = LDouble(atan2(FnContext.pos.x, FnContext.pos.y))}

  object OffsetXY : Fn {
    val offset = Params.ParamLVect2d()
    val rotation = Params.ParamLDouble()
    fun eval(s: FnState): LVect2d {
      val pos = FnContext.pos
      val r = s.get(rotation).x

      return LVect2d(
        cos(r)*pos.x + sin(r)*pos.y + s.get(offset).x,
        cos(r)*pos.y - sin(r)*pos.x + s.get(offset).y)
    }
  }

  object Z: Fn {fun eval() = LComplex(FnContext.pos.x, FnContext.pos.y)}

  object OffsetZ : Fn {
    val offset = Params.ParamLVect2d()
    val rotation = Params.ParamLDouble()
    fun eval(s: FnState): LComplex {
      val pos = FnContext.pos
      val r = s.get(rotation).x

      return LComplex(
        cos(r)*pos.x + sin(r)*pos.y + s.get(offset).x,
        cos(r)*pos.y - sin(r)*pos.x + s.get(offset).y)
    }
  }
}