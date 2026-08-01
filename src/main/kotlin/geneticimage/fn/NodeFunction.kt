package geneticimage.fn

import geneticimage.math.linear.LDouble
import kotlin.reflect.KClass

abstract class NodeFunction(
  val signature: NameAndClass,
//  val fn: Fn,
  val inputs: List<NameAndClass>,
  val params: List<NameAndClass>, // how do we deal with generators?
  // if a NodeFunction is instantiated then it will hold the actual parameter values *inside* of it.
) {

  // Okay, so what's the difference between an input and a param?
  // The inputs are passed in and change between executions. The Fn itself is unchanged.
  // A param is set when the Fn is *instantiated*. It doesn't change based on what's put into it.

  // The way Fn's are implemented here is that the param is defined as a member/decl, and the whole *state* is passed in
  // However, the state is tied to the Fn, specifically. It could make sense for there to be a single state for the
  // entire Fn tree.
  // This is kind of awkward. I think we might need to rethink this entirely. Might need paper to do that.

  // We may ultimately want to change how this works in the Fn implementation.


  // OBSERVATIONS:
  // 1) The actual eval() of the Fn does not care whether something is a param or an input
  // 2) We should factor serializability in from the start. Params will need to be saved. Consider how we would do
  //    this as a protobuf. Basically any Linear & other kind of input/param need to have some kind of toProto() method.
  //    correspondingly, the Node chain would need to be exportable. Let's consider how this might work as part of a
  //    proto definition.
  // 2.5) Look up proto compiler as part of Gradle toolchain.



  // TODO: RENAME
  // avoid confusion with FnNode
  // FnWrapper?
  // I think this would replace Materialized Fn...


  // In the past we've used setup() as a way to initialize something complex, e.g. building a quadtree out of a strange
  // attractor. Might need to look up some of the old code to see how we managed this.
  fun setup() {}

  abstract fun eval(
    inputs: List<Any>,
    state: FnState,
    context: FnContext): Any

  class NameAndClass(
    val name: String,
    val clazz: KClass<Any>,
  )

//
//  abstract public Object evaluate(Object inputs[], Context context);
//  abstract public Class[] getInputClasses();
//  abstract public String getInputName(int i);
//  abstract public Class getReturnClass();
//
//  public boolean isContextUsable(Context c) {
//    String requiredVars[] = necessaryContext();
//    if(requiredVars == null)
//      return true;
//
//    for(String var : requiredVars)
//      if(c.getVariable(var) == null)
//        return false;
//    return true;
//  }
//
//  public String[] necessaryContext() {return null;}
//  public boolean isContextDirect() {return false;}
//
//  // these should be overridden
//  public int getNumberParameters() {return 0;}
//  public Object getParameter(int i) {return null;}
//  public String getParameterName(int i) {return null;}
//  public Class getParameterType(int i) {return null;}
//  public void setParameter(int i, Object value) {}
}