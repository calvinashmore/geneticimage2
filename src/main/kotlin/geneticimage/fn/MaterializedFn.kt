package geneticimage.fn

import kotlin.reflect.*
import kotlin.reflect.full.createType
import kotlin.reflect.full.declaredFunctions
import kotlin.reflect.full.isSubtypeOf

/**
 * This represents the transformation of an Fn with arbitrary arguments, parameters, return type, etc such that it can
 * be combined into an evaluation graph. This is a logical wrapper around the underlying Fn that allows it to function
 * in a graph structure.
 *
 * In this sense, each Fn has *exactly one* MaterializedFn
 *
 * Rename to clarify that it does not contain state?
 */
data class MaterializedFn(
  val fn: Fn,
  val eval: KFunction<*>,
  val qualifiedName: String,
  val name: String = qualifiedName.substringAfterLast("."),
  val returnType: KType,
  val arguments: List<Argument>,
  val parameters: List<Parameter> = emptyList(),
//  var weight: Double = 1.0 // <-- eventually we'll want this, but it will need to work with nested FnGroups
) {

  val terminal = (arguments.size == 1 && arguments.single().type == FnState::class.createType()) || arguments.size == 0

  data class Argument(
    val name: String,
    val type: KType,
    val index: Int,
  )

  data class Parameter(
    val name: String,
    val param: FnState.Params.Param<*>,
  )

  companion object Materializer {

    // can put in weight here maybe
    fun create(fn: Fn): MaterializedFn {
      val eval = fn::class.declaredFunctions.find { it.name == "eval" }

      checkNotNull(eval)
      checkNotNull(fn::class.qualifiedName)

      val arguments = eval.parameters.subList(1, eval.parameters.size)
        .map { Argument(name = it.name!!, type = it.type, index = it.index) }

      val parameters =
        fn::class.members.filter {
          it.returnType.isSubtypeOf(
            FnState.Params.Param::class.createType(
              listOf(KTypeProjection(null, null))
            )
          )
        }
          .map {
            Parameter(
              name = it.name,
              param = it.call(fn) as FnState.Params.Param<*>,
            )
          }

      return MaterializedFn(
        fn = fn,
        eval = eval,
        qualifiedName = fn::class.qualifiedName!!,
        returnType = eval.returnType,
        arguments = arguments,
        parameters = parameters,
      )
    }
  }
}