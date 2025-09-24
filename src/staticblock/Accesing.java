package staticblock;
//Accessing Outer Class Members


//A non-static inner class can directly access all members (variables, methods) of the outer class, including private.
//
//If local variables of inner and outer class have the same name, we use OuterClassName.this.member to resolve conflicts.
//
//To create an inner class object, we must first create the outer class object.


	class Outerrrr {
	    private String msg = "Hello from Outer!";

	    class Inner {
	        void display() {
	            // Direct access to outer's private member
	            System.out.println(msg);
	        }
	    }
	}

	public class Accesing {
	    public static void main(String[] args) {
	        Outer outer = new Outer();            // outer object
	        Outer.Inner inner = outer.new Inner(); // inner object
	        inner.display();
	    }
	}

