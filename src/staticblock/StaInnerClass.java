package staticblock;
//Static Inner Classes With Static Members
public class StaInnerClass {

	    static int outerStatic = 100;
	    int outerNonStatic = 200;

	    // Static Inner Class
	    static class InnerClass {
	        static int innerStatic = 50; // static member inside inner class
	        int innerNonStatic = 25;

	        static void displayStatic() {
	            System.out.println("Inner Static Value: " + innerStatic);

	            // Can access outer class static members
	            System.out.println("Outer Static Value: " + outerStatic);

	            // ❌ Cannot access outer non-static directly
	            // System.out.println(outerNonStatic); // Error
	        }

	        void displayNonStatic() {
	            System.out.println("Inner Non-Static Value: " + innerNonStatic);
	            System.out.println("Inner Static Value: " + innerStatic);
	        }
	    }

	    public static void main(String[] args) {
	        // Accessing static members of inner class
	    	StaInnerClass .InnerClass.displayStatic();

	        // Accessing non-static members of inner class (need object)
	    	StaInnerClass .InnerClass innerObj = new StaInnerClass .InnerClass();
	        innerObj.displayNonStatic();
	    }
	}

//Static Inner Class
//
//A static inner class (also called nested static class) is declared with the static keyword inside another class.
//
//Unlike normal inner classes, a static inner class does not need an outer class object to be created.
//
//It can have both static and non-static members.
//
//But: only static members of the outer class can be accessed directly