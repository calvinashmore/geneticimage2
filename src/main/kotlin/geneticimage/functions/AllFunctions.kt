package geneticimage.functions

import geneticimage.fn.MaterializedFn
import kotlin.reflect.KType
import geneticimage.annotation.FnCatalogue

//@FnCatalogue
object AllFunctions {
  private val allGroups = listOf(Algebraic, Context, Constants)

  private val outputTypeMap: Map<KType, List<MaterializedFn>> =
    allGroups.flatMap { it.collect() }.groupBy { it.returnType }

  private val contextTypeMap: Map<KType, List<MaterializedFn>> =
    Context.collect().groupBy { it.returnType }
  private val constantTypeMap: Map<KType, List<MaterializedFn>> =
    Context.collect().groupBy { it.returnType }


  fun forType(outputType: KType, depth: Int): List<MaterializedFn> {

    // can potentially use some probability ?
    if (depth >= 5) {
//      println("maxed $depth; $outputType; ${contextTypeMap[outputType]}")
      contextTypeMap[outputType]?.let { return it }
      constantTypeMap[outputType]?.let { return it }
    }

    val allFnForType = outputTypeMap[outputType] ?: emptyList()

    if (depth <= 3) {
      return allFnForType.filter { !it.terminal }
    }

    return allFnForType
  }
}
