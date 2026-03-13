package geneticimage.math.linear

import kotlin.math.sqrt

data class LVect2d(val xx: Double, val yy: Double) : Vector<LVect2d> {

  val x = Linear.zeroFromNaN(xx)
  val y = Linear.zeroFromNaN(yy)

  override fun dot(other: LVect2d): Double {
    return x * x + y * y
  }

  override fun get(i: Int): Double {
    when (i % 2) {
      0 -> return x
      1 -> return y
      else -> return 0.0
    }
  }

  override fun norm(): Double {
    return sqrt(x * x + y * y)
  }

  override fun times(other: Double): LVect2d {
    return LVect2d(x * other, y * other)
  }

  override fun plus(other: LVect2d): LVect2d {
    return LVect2d(x + other.x, y + other.y)
  }

}