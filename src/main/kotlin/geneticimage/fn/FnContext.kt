package geneticimage.fn

import geneticimage.math.linear.LVect2d

class FnContext {
  // context is like a parameter but shared everywhere
  // behaves like a constant

  // unlike a parameter, this doesn't really need to be part of MaterializedFn, since it's not unique to the function
  // So each pixel is going to have different context values. Effectively, we can treat this as a mutable "constant"

  companion object Values {
    // mutable!
    var pos: LVect2d = LVect2d(0.0, 0.0)
  }
}