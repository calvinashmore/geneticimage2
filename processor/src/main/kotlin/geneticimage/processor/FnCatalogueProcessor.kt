package geneticimage.processor

import com.google.devtools.ksp.getAnnotationsByType
import kotlin.reflect.KClass
import com.google.devtools.ksp.processing.Dependencies
import com.google.devtools.ksp.processing.Resolver
import com.google.devtools.ksp.processing.SymbolProcessor
import com.google.devtools.ksp.processing.SymbolProcessorEnvironment
import com.google.devtools.ksp.symbol.KSAnnotated
import com.google.devtools.ksp.symbol.KSClassDeclaration
import com.google.devtools.ksp.symbol.KSFunctionDeclaration
import com.google.devtools.ksp.symbol.KSTypeReference
import geneticimage.annotation.FnCatalogue
import kotlin.sequences.forEach

class FnCatalogueProcessor(private val environment: SymbolProcessorEnvironment) : SymbolProcessor {

  private fun Resolver.findAnnotations(kClass: KClass<*>) = getSymbolsWithAnnotation(
    kClass.qualifiedName.toString()
  )
    .filterIsInstance<KSFunctionDeclaration>().filter {
      it.parameters.isEmpty()
    }

  override fun process(resolver: Resolver): List<KSAnnotated> {

    println("Running processor")

//    val catalogueClass = resolver.getSymbolsWithAnnotation(FnCatalogue::class.qualifiedName!!)
//      .filterIsInstance<KSClassDeclaration>()

    resolver.getSymbolsWithAnnotation(FnCatalogue::class.qualifiedName!!)
      .filterIsInstance<KSClassDeclaration>()
      .forEach { it -> processClass(it) }


    //.single()

    //val subclasses = catalogueClass.getSealedSubclasses()

//    val file = environment.codeGenerator.createNewFile(
//      Dependencies(
//        false,
////        *subclasses.toList().toTypedArray(),
//      ),
//      // Potentially use subpackages, or alternately just keep working with nested classes/objects
//      "geneticimage.fn.generated",
//      "Stuff"
//    )

    // allfunctions does primarily output type grouping
    // what we need here is just code generation
    //
    // or, do we use FnGroup for its recursive properties?
    // could do something more aggressive w reading Fn
    // still like the idea of putting the annotation on *one* thing and letting the rest do the rest

    // FnGroup is really just grouping via reflection, so with this approach we could get rid of it.
    // Inspects objects to look for nested Fn, either as internal objects, or as something referenced
    // i.e.: have files like Algebraic, but also have ones where we can reference other files,
    // similar to how AllFunctions works rn
    // consider also how we might factor in probability ratios and stuff

    // important to consider: can we do basic linear operations (mult/add/sub/etc) applied to all Linear without
    // having to write every fucking thing out?

//
//
//    val fileText = buildString {
//      append(preface)
//
//      append("/*\n")
////          append(catalogueClass)
//      catalogueClass.forEach {
//        append(it.toString())
//      }
//      append("*/\n")
////      append(functionNames.joinToString(", "))
//    }
//
//    file.write(fileText.toByteArray())

    return emptyList()

//    val listedFunctions: Sequence<KSFunctionDeclaration> =
//      resolver.findAnnotations(FnCatalogue::class)
//    if (!listedFunctions.iterator().hasNext()) return emptyList()
//    val functionNames = listedFunctions.map { it.simpleName.asString() }
//
//    val sourceFiles = listedFunctions.mapNotNull { it.containingFile }
//    val fileText = buildString {
//      append("// ")
//      append(functionNames.joinToString(", "))
//    }
//    val file = environment.codeGenerator.createNewFile(
//      Dependencies(
//        false,
//        *sourceFiles.toList().toTypedArray(),
//      ),
//      "your.generated.file.package",
//      "GeneratedLists"
//    )
//
//    file.write(fileText.toByteArray())
//    return (listedFunctions).filterNot { it.validate() }.toList()
  }

  fun processClass(catalogueClass: KSClassDeclaration) {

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

"""

    // ******
    // NOTE NOTE NOTE!!! We're going to want a single AllFunctions generated as well to reference all of these other
    // classes
    // ******

    val fileText = buildString {
      append(preface)

      append("/*\n")
      processGroup(catalogueClass, this, catalogueClass.toString())
      append("*/\n")

//      catalogueClass.superTypes.forEach { it -> append("$it\n") }
//
//      catalogueClass.declarations
//        .filterIsInstance<KSClassDeclaration>()
//        .filter { it.superTypes.filter { it.toString().equals("FnGroup") }.toList().isNotEmpty() }
//        .forEach { it -> append("$it\n") }
    }

//    append("class ")

    file.write(fileText.toByteArray())
  }

  fun processGroup(fnGroup: KSClassDeclaration, stringBuilder: StringBuilder, parentClassName: String) {

    fnGroup.declarations
      .filterIsInstance<KSClassDeclaration>()
      .forEach { declaration ->
        stringBuilder.append(declaration.simpleName.asString() + "\n")

        // Groups should contain ONLY either subgroups or Fn's
        declaration.superTypes.forEach {
          if (it.toString() == "FnGroup") {
            processGroup(declaration, stringBuilder, "$parentClassName.$declaration")
          } else if (it.toString() == "Fn") {
            processFn(declaration, stringBuilder, parentClassName)
          }
        }
      }
  }

  fun processFn(fn: KSClassDeclaration, stringBuilder: StringBuilder, parentClassName: String) {

    // Okay, what we're going to do is have this generated class call the original's eval

    // What we do is like in the original GeneticImage with the compiler compiler. Right now what the reflection is
    // doing is extracting the signature. Like in the original, what we can do is to put all of these explicitly in the
    // class. e.g.
    // getReturnType
    // getInputParameters
    // whatever is necessary for working out the Context
    // etc etc.

    // How do we call eval?
    // We need to instantiate the Fn

//    stringBuilder.append(
//      //fn.docString
//      parentClassName + "." + fn + ".eval()"
//    )

    val eval = fn.declarations.filterIsInstance<KSFunctionDeclaration>().single { it.toString() == "eval" }

  }
}