package interfaces;

public class Ex1 {

	// Step 1: Define the interface
	interface Animal {
	    void sound();   // abstract method
	    void sleep();   // abstract method
	}

	// Step 2: Implement the interface in a class
	class Dog implements Animal {
	    public void sound() {
	        System.out.println("Dog barks 🐶");
	    }

	    public void sleep() {
	        System.out.println("Dog is sleeping... 😴");
	    }
	}

	// Step 3: Another class

}
//Achieve Abstraction
//
//Interfaces allow us to hide implementation details and only define what should be done, not how.
//
//Example: Animal interface only says "an animal should sound and sleep," but does not say how.
//
//Multiple Inheritance in Java
//
//Java does not support multiple inheritance with classes (to avoid ambiguity).
//
//But with interfaces, a class can implement multiple interfaces.