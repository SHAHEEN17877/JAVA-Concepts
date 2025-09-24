package staticblock;
//Static Inner Classes With Non Static Members

//A static inner class can have both static and non-static members.
//
//To access non-static members of a static inner class:
//👉 You must create an object of the inner class.
//
//A static inner class cannot directly access non-static members of the outer class (only static ones).
public class Demo1 {

	    static int outerStatic = 100;
	    int outerNonStatic = 200;

	    // Static Inner Class
	    static class InnerClass {
	        int innerNonStatic = 50;  // non-static member

	        void display() {
	            System.out.println("Inner Non-Static Value: " + innerNonStatic);

	            // Can access outer class static variable
	            System.out.println("Outer Static Value: " + outerStatic);

	            // ❌ Cannot access outer non-static directly
	            // System.out.println(outerNonStatic); // Error
	        }
	    }

	    public static void main(String[] args) {
	        // Creating object of static inner class
	    	Demo1.InnerClass innerObj = new Demo1.InnerClass();

	        // Accessing non-static member method
	        innerObj.display();
	    }
	}

