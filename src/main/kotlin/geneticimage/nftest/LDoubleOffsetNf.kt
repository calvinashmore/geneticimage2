package geneticimage.nftest

import geneticimage.fn.FnContext
import geneticimage.fn.NodeFunction
import geneticimage.fn.NodeFunction.NameAndClass
import geneticimage.functions.Algebraic
import geneticimage.math.linear.LDouble
import kotlin.reflect.KClass

class LDoubleOffsetNf : NodeFunction (
  signature = NameAndClass("Add", LDouble::class as KClass<Any>),
  inputs = emptyList(),
  params = listOf(NameAndClass("a", LDouble::class as KClass<Any>)),
) {

  override fun eval(inputs: List<Any>, context: FnContext): LDouble {

    val off = Algebraic.LDoubles.Offset;
//    off.eval()
    //(a=LDouble(1.0))
    TODO("Not yet implemented")
  }
}