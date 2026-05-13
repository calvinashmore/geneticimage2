package geneticimage.functions

import geneticimage.annotation.FnCatalogue
import geneticimage.fn.Fn
import geneticimage.fn.FnGroup
import geneticimage.fn.FnState
import geneticimage.fn.FnState.Params

@FnCatalogue
object Constants : FnGroup() {
  object ConstLDouble : Fn {
    val a = Params.ParamLDouble()
    fun eval(s: FnState) = s.get(a)
  }
  object ConstLComplex: Fn {
    val a = Params.ParamLComplex()
    fun eval(s: FnState) = s.get(a)
  }
  object ConstLVect2d: Fn {
    val a = Params.ParamLVect2d()
    fun eval(s: FnState) = s.get(a)
  }
  object ConstLVect3d: Fn {
    val a = Params.ParamLVect3d()
    fun eval(s: FnState) = s.get(a)
  }
}