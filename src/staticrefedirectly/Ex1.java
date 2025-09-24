package staticrefedirectly;
//Create a static reference directly

	class Demo {
	    // Static reference initialized directly
	    static Demo objRef = new Demo();

	    // Constructor
	    Demo() {
	        System.out.println("Demo constructor called");
	    }

	    void display() {
	        System.out.println("Display method called");
	    }
	    public class Ex1 {

	    public static void main(String[] args) {
	        // Access the same object via the static reference
	        objRef.display();
	    }
	}

	}
	//Simple single‑line assignments
