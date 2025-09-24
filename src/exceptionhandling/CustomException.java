package exceptionhandling;
//Java provides many built-in exceptions (IOException, NullPointerException, etc.), but sometimes we need our own exception class to handle specific business logic.
//
//A Custom Exception is a user-defined class that extends:
//
//Exception → for checked exceptions (must be declared/handled).
//
//RuntimeException → for unchecked exceptions (optional handling).


	// Step 1: Create custom exception
	class InvalidAgeException extends Exception {
	    public InvalidAgeException(String message) {
	        super(message);
	    }
	}

	// Step 2: Use custom exception in logic
	class Voter {
	    void checkEligibility(int age) throws InvalidAgeException {
	        if (age < 18) {
	            throw new InvalidAgeException("Age must be 18 or above to vote!");
	        } else {
	            System.out.println("Eligible to vote.");
	        }
	    }
	}

	// Step 3: Handle exception
	public class CustomException {
	    public static void main(String[] args) {
	        Voter voter = new Voter();
	        try {
	            voter.checkEligibility(15);  // invalid
	        } catch (InvalidAgeException e) {
	            System.out.println("Caught Exception: " + e.getMessage());
	        }
	    }
	}
