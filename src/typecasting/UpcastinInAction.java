package typecasting;
//Upcasting is the process of converting a subclass reference into a superclass reference.

//👉 It is done automatically by Java (implicit casting).
//👉 It is safe and does not require a cast.

	class Animals {
	    void makeSound() {
	        System.out.println("Animal makes sound");
	    }
	}

	class Cat extends Animals {
	    void meow() {
	        System.out.println("Cat says Meow");
	    }
	}

	public class UpcastinInAction {
	    public static void main(String[] args) {

	        // Upcasting: Cat object is treated as an Animal
	        Animals a = new Cat();  // Implicit upcasting

	        a.makeSound();         // ✅ Allowed (defined in Animal)
	        // a.meow();           // ❌ Not allowed (not defined in Animal)

	        // Downcasting (optional if you need Cat-specific methods)
	        // Cat c = (Cat) a;
	        // c.meow();
	    }
	}
