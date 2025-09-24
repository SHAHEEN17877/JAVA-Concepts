package exceptionhandling;
//Exception Handling is a mechanism in Java used to handle runtime errors, so the normal flow of the application can be maintained.
//An exception is an unwanted or unexpected event that occurs during the execution of a program and disrupts the normal flow of instructions
public class Ex1 {

	    public static void main(String[] args) {
	        try {
	            int a = 10, b = 0;
	            int result = a / b; // risky code
	            System.out.println("Result: " + result);
	        } catch (ArithmeticException e) {
	            System.out.println("Error: Division by zero is not allowed!");
	        } finally {
	            System.out.println("Execution completed.");
	        }
	    }
	}

//Why Exception Handling?
//
//To avoid abnormal termination of the program.
//
//To provide a way to gracefully handle errors.
//
//To separate error-handling code from normal code.
//
//To identify and fix runtime issues like invalid input, file not found, database errors, divide by zero, etc.
//
//Hierarchy of Exceptions in Java
//
//Throwable (superclass of all errors and exceptions)
//
//Exception (can be handled)
//
//Checked Exceptions (compile-time, e.g., IOException, SQLException)
//
//Unchecked Exceptions (runtime, e.g., NullPointerException, ArithmeticException)
//
//Error (cannot be handled, e.g., OutOfMemoryError, StackOverflowError)
//
//Keywords used in Exception Handling
//
//try – Block of code to test for exceptions.
//
//catch – Block of code that handles the exception.
//
//finally – Block of code that always executes (cleanup code).
//
//throw – Used to explicitly throw an exception.
//
//throws – Declares exceptions that a method might throw.
