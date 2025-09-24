package staticmethod;
//a static method is a method that belongs to the class rather than to any specific object of the class.
//Can be called without creating an object of the class.
//Can only directly access other static members (methods or variables).
//Cannot use this or super keywords.

public class Ex1 {


	    static void staticMethod() {
	        System.out.println("Static method called");
	    }

	    void instanceMethod() {
	        System.out.println("Instance (non-static) method called");
	    }

	    public static void main(String[] args) {
	        // Call static method directly
	        staticMethod();  // or Demo.staticMethod();

	        // Call non-static method using object
	        Ex1 d = new Ex1();
	        d.instanceMethod();
	    }
	}

//Commonly used for utility or helper methods (like Math.max(), Math.sqrt() etc.)
//When the method does not depend on instance variables.


