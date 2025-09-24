package staticblock;
//A static block is a block of code that runs once
//when the class is loaded into memory — before the main method or any object is created.
public class Ex1 {


		// TODO Auto-generated method stub
		static {
	        System.out.println("Static Block Executed");
	    }

	    public static void main(String[] args) {
	        System.out.println("Main Method Executed");
	    }

	}


//Used for static variable initialization or setup
