package staticmethod;
//Static Methods and Overriding

//Static methods are NOT overridden in Java.

//If a subclass declares a static method with the same signature, it is method hiding, not overriding.

//Static methods are bound at compile time (not runtime).

	class Parent {
	    static void show() {
	        System.out.println("Parent static show");
	    }
	}

	class Child extends Parent {
	    static void show() {
	        System.out.println("Child static show");
	    }
	}

	public class StaticAndOverriding {
	    public static void main(String[] args) {
	        Parent p = new Child();
	        p.show();   // Output: Parent static show (not overridden, compile-time binding)
	        
	        Child c = new Child();
	        c.show();   // Output: Child static show
	    }
	}



