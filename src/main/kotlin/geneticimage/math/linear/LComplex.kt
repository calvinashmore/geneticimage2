package geneticimage.math.linear

import kotlin.math.atan2
import kotlin.math.sqrt

data class LComplex(val xx: Double, val yy: Double) : Algebraic<LComplex> {

  val x = Linear.zeroFromNaN(xx)
  val y = Linear.zeroFromNaN(yy)

  companion object Constants {
    val ONE = LComplex(1.0,0.0)
    val I = LComplex(0.0, 1.0)
  }

  override fun norm(): Double {
    return sqrt(x * x + y * y)
  }

  override operator fun times(other: Double): LComplex {
    return LComplex(x * other, y * other)
  }

  override operator fun plus(other: LComplex): LComplex {
    return LComplex(x + other.x, y + other.y)
  }

  override operator fun times(other: LComplex): LComplex {
    return LComplex(x * other.x - y * other.y, x * other.y + y * other.x)
  }

  fun conjugate() = LComplex(x, -y)

  override fun inverse() = conjugate().times(1.0 / norm())

  fun arg(): Double = atan2(y, x)


  // analytic functions: sin, cos, exp, log, etc etc
}