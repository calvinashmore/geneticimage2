package geneticimage.fn

import kotlin.reflect.KClass
import kotlin.reflect.full.createInstance
import kotlin.reflect.full.isSubclassOf

// represents a class that contains functions or other FnGroups
open class FnGroup {

//  open val weight = 1.0

  fun collect(): List<MaterializedFn> {

    val mutableResults: MutableList<MaterializedFn> = mutableListOf()

    this::class.nestedClasses.forEach {
      if (it.isSubclassOf(FnGroup::class)) {
        mutableResults.addAll((it.objectInstance!! as FnGroup).collect())
      } else if (it.isSubclassOf(Fn::class)) {
        MaterializedFn.create(it.objectInstance!! as Fn).let { mutableResults.add(it) }
      }
    }

    return mutableResults.toList()
  }
}