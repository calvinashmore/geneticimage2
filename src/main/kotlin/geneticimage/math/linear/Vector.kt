package geneticimage.math.linear

interface Vector<T: Vector<T>> : Linear<T> {
  fun dot(other: T): Double

  // This will roll over: e.g. for v:LVect3d, v[3] == v[0]
  operator fun get(i: Int): Double
}