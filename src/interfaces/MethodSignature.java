package interfaces;
//Here display(int), display(String), and display(double) are different signatures → so this is method overloading.
public class MethodSignature {

	class Demo {
	    void display(int a) { }       // signature: display(int)
	    void display(String s) { }    // signature: display(String)
	    // return type does not matter
	    int display(double d) { return 0; }  // signature: display(double)
	}

}

//A method signature in Java is made of:
//
//Method name
//
//Parameter list (type + order + count)
//
//⚠️ The return type is NOT part of the method signature.
