package thread;

public class GcDemo {

	    @Override
	    protected void finalize() throws Throwable {
	        System.out.println("Garbage Collector called, object deleted: " + this);
	    }

	    public static void main(String[] args) {
	        // Creating objects
	        GcDemo obj1 = new GcDemo();
	        GcDemo obj2 = new GcDemo();

	        // Making objects eligible for GC
	        obj1 = null;        // obj1 object becomes unreachable
	        obj2 = null;        // obj2 object becomes unreachable

	        // Requesting JVM for Garbage Collection
	        System.gc();

	        System.out.println("End of main method");
	    }
	}
