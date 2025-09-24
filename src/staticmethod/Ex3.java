package staticmethod;
//Static Method Calling Another Static Method
public class Ex3 {

	    static void sayHi() {
	        System.out.println("Hi!");
	    }

	    static void welcome() {
	        sayHi(); // calling another static method
	        System.out.println("Welcome to Java");
	    }

	    public static void main(String[] args) {
	        welcome();
	    }
	}


