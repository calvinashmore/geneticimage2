package geneticimage.fn

import geneticimage.math.linear.*
import kotlin.random.Random

// state for an *individual* Fn
class FnState {
  val values: Map<Param<out Any>, *>

  constructor(matFn: MaterializedFn, generator: ParamGenerator) {
    values = matFn.parameters.map { it.param as Param<Any> }.associateWith { generator.generate(it) }
  }

  constructor(values: Map<Param<out Any>, *>) {
    this.values = values
  }

  override fun toString(): String {
    return values.toString()
  }

  interface ParamGenerator {
    fun <T> generate(param: Param<T>): T
  }

  class ParamGeneratorImpl(val random: Random) : ParamGenerator {
    override fun <T> generate(param: Param<T>): T {
      when (param) {
        is ParamLDouble -> return LDouble(random.nextDouble(-2.0, 2.0)) as T
        is ParamLComplex -> return LComplex(
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0)
        ) as T

        is ParamLVect2d -> return LVect2d(
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0)
        ) as T

        is ParamLVect3d -> return LVect3d(
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0)
        ) as T

        is ParamLMat2d -> return LMat2d(
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0),
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0),
        ) as T

        is ParamLMat3d -> return LMat3d(
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0),
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0),
          random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0), random.nextDouble(-2.0, 2.0),
        ) as T

        is ParamQuaternion -> return Quaternion(
          random.nextDouble(-2.0, 2.0),
          random.nextDouble(-2.0, 2.0),
          random.nextDouble(-2.0, 2.0),
          random.nextDouble(-2.0, 2.0)
        ) as T
      }
    }
  }

  // Params can be sealed since we will only have a few subtypes
  // This may potentially help with type safety where otherwise we'd
  // need to use casting

  companion object Params {
    sealed class Param<T>
    class ParamLDouble : Param<LDouble>()
    class ParamLComplex : Param<LComplex>()
    class ParamLVect2d : Param<LVect2d>()
    class ParamLVect3d : Param<LVect3d>()
    class ParamLMat2d : Param<LMat2d>()
    class ParamLMat3d : Param<LMat3d>()
    class ParamQuaternion : Param<Quaternion>()
  }

  fun <T> get(param: Param<T>): T {
    return values[param as Param<Any>]!! as T
  }
}