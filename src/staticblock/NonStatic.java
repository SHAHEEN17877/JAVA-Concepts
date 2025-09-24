package staticblock;
//A non-static inner class (also called an inner class) is a class defined inside another class without the static keyword.
//
//It is associated with an object of the outer class.
//
//This means it cannot exist without creating an object of the outer class.


	class Outer {
	    private String message = "Hello from Outer class!";

	    // Non-static Inner Class
	    class Inner {
	        void display() {
	            System.out.println("Message: " + message);
	        }
	    }
	}

	public class NonStatic {
	    public static void main(String[] args) {
	        // First create Outer class object
	        Outer outer = new Outer();

	        // Then create Inner class object using outer
	        Outer.Inner inner = outer.new Inner();

	        // Call method
	        inner.display();
	    }
	}
//	Logical grouping of classes – Keeps related classes together (e.g., Engine inside Car).
//
//	Encapsulation – Can access all members (even private) of the outer class.
//
//	Access to outer class instance – Directly uses outer class variables/methods without extra objects.
//
//	Cleaner code – Avoids creating unnecessary standalone classes.
//
//	Tight coupling – Inner class is strongly tied to the outer class, useful when they depend on each other.
//
//	Event handling & callbacks – Common in GUI programming (Swing, JavaFX).
//
//	Better readability & maintenance – Shows the relationship between classes clearly.