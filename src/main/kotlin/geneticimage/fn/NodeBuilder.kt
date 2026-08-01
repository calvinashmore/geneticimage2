package geneticimage.fn

import geneticimage.functions.AllFunctions
import kotlin.random.Random
import kotlin.reflect.KType
import kotlin.reflect.full.createType

class NodeBuilder(
  val chooser: FnChooser,
  val paramGenerator: FnState.ParamGenerator,
) {

  fun build(outputType: KType): FnNode {
    return build(outputType, 0)
  }

  private fun build(outputType: KType, depth: Int): FnNode {

    val matFn = chooser.choose(outputType, depth)
    val args = mutableMapOf<MaterializedFn.Argument, FnNode>()

    for (arg in matFn.arguments) {
      if (arg.type != FnState::class.createType()) {
        args[arg] = build(arg.type, depth + 1)
      }
    }

    return FnNode(matFn, args, FnState(matFn, paramGenerator))
  }

  interface FnChooser {
    // choose from catalog, account for tree depth
    // also account for weights
    fun choose(outputType: KType, depth: Int): MaterializedFn
  }

  class FnChooserImpl(private val random: Random) : FnChooser {
    override fun choose(outputType: KType, depth: Int): MaterializedFn {
      val fns = AllFunctions.forType(outputType, depth)
      check(fns.isNotEmpty()) { "No fns for type $outputType" }

      return fns.random(random)
    }
  }
}
