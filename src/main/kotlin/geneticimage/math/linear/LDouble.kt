package geneticimage.math.linear

data class LDouble(val xx: Double): Algebraic<LDouble> {

  val x = Linear.zeroFromNaN(xx)

  override fun times(other: LDouble): LDouble {
    return LDouble(x*other.x)
  }

  override fun times(other: Double): LDouble {
    return LDouble(x*other)
  }

  override fun inverse(): LDouble {
    return LDouble(1.0/x)
  }

  override fun norm(): Double {
    return x
  }

  override fun plus(other: LDouble): LDouble {
    return LDouble(x+other.x)
  }
}