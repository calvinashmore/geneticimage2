package geneticimage.math.linear

interface Algebraic<T : Algebraic<T>> : Linear<T> {

  operator fun times(other: T): T
  fun inverse(): T
  operator fun div(other: T) = times(other.inverse())
}