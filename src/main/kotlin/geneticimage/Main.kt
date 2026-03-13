package geneticimage

import com.google.common.base.Stopwatch
import com.google.common.base.Ticker
import geneticimage.fn.*
import geneticimage.math.linear.*
import java.awt.Dimension
import java.awt.event.MouseAdapter
import java.awt.event.MouseListener
import java.awt.image.BufferedImage
import java.time.Clock
import java.util.concurrent.TimeUnit
import javax.swing.ImageIcon
import javax.swing.JFrame
import javax.swing.JLabel
import javax.swing.JPanel
import kotlin.random.Random
import kotlin.reflect.full.*

//
//object Hello {
//  fun doThing() {
//    println("hello")
//  }
//}

fun main(args: Array<String>) {
  println("hi dummy")

  val random = Random.Default
  val nb = NodeBuilder(NodeBuilder.FnChooserImpl(random), FnState.ParamGeneratorImpl(random))

  val node = nb.build(Color::class.createType())

//  node.print()
//  println("max depth: ${node.depth()}")
//
//  FnContext.pos = LVect2d(-1.0, 0.0)
//  println(node.eval())
//
//  FnContext.pos = LVect2d(0.0, 0.0)
//  println(node.eval())
//
//  FnContext.pos = LVect2d(1.0, 0.0)
//  println(node.eval())

//  val img = BufferedImage(100)
  val xResolution = 1000
  val yResolution = 1000
  val img = BufferedImage(xResolution, yResolution, BufferedImage.TYPE_INT_ARGB)

  val xMinimum = -1
  val xMaximum = 1
  val yMinimum = -1
  val yMaximum = 1

  println("start")
  val timer = Stopwatch.createStarted()

  for (y in 0..<yResolution) {
//  while (y < yResolution) {
    var x = 0
    for (x in 0..<xResolution) {
      var cx = x.toDouble() / xResolution
      var cy = y.toDouble() / yResolution

      cx = (xMinimum + (xMaximum - xMinimum) * cx)
      cy = (yMinimum + (yMaximum - yMinimum) * cy)

      FnContext.pos = LVect2d(cx, cy)

      val color: Color = node.eval() as Color //utils.linear.Color = (evaluator.evaluate()) as utils.linear.Color
      img.setRGB(x, y, color.toARGB())
    }
  }

  val duration = timer.elapsed()
  println("done ${duration.toMillis()} ms")
  println("${duration.toNanos().toDouble()/(xResolution*yResolution*1000)} micros/pixel")

//  val frame = JFrame()
//  frame.defaultCloseOperation = JFrame.EXIT_ON_CLOSE
//  val imgicon = ImageIcon(img)
//  val label = JLabel(imgicon)
//  frame.add(label)
//  frame.pack()
//  frame.isVisible = true

//  frame.addMouseListener()

//  val matFn = MaterializedFn.create(Algebraic.LComplexes.Constant)
//  println(
//    FnNode(
//      matFn,
//      mutableMapOf(),
//      FnState(matFn, FnState.ParamGeneratorImpl(Random.Default))
//    ).eval()
//  )

//    Hello::class.members.find { it.name == "doThing" }?.call(Hello)

  // WORKS
//  println(
//    Algebraic.LComplexes.Constant::class.members.find { it.name == "eval" }?.call(
//      Algebraic.LComplexes.Constant, FnState(
//        params = setOf(matFn.parameters[0].param as FnState.Params.Param<Any>),
//        generator = FnState.ParamGeneratorImpl(Random.Default)
//      )
//    )
//  )

//  val fnCatalog = FnCatalog(listOf(Algebraic), Random)
//  for(i in 1..10) {
//    println(fnCatalog.choose(LDouble::class.createType()).fn)
//  }


//  val a = FnState.Params.ParamLDouble()
//  val b = FnState.Params.ParamLDouble()
//
//  val values: Map<FnState.Params.Param<out Any>, *> = mapOf(
//    a to LDouble(1.0),
//    b to LComplex(0.0, 1.0),
//  )
//  val state = FnState(values)
//
//  println(state.get(a))


//
//  println(SomeGroup().collect())
//
//  println(LVect2d::class.isSubclassOf(Linear::class))
//  println(LVect2d::class.isSubclassOf(Algebraic::class))
//
//
//  val addFn = Add_LVect2d::class
//  val matFn = MaterializedFn.create(addFn)
//
//  println(matFn)
//  println(addFn)
//
//  val eval = addFn.declaredFunctions.find { it.name =="eval" }
//
////  println("${eval?.returnType}")
//  for( param in eval?.parameters ?: emptyList()){
//    println("${param.index} ${param.name} : ${param.type}")
//  }


//  val addFn = LinearAdd::class
//  val eval = addFn.member("eval")
//
//  println(eval::class)

//  for(function in LinearAdd::class.functions) {
//    println(function)
//  }
//
//  for(typeParam in LinearAdd::class.typeParameters) {
//    println(typeParam)
//  }
//
//  val eval = LinearAdd::class.members.filter { it.name=="eval" }.single()
//  val params = eval.parameters.filter { it.kind == KParameter.Kind.VALUE }
//
//  for(param in params) {
//    println(param.type)
//  }

//  for (member in LinearAdd::class.members) {
//    println(member.name)
////    println("$member ${member::class}")
//  }
//  val a = LComplex(1.0, 2.0)
//  val b = LComplex(1.5, -1.0)
//
//  val c = a*b
//
//  val d = LVect2d(2.0, 10.5)
//
//  val complexType = LComplex::class
//  println(complexType)
//  println(Linear::class)
//  println(complexType.isInstance(Linear::class))
//
//  println(Linear::class.typeParameters[0]?.variance)

  /*
  What is our problem statement?

  I want a generic addition Fn which takes two linears of the same type
  or a multiplication that takes any linear and a double

  Ultimately, we really want a fraction of what the whole space of generics is about
  And that limitation means that we should be able to be more flexible
  in how we use typing

  if we remove the aspect of genericizing and just have
  separate functions for LVect & company,
  then that would probably work out of the box

  Ultimately, we don't want type parameters on Fn classes. Eventually,
  We'll need to dig out a fn whose output type can fit into another fn's input

  We also want to be able to have something like a dot product that can take
  Any two linears and output a double.

  maaaybe we can do something clever with annotations

  @FnIn

   */


//  for (member in LComplex::class.members) {
//    println("${member.name} ${member::class}")
//
//    val kProperty : KProperty<Any>? = member as KProperty<Any>
//    if(kProperty != null) {
//      println(kProperty.parameters)
//      println(kProperty.typeParameters)
//    }

//    when (member::class) {
//      KProperty1::class -> {
//        kProperty1 : KProperty1
//      }
//    }
//  }
}


