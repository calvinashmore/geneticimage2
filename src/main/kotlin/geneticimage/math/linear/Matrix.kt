package geneticimage.math.linear

// square matrices only
interface Matrix<M : Matrix<M, V>, V : Vector<V>> : Linear<M> {

  operator fun times(v: V): V
  operator fun get(i: Int, j: Int): Double
}