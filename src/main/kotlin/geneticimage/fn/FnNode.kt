package geneticimage.fn

import geneticimage.math.linear.Linear
import kotlin.reflect.full.createType

class FnNode(
  val matFn: MaterializedFn,
  val children: MutableMap<MaterializedFn.Argument, FnNode>,
  val state: FnState,
) {
  val stateType = FnState::class.createType()
  fun eval(): Any {
    // call() takes varargs as an array, where the first element is the object that is invoking the call
    // We use the spread operator to pass the actual argument values.
    val result = matFn.eval.call(
      matFn.fn,
      *matFn.arguments.map {
        if (it.type == stateType) {
          state
        } else {
          children[it]!!.eval()
        }
      }.toTypedArray()
    )!!

    return result
  }

  fun depth(): Int {
    if (children.isEmpty()) return 1
    return 1 + children.values.map { it.depth() }.max()
  }

  fun print() {
    print("root", 0)
  }

  fun print(name: String, indent: Int) {
    val indentSpace = "  ".repeat(indent)

    print("$indentSpace$name = ${matFn.name}: ${matFn.returnType.toString().substringAfterLast(".")} {")

    if (children.isNotEmpty()) {
      println()
      children.forEach { (arg, node) -> node.print(arg.name, indent + 1) }
      println("$indentSpace}")
    } else {
      println("}")
    }
  }
}
