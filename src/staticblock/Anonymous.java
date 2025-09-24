package staticblock;
//Anonymous Inner Classes

	class Animal {
	    void sound() {
	        System.out.println("Animal makes a sound");
	    }
	}

	public class Anonymous {
	    public static void main(String[] args) {
	        // Anonymous inner class extending Animal
	        Animal dog = new Animal() {
	            @Override
	            void sound() {
	                System.out.println("Dog barks");
	            }
	        };

	        dog.sound(); // Calls overridden method
	    }
	}

//An anonymous inner class is a class without a name that is declared and instantiated in a single statement.
//It is usually used for overriding methods of a class or interface without formally creating a subclass.
//
//🔹 Why use Anonymous Inner Classes?
//
//Quick implementation – When you need a one-time use class.
//
//Reduce boilerplate code – No need to declare a separate class file.
//
//Event handling & Callbacks – Common in GUI (Swing, Android, JavaFX).
//
//Compact and readable – Good for short implementations.
//
//🔹 Types of Anonymous Inner Classes
//
//Extending a class
//
//Implementing an interface
//	interface Greeting {
//	    void sayHello();
//	}
//
//	public class Main {
//	    public static void main(String[] args) {
//	        // Anonymous inner class implementing interface
//	        Greeting greet = new Greeting() {
//	            @Override
//	            public void sayHello() {
//	                System.out.println("Hello, World!");
//	            }
//	        };
//
//	        greet.sayHello();
//	    }
//	}
