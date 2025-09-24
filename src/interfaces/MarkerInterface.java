package interfaces;
//A Marker Interface is an interface that does not contain any methods or fields.
//It’s just an empty interface used to mark or tag a class so that the JVM or other frameworks can recognize that the class has some special


	// Marker Interface (no methods inside)
	interface MyMarker {
	}

	// A class implementing Marker Interface
	class MyClass implements MyMarker {
	    public void display() {
	        System.out.println("MyClass object is created!");
	    }
	}
	public class MarkerInterface {
	    public static void main(String[] args) {
	        MyClass obj = new MyClass();
	        obj.display();

	        // Checking if obj is marked with MyMarker
	        if (obj instanceof MyMarker) {
	            System.out.println("This class is marked with MyMarker interface.");
	        } else {
	            System.out.println("This class is NOT marked.");
	        }
	    }
	}



