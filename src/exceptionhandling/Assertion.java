package exceptionhandling;
//An assertion is a statement used to test assumptions made by the programmer.

//If the assumption is true → program continues normally.
//
//If the assumption is false → the JVM throws an AssertionError.

//Assertions are mainly used for debugging and testing, not for normal error handling.
public class Assertion {

	
	    public static void main(String[] args) {
	        int age = 15;
	        assert age >= 18 : "Age must be 18 or above!";
	        System.out.println("Age is valid: " + age);
	    }
	}

