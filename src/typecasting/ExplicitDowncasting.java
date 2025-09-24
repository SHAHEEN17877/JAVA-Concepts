package typecasting;
//When you upcast an object (from subclass to superclass), you may later want
//to access subclass-specific methods — and for that, you need to downcast.


	class Animal {
	    void makeSound() {
	        System.out.println("Animal makes a sound");
	    }
	}

	class Dog extends Animal {
	    void bark() {
	        System.out.println("Dog barks");
	    }
	}

	public class ExplicitDowncasting {
	    public static void main(String[] args) {

	        // Upcasting (automatic)
	        Animal a = new Dog();

	        // Downcasting (explicit)
	        Dog d = (Dog) a;

	        // Now we can call both superclass and subclass methods
	        d.makeSound();  // from Animal
	        d.bark();       // from Dog
	    }
	
}
