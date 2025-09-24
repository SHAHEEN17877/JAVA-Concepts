package exceptionhandling;
//The finally block in Java is used with try-catch.
//
//It always executes, regardless of whether an exception occurred or not.
//
//Used mainly for resource cleanup (like closing files, database connections, etc.).
public class Finally {

	    public static void main(String[] args) {
	        try {
	            int a = 10 / 0;   // ArithmeticException
	        } catch (ArithmeticException e) {
	            System.out.println("Exception: " + e);
	        } finally {
	            System.out.println("Finally block executed even after exception!");
	        }
	    }}
