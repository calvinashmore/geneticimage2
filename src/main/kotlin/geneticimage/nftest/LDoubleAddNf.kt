package geneticimage.nftest

import geneticimage.fn.Fn
import geneticimage.fn.FnContext
import geneticimage.fn.FnState
import geneticimage.fn.NodeFunction
import geneticimage.functions.Algebraic
import geneticimage.math.linear.LDouble
import kotlin.reflect.KClass

object LDoubleAddNf : NodeFunction(
  signature = NameAndClass("Add", LDouble::class as KClass<Any>),
  inputs = listOf(NameAndClass("x", LDouble::class as KClass<Any>), NameAndClass("y", LDouble::class as KClass<Any>)),
  params = listOf(),
) {
  override fun eval(inputs: List<Any>, state: FnState, context: FnContext): LDouble {
    return Algebraic.LDoubles.Add.eval(
      inputs[0] as LDouble,
      inputs[1] as LDouble,
      )
  }

}