package exceptionhandling;

public class Heirarchy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}
//Object
//|
//Throwable
//-------------------
//|                 |
//Error           Exception
//       |
//--------------------------------
//|                              |
//Checked Exceptions           Unchecked Exceptions
//(Compile-time exceptions)     (Runtime exceptions)
//
//Throwable → Superclass for all errors and exceptions.
//
//Error → Serious problems that cannot usually be handled (e.g., OutOfMemoryError, StackOverflowError).
//
//Exception → Conditions a program might want to catch.
//
//Checked Exceptions → Must be handled at compile time.
//
//Examples: IOException, SQLException, ClassNotFoundException
//
//Unchecked Exceptions (RuntimeExceptions) → Occur during runtime, not checked at compile time.
//
//Examples: ArithmeticException, NullPointerException, ArrayIndexOutOfBoundsException, NumberFormatException
//
//2. Exception Handling Keywords
//
//try → Defines a block of code where exceptions may occur.
//
//catch → Handles the exception.
//
//finally → Defines a block of code that always executes (cleanup code).
//
//throw → Used to explicitly throw an exception.
//
//throws → Declares exceptions a method can throw.
