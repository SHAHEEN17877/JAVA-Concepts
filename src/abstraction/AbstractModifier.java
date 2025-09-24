package abstraction;


	abstract class Monkey {
	    abstract void sound(); // abstract method (no body)
	    void sleep() {         // concrete method
	        System.out.println("ping...");
	    }
	}

	class Dogyy extends Monkey {
	    void sound() {
	        System.out.println("Bark");
	    }
	}

public class AbstractModifier {
	    public static void main(String[] args) {
	    	Monkey a = new Dogyy();  // Polymorphism
	        a.sound();  // Bark
	        a.sleep();  // Sleeping...
	    }
	}
//
//Cannot be instantiated directly.
//
//May have abstract (unimplemented) methods.
//
//Can also have concrete (normal) methods.
//
//Abstract method:
//
//Declared without implementation.
//
//Must be overridden in the subclass.
