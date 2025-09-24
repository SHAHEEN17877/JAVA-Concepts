package staticblock;
//local inner class is a class defined inside a method, constructor, or block of the outer class.
//It behaves like a local variable – meaning:
//
//It is not visible outside the method/block where it’s declared.
//
//Its scope is limited to that method/block.


	class Outeri {
	    private String outerMsg = "Outer message";

	    void display() {
	        String localVar = "Local variable";

	        // Local Inner Class inside a method
	        class LocalInner {
	            void show() {
	                System.out.println("Accessing outer field: " + outerMsg);
	                System.out.println("Accessing local variable: " + localVar);
	            }
	        }

	        // Create object of local inner class inside the method
	        LocalInner inner = new LocalInner();
	        inner.show();
	    }
	}
	public class LocalInner {
	    public static void main(String[] args) {
	    	Outeri outer = new Outeri();
	    	outer.display();
	    }
	}

//Helper functionality – When you need a class only inside a single method.
//
//Encapsulation – Hides the implementation from outside code.
//
//Access to outer class members – Can access instance members of outer class.
//
//Access to method’s local variables – Only if they are final or effectively final (not modified).