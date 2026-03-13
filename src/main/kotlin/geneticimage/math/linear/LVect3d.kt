package geneticimage.math.linear

import kotlin.math.sqrt

data class LVect3d(val xx: Double, val yy: Double, val zz: Double) : Vector<LVect3d> {

  val x = Linear.zeroFromNaN(xx)
  val y = Linear.zeroFromNaN(yy)
  val z = Linear.zeroFromNaN(zz)

  override fun dot(other: LVect3d): Double {
    return x * x + y * y + z * z
  }

  override fun get(i: Int): Double {
    when (i % 3) {
      0 -> return x
      1 -> return y
      2 -> return z
      else -> return 0.0
    }
  }

  override fun norm(): Double {
    return sqrt(x * x + y * y + z * z)
  }

  override fun times(other: Double): LVect3d {
    return LVect3d(x * other, y * other, z * other)
  }

  override fun plus(other: LVect3d): LVect3d {
    return LVect3d(x + other.x, y + other.y, z + other.z)
  }

  fun cross(other: LVect3d): LVect3d {
    return LVect3d(y * other.z - z * other.y, z * other.x - x * other.z, x * other.y - y * other.x)
  }
}