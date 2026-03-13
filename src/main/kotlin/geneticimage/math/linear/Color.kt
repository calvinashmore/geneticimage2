package geneticimage.math.linear

import kotlin.math.abs
import kotlin.math.max
import kotlin.math.min
import kotlin.math.sqrt

// rgb values between 0 and 1
data class Color(val rr: Double, val gg: Double, val bb: Double) : Linear<Color> {

  val r: Double = Linear.zeroFromNaN(rr)
  val g: Double = Linear.zeroFromNaN(gg)
  val b: Double = Linear.zeroFromNaN(bb)

  fun toARGB() : Int {
    val A = 255
    val R = max(min((r * 255.0), 255.0), 0.0).toInt()
    val G = max(min((g * 255.0), 255.0), 0.0).toInt()
    val B = max(min((b * 255.0), 255.0), 0.0).toInt()
    return (A shl 24) + (R shl 16) + (G shl 8) + (B)
  }

  companion object {
    // hue, saturation, value/brightness
    fun hsv(h: Double, s: Double, v: Double): Color {
      val c = s * v
      val h1 = h * 6.0
      val m = v - c
      val (r1, g1, b1) = chroma(c, h1)
      return Color(r1 + m, g1 + m, b1 + m)
    }

    // hue, saturation, lightness/luminance
    fun hsl(h: Double, s: Double, l: Double): Color {
      val c = (1 - abs(2 * l - 1)) * s
      val h1 = h * 6.0
      val m = l - c / 2
      val (r1, g1, b1) = chroma(c, h1)
      return Color(r1 + m, g1 + m, b1 + m)
    }

    // hue, chroma, luma
    fun hcy(h: Double, c: Double, y: Double): Color {
      val h1 = h * 6.0
      val (r1, g1, b1) = chroma(c, h1)
      val m = y - (0.3 * r1 + 0.59 * g1 + 0.11 * b1)
      return Color(r1 + m, g1 + m, b1 + m)
    }

    private fun chroma(c: Double, h1: Double): Triple<Double, Double, Double> {
      val x = c * (1 - abs(h1 % 2 - 1))
      when (h1) {
        in 0.0..1.0 -> return Triple(c, x, 0.0)
        in 1.0..2.0 -> return Triple(x, c, 0.0)
        in 2.0..3.0 -> return Triple(0.0, c, x)
        in 3.0..4.0 -> return Triple(0.0, x, c)
        in 4.0..5.0 -> return Triple(x, 0.0, c)
        in 5.0..6.0 -> return Triple(c, 0.0, x)
        else -> return Triple(0.0, 0.0, 0.0)
      }
    }
  }

  override fun norm(): Double = sqrt(r * r + g * g + b * b)
  override fun times(other: Double): Color = Color(r * other, g * other, b * other)
  override fun plus(other: Color): Color = Color(r + other.r, g + other.g, b + other.b)
}