package geneticimage.processor

import kotlin.reflect.KClass
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSFunctionDeclaration
import com.google.devtools.ksp.symbol.KSPropertyDeclaration
import geneticimage.annotation.FnCatalogue
import kotlin.sequences.forEach

class FnCatalogueProcessor(private val environment: SymbolProcessorEnvironment) : SymbolProcessor {

  private var invoked = false

  private fun Resolver.findAnnotations(kClass: KClass<*>) = getSymbolsWithAnnotation(
    kClass.qualifiedName.toString()
  )
    .filterIsInstance<KSFunctionDeclaration>().filter {
      it.parameters.isEmpty()
    }

  override fun process(resolver: Resolver): List<KSAnnotated> {

    if (invoked) return emptyList()
    invoked = true

    println("Running processor")

    val all = mutableListOf<String>()
    resolver.getSymbolsWithAnnotation(FnCatalogue::class.qualifiedName!!)
      .filterIsInstance<KSClassDeclaration>()
      .forEach {
        println("processing ${it.qualifiedName}")
        processClass(all, it)
      }

    processAll(all)

    // important to consider: can we do basic linear operations (mult/add/sub/etc) applied to all Linear without
    // having to write every fucking thing out?

    return emptyList()
  }

  fun processAll(all: MutableList<String>) {

    val file = environment.codeGenerator.createNewFile(
      Dependencies(
        false,
      ),
      // Potentially use subpackages, or alternately just keep working with nested classes/objects
      "geneticimage.functions.generated",
      "All"
    )

    val fileText = buildString {
      append("package geneticimage.functions.generated\n\n")
      //append("import geneticimage.fn.*\n\n")
      append("object All {\n")
      append("  val all = listOf(\n")
      all.forEach { append("    $it,\n") }
      append("  )\n")
      append("}\n")
    }

    file.write(fileText.toByteArray())
  }

  fun processClass(all: MutableList<String>, catalogueClass: KSClassDeclaration) {

    val file = environment.codeGenerator.createNewFile(
      Dependencies(
        false,
      ),
      // Potentially use subpackages, or alternately just keep working with nested classes/objects
      "geneticimage.functions.generated",
      catalogueClass.toString()
    )

    val preface =
      """
package geneticimage.functions.generated

import geneticimage.annotation.FnCatalogue
import geneticimage.fn.*
import geneticimage.math.linear.*
import kotlin.math.*
import kotlin.reflect.*

"""

    val fileText = buildString {
      append(preface)
      processGroup(all, catalogueClass, this, catalogueClass.toString(), "")
    }

    file.write(fileText.toByteArray())
  }

  fun processGroup(
    all: MutableList<String>,
    fnGroup: KSClassDeclaration,
    stringBuilder: StringBuilder,
    parentClassName: String,
    indent: String,
  ) {

    stringBuilder.append("${indent}object ${fnGroup.simpleName.asString()} {\n")
    fnGroup.declarations
      .filterIsInstance<KSClassDeclaration>()
      .forEach { declaration ->
        // Groups should contain ONLY either subgroups or Fn's
        declaration.superTypes.forEach {
          if (it.toString() == "FnGroup") {
            processGroup(all, declaration, stringBuilder, "$parentClassName.$declaration", "$indent  ")
          } else if (it.toString() == "Fn") {
            processFn(all, declaration, stringBuilder, parentClassName, "$indent  ")
          }
        }
      }

    stringBuilder.append("$indent}\n")
  }

  fun processFn(
    all: MutableList<String>,
    fn: KSClassDeclaration,
    stringBuilder: StringBuilder,
    parentClassName: String,
    indent: String,
  ) {

    all.add("$parentClassName.${fn.simpleName.asString()}")

    val eval = fn.declarations.filterIsInstance<KSFunctionDeclaration>().single { it.toString() == "eval" }

    stringBuilder.append("${indent}object ${fn.simpleName.asString()}: NodeFunction(\n")

    stringBuilder.append("$indent  signature = NameAndClass(\"${fn.simpleName.asString()}, \", ")
    stringBuilder.append("${eval.returnType}::class as KClass<Any>),\n")

    stringBuilder.append("$indent  inputs = listOf(")
    eval.parameters.forEach { parameter ->
      stringBuilder.append(
        "NameAndClass(\"$parameter\", ${parameter.type}::class as KClass<Any>), "
      )
    }
    stringBuilder.append("),\n")

    stringBuilder.append("$indent  params = listOf(")
    fn.declarations
      .filterIsInstance<KSPropertyDeclaration>()
      .forEach { declaration ->
        stringBuilder.append(
          "NameAndClass(\"$declaration\", FnState.Params.${declaration.type}::class as KClass<Any>), "
        )
      }
    stringBuilder.append("),\n")

    stringBuilder.append("${indent}) {\n")

    stringBuilder.append("$indent  override fun eval(\n")
    stringBuilder.append("$indent      inputs: List<Any>,\n")
    stringBuilder.append("$indent      state: FnState,\n")
    stringBuilder.append("$indent      context: FnContext): Any {\n")


    stringBuilder.append("$indent    return ${fn.qualifiedName?.asString()}.eval(")

    for ((index, input) in eval.parameters.withIndex()) {
      if (input.type.toString() == "FnState") {
        stringBuilder.append("state, ")
      } else {
        stringBuilder.append("inputs[$index] as ${input.type}, ")
      }
    }

    stringBuilder.append(")\n")
    stringBuilder.append("$indent  }\n")
    stringBuilder.append("$indent}\n\n")
  }
}