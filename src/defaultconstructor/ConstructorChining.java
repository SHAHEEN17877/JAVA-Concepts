package defaultconstructor;
//Constructor Chaining means calling one constructor from another within the same class or from the parent class.
//
//Achieved using this() → calls another constructor in the same class.
//
//Achieved using super() → calls parent class constructor.


	class A {
	    A() {
	        System.out.println("A's constructor");
	    }
	}

	class B extends A {
	    B() {
	        this(10); // calls B(int)
	        System.out.println("B's no-arg constructor");
	    }

	    B(int x) {
	        super(); // calls A()
	        System.out.println("B's constructor with value: " + x);
	    }
	}

	public class ConstructorChining {
	    public static void main(String[] args) {
	        B obj = new B();
	    }
	}



//this() → calls another constructor in the same class.
//
//super() → calls parent class constructor.
//
//this() or super() must be the first statement in a constructor.
//
//If you don’t write super(), Java automatically calls parent’s no-arg constructor.
//
//Helps in code reusability and avoids duplication.