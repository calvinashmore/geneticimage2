package geneticimage.math.linear

import kotlin.math.sqrt

// [xx xy]
// [yx yy]
data class LMat2d(
  val xx1: Double, val xy1: Double,
  val yx1: Double, val yy1: Double,
) : Matrix<LMat2d, LVect2d> {

  val xx = Linear.zeroFromNaN(xx1)
  val xy = Linear.zeroFromNaN(xy1)
  val yx = Linear.zeroFromNaN(yx1)
  val yy = Linear.zeroFromNaN(yy1)

  override fun times(v: LVect2d): LVect2d {
    return LVect2d(
      xx * v.x + xy * v.y,
      yx * v.x + yy * v.y,
    )
  }

  fun times(m: LMat2d): LMat2d {
    return LMat2d(
      this[0,0]*m[0,0] + this[0,1]*m[1,0], this[0,0]*m[0,1] + this[0,1]*m[1,1],
      this[1,0]*m[0,0] + this[1,1]*m[1,0], this[1,0]*m[0,1] + this[1,1]*m[1,1]
    )
  }

  override fun get(i: Int, j: Int):Double {
    when (i%2) {
      0 -> when (j%2) {0 -> return xx; 1 -> return xy}
      1 -> when (j%2) {0 -> return yx; 1 -> return yy}
    }
    return 0.0
  }

  override fun norm(): Double {
    return sqrt(xx * xx + xy * xy + yx * yx + yy * yy)
  }

  override fun times(other: Double): LMat2d {
    return LMat2d(xx * other, xy * other, yx * other, yy * other)
  }

  override fun plus(other: LMat2d): LMat2d {
    return LMat2d(
      xx + other.xx, xy + other.xy,
      yx + other.yx, yy + other.yy
    )
  }
}