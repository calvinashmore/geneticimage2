package geneticimage.math.linear

import kotlin.math.sqrt

// w represents the real part
data class Quaternion(val xx: Double, val yy: Double, val zz: Double, val ww: Double) : Algebraic<Quaternion> {

  val x = Linear.zeroFromNaN(xx)
  val y = Linear.zeroFromNaN(yy)
  val z = Linear.zeroFromNaN(zz)
  val w = Linear.zeroFromNaN(ww)

  override fun times(other: Quaternion): Quaternion {
    return Quaternion(
      w * other.x + x * other.w + y * other.z - z * other.y,
      w * other.y - x * other.z + y * other.w + z * other.x,
      w * other.z + x * other.y - y * other.x + z * other.w,
      w * other.w - x * other.x - y * other.y - z * other.z,
    )
  }

  override fun times(other: Double): Quaternion {
    return Quaternion(x * other, y * other, z * other, w * other)
  }

  fun conjugate(): Quaternion {
    return Quaternion(-x, -y, -z, w)
  }

  override fun inverse(): Quaternion {
    return conjugate() * (1.0 / norm())
  }

  override fun norm(): Double {
    return sqrt(x * x + y * y + z * z + w * w)
  }

  override fun plus(other: Quaternion): Quaternion {
    return Quaternion(x + other.x, y + other.y, z + other.z, w + other.w)
  }

  fun vectorPart(): LVect3d = LVect3d(x, y, z)
}
