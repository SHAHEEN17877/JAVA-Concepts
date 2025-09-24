package staticobjref;
//Create object reference in a static block

	class Demo {
	    static Demo objRef; // Static object reference

	    // Constructor
	    Demo() {
	        System.out.println("Demo constructor called");
	    }

	    // Static block to create object reference
	    static {
	        objRef = new Demo(); // Creating object and assigning to static reference
	        System.out.println("Static block executed");
	    }

	    void display() {
	        System.out.println("Display method called");
	    }
	    public class Ex1 {

	    public static void main(String[] args) {
	        // Accessing the object through the static reference
	        objRef.display();
	    }
	}


}
	//This happens once when the class is loaded

//You can use objRef anywhere in static context (like main)
//Complex logic, multiple steps, or conditional setup
