package geneticimage.math.linear

interface Linear<T: Linear<T>> {

  fun norm(): Double
  operator fun plus(other: T): T
  operator fun minus(other: T): T = plus(-other)
  operator fun times(other: Double): T
  operator fun times(other: LDouble): T = times(other.x)

  fun negative() = times(-1.0)
  operator fun unaryMinus() = negative()

  fun unitize() = times(1.0 / norm()) // what do re /0?

  companion object Util {
    fun zeroFromNaN(value: Double): Double = if (value.isNaN() || value.isInfinite()) 0.0 else value
  }
}
