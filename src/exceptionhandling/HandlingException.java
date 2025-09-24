package exceptionhandling;
//Exception Handling in Java is a mechanism to handle runtime errors, ensuring that the normal flow of the application is not disrupted.
public class HandlingException {

	    public static void main(String[] args) {
	        try {
	            int a = 10, b = 0;
	            int result = a / b;  // risky code
	            System.out.println("Result: " + result);
	        } 
	        catch (ArithmeticException e) {
	            System.out.println("Error: Division by zero is not allowed!");
	        }
	    }
	}
