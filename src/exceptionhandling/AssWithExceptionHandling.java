package exceptionhandling;

public class AssWithExceptionHandling {

	    public static void main(String[] args) {
	        try {
	            int num = -5;

	            // Developer assumption
	            assert num >= 0 : "Number must not be negative!";

	            System.out.println("Number is valid: " + num);
	        } catch (AssertionError e) {
	            System.out.println("Assertion failed: " + e.getMessage());
	        } catch (Exception e) {
	            System.out.println("Other Exception: " + e);
	        }
	    }
	}

