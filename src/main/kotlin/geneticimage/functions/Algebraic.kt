package geneticimage.functions

import geneticimage.annotation.FnCatalogue
import geneticimage.fn.Fn
import geneticimage.fn.FnGroup
import geneticimage.fn.FnState
import geneticimage.fn.FnState.Params
import geneticimage.math.linear.*
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.sin
import kotlin.math.sqrt

// always use 'To', not 'From' ?
// we can
@FnCatalogue
object Algebraic : FnGroup() {
  object LDoubles : FnGroup() {
    object Add: Fn {fun eval(x: LDouble, y: LDouble) = x+y}
    object Sub: Fn {fun eval(x: LDouble, y: LDouble) = x-y}
    object Mult: Fn {fun eval(x: LDouble, y: LDouble) = x*y}
    object Div: Fn {fun eval(x: LDouble, y: LDouble) = x/y}
    object Inv: Fn {fun eval(x: LDouble) = x.inverse()}
    object Avg: Fn {fun eval(x: LDouble, y: LDouble) = (x+y)*0.5}
    // mod? makes more sense to put this in a different package?
    object Offset : Fn {
      val a = Params.ParamLDouble()
      fun eval(x: LDouble, s: FnState) = x + s.get(a)
    }

    // ***** This makes much more sense
    // issue is that objects can't have constructors
//    object Offset1(a: LDouble) : Fn {
//      fun eval(x: LDouble) = x + a
//    }

    object Scale : Fn {
      val a = Params.ParamLDouble()
      fun eval(x: LDouble, s: FnState) = x * s.get(a)
    }
  }

  object LComplexes : FnGroup() {
    object Add: Fn {fun eval(x: LComplex, y: LComplex) = x+y}
    object Sub: Fn {fun eval(x: LComplex, y: LComplex) = x-y}
    object Mult: Fn {fun eval(x: LComplex, y: LComplex) = x*y}
    object Div: Fn {fun eval(x: LComplex, y: LComplex) = x/y}
    object Inv: Fn {fun eval(x: LComplex) = x.inverse()}
    object Avg: Fn {fun eval(x: LComplex, y: LComplex) = (x+y)*0.5}
    object Re: Fn {fun eval(x: LComplex) = LDouble(x.x)}
    object Im: Fn {fun eval(x: LComplex) = LDouble(x.y)}
    object Magnitude: Fn {fun eval(x: LComplex) = LDouble(x.norm())}
    object Arg: Fn {fun eval(x: LComplex) = LDouble(x.arg())}
    object Unitize: Fn {fun eval(x: LComplex) = x.unitize()}
    object Offset: Fn {
      val a = Params.ParamLComplex()
      fun eval(x: LComplex, s: FnState) = x + s.get(a)
    }
    object Scale: Fn {
      val a = Params.ParamLComplex()
      fun eval(x: LComplex, s: FnState) = x * s.get(a)
    }
    object ForReIm: Fn {fun eval(x: LDouble, y: LDouble) = LComplex(x.x, y.x)}
    object ForMagTheta : Fn {
      fun eval(r: LDouble, theta: LDouble) = LComplex(r.x * cos(theta.x), r.x * sin(theta.x))
    }
    object ToLVect2d: Fn {fun eval(x:LComplex) = LVect2d(x.x, x.y)}
  }

  object LVect2ds : FnGroup() {
    object Add: Fn {fun eval(x: LVect2d, y: LVect2d) = x+y}
    object Sub: Fn {fun eval(x: LVect2d, y: LVect2d) = x-y}
    object Avg: Fn {fun eval(x: LVect2d, y: LVect2d) = (x+y)*0.5}
    object Dot: Fn {fun eval(x: LVect2d, y: LVect2d) = x.dot(y)}
    object Mult: Fn {fun eval(x: LVect2d, y: LDouble) = x*y}
    object Rotate : Fn {
      fun eval(v: LVect2d, t: LDouble) = LVect2d(v.x * cos(t.x) + v.y * sin(t.x), v.y * cos(t.x) - v.x * sin(t.x))
    }
    object Unitize: Fn {fun eval(x: LVect2d) = x.unitize()}
    object Offset : Fn {
      val a = Params.ParamLVect2d()
      fun eval(x: LVect2d, s: FnState) = x + s.get(a)
    }
    object Scale : Fn {
      val a = Params.ParamLVect2d()
      fun eval(x: LDouble, s: FnState) = s.get(a) * x
    }
    object ToComplex: Fn {fun eval(x: LVect2d) = LComplex(x.x,x.y)}
    object X: Fn {fun eval(x: LVect2d) = x.xx}
    object Y: Fn {fun eval(x: LVect2d) = x.yy}
    object Magnitude: Fn {fun eval(x: LVect2d) = sqrt(x.xx*x.xx + x.yy*x.yy)}
    object Theta: Fn {fun eval(x: LVect2d) = atan2(x.yy, x.xx)}
  }

  object LVect3ds : FnGroup() {
    object Add: Fn {fun eval(x: LVect3d, y: LVect3d) = x+y}
    object Sub: Fn {fun eval(x: LVect3d, y: LVect3d) = x-y}
    object Avg: Fn {fun eval(x: LVect3d, y: LVect3d) = (x+y)*0.5}
    object Dot: Fn {fun eval(x: LVect3d, y: LVect3d) = x.dot(y)}
    object Mult: Fn {fun eval(x: LVect3d, y: LDouble) = x*y}
    object Cross : Fn {fun eval(x: LVect3d, y: LVect3d) = x.cross(y)}
    object Unitize: Fn {fun eval(x: LVect3d) = x.unitize()}
    object Offset : Fn {
      val a = Params.ParamLVect3d()
      fun eval(x: LVect3d, s: FnState) = x + s.get(a)
    }
    object Scale : Fn {
      val a = Params.ParamLVect3d()
      fun eval(x: LDouble, s: FnState) = s.get(a) * x
    }
  }

  object LMat2ds : FnGroup() {

  }

  object LMat3ds : FnGroup() {

  }

  object Colors : FnGroup() {
    object RGB: Fn {fun eval(r: LDouble, g: LDouble, b: LDouble) = Color(r.x,g.x,b.x)}
    object HSV: Fn {fun eval(r: LDouble, g: LDouble, b: LDouble) = Color.hsv(r.x,g.x,b.x)}
    object HSL: Fn {fun eval(r: LDouble, g: LDouble, b: LDouble) = Color.hsl(r.x,g.x,b.x)}
    object HCY: Fn {fun eval(r: LDouble, g: LDouble, b: LDouble) = Color.hcy(r.x,g.x,b.x)}
    object Add: Fn {fun eval(x: Color, y: Color) = x+y}
    object Sub: Fn {fun eval(x: Color, y: Color) = x-y}
    object Avg: Fn {fun eval(x: Color, y: Color) = (x+y)*0.5}
    object Mult: Fn {fun eval(x: Color, y: Color) = Color(x.rr*y.rr, x.gg*y.gg, x.bb*y.bb)}
    // dodge, screen, etc etc
  }

}