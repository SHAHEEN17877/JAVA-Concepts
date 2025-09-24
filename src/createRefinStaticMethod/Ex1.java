package createRefinStaticMethod;
// Create a reference in a static method
//You must explicitly create an object inside the static method and then use that reference.
//A static method belongs to the class, not to an object.

public class Ex1 {

	    int x = 10;

	    static void show() {
	        // Cannot use 'this' here because show() is static
	        Ex1 obj = new Ex1(); // Creating a reference
	        System.out.println("Value of x: " + obj.x);
	    }

	    public static void main(String[] args) {
	        Ex1.show(); // Calling static method
	    }
	}
//Why can’t static methods use instance variables directly?
//Instance variables belong to objects.
//
//Static methods run without creating any object.
//
//Therefore, inside a static method, there is no this keyword (because there is no current object).
//
//✅ Why do we create an object reference?
//To access instance variables or instance methods from a static context.
//
//Because only objects hold instance variables, we need an object reference to access them.
//
//	
