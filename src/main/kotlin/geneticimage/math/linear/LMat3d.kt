package geneticimage.math.linear

import kotlin.math.sqrt

data class LMat3d(
  val xx1: Double, val xy1: Double, val xz1: Double,
  val yx1: Double, val yy1: Double, val yz1: Double,
  val zx1: Double, val zy1: Double, val zz1: Double,
) : Matrix<LMat3d, LVect3d> {

  val xx = Linear.zeroFromNaN(xx1)
  val xy = Linear.zeroFromNaN(xy1)
  val xz = Linear.zeroFromNaN(xz1)
  val yx = Linear.zeroFromNaN(yx1)
  val yy = Linear.zeroFromNaN(yy1)
  val yz = Linear.zeroFromNaN(yz1)
  val zx = Linear.zeroFromNaN(zx1)
  val zy = Linear.zeroFromNaN(zy1)
  val zz = Linear.zeroFromNaN(zz1)

  override fun times(v: LVect3d): LVect3d {
    return LVect3d(
      xx * v.x + xy * v.y + xz * v.z,
      yx * v.x + yy * v.y + yz * v.z,
      zx * v.x + zy * v.y + zz * v.z,
    )
  }

  override fun times(other: Double): LMat3d {
    return LMat3d(
      xx * other, xy * other, xz * other,
      yx * other, yy * other, yz * other,
      zx * other, zy * other, zz * other
    )
  }

  fun times(m: LMat3d): LMat3d {

    val a=this[0,0]; val b=this[0,1]; val c=this[0,2]
    val d=this[1,0]; val e=this[1,1]; val f=this[1,2]
    val g=this[2,0]; val h=this[2,1]; val i=this[2,2]
    val j=m[0,0]; val k=m[0,1]; val l=m[0,2]
    val mm=m[1,0]; val n=m[1,1]; val o=m[1,2]
    val p=m[2,0]; val q=m[2,1]; val r=m[2,2]

    return LMat3d(
      a*j + b*mm + c*p, a*k + b*n + c*q, a*l + b*o + c*r,
      d*j + e*mm + f*p, d*k + e*n + f*q, d*l + e*o + f*r,
      g*j + h*mm + i*p, g*k + h*n + i*q, g*l + h*o + i*r,
    )
  }

  override fun get(i: Int, j: Int): Double {
    when (i % 3) {
      0 -> when (j%3) {0 -> return xx; 1 -> return xy; 2 -> return xz }
      1 -> when (j%3) {0 -> return yx; 1 -> return yy; 2 -> return yz }
      2 -> when (j%3) {0 -> return zx; 1 -> return zy; 2 -> return zz }
    }
    return 0.0
  }

  override fun norm(): Double {
    return sqrt(
      xx * xx + xy * xy + xz * xz +
          yx * yx + yy * yy + yz * yz +
          zx * zx + zy * zy + zz * zz
    )
  }

  override fun plus(other: LMat3d): LMat3d {
    return LMat3d(
      xx + other.xx, xy + other.xy, xz + other.xz,
      yx + other.yx, yy + other.yy, yz + other.yz,
      zx + other.zx, zy + other.zy, zz + other.zz,
    )
  }
}