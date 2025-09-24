package exceptionhandling;
//The throw keyword is used inside a method or block to actually throw an exception object.
//
//Unlike throws (method declaration), throw is used for creating and throwing an exception at runtime.
//
//Only one exception object can be thrown at a time.
public class Throw {

	    public static void main(String[] args) {
	        try {
	            validateAge(15);
	        } catch (Exception e) {
	            System.out.println("Exception caught: " + e);
	        }
	    }

	    static void validateAge(int age) {
	        if (age < 18) {
	            throw new ArithmeticException("Not eligible to vote!");
	        } else {
	            System.out.println("Eligible to vote.");
	        }
	    }
	
}
