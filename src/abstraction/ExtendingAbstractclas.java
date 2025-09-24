package abstraction;



	// Abstract class
	abstract class Animal {
	    // Abstract method (no body)
	    abstract void sound();

	    // Concrete method (has a body)
	    void sleep() {
	        System.out.println("Sleeping...");
	    }
	}

	// Subclass extending abstract class
	class Dog extends Animal {
	    @Override
	    void sound() {
	        System.out.println("Dog barks: Woof Woof!");
	    }
	}

	// Another subclass
	class Cat extends Animal {
	    @Override
	    void sound() {
	        System.out.println("Cat meows: Meow Meow!");
	    }
	}

	public class ExtendingAbstractclas {
	    public static void main(String[] args) {
	        Animal dog = new Dog();  // Upcasting
	        dog.sound();             // Calls Dog's implementation
	        dog.sleep();             // Calls Animal's concrete method

	        Animal cat = new Cat();  // Upcasting
	        cat.sound();
	        cat.sleep();
	    }
	}


