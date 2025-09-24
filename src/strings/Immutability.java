package strings;
//Immutability in Action

public class Immutability {

	    public static void main(String[] args) {
	        String s1 = "Hello";
	        System.out.println("Before: " + s1);

	        s1 = s1 + " World";   // creates a NEW object
	        System.out.println("After: " + s1);
	    }
	}

//An object is immutable if its state (value) cannot be changed after creation.
//
//In Java, Strings are immutable → every modification creates a new String object instead of changing the old one.
