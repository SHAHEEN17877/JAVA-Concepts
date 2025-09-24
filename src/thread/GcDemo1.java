package thread;
//Requesting for Garbage Collection
public class GcDemo1 {

	    @Override
	    protected void finalize() throws Throwable {
	        System.out.println("Garbage Collector called, object deleted: " + this);
	    }

	    public static void main(String[] args) {
	    	GcDemo1  obj1 = new GcDemo1 ();
	    	GcDemo1  obj2 = new GcDemo1 ();

	        obj1 = null;
	        obj2 = null;

	        System.out.println("Requesting garbage collection...");

	        // Requesting GC
	        System.gc();  
	        // OR: Runtime.getRuntime().gc();

	        System.out.println("End of main method");
	    }
	}

//va provides two main ways to request GC, but remember:
//👉 The JVM decides when to actually run garbage collection.
//
//Using System.gc()
//
//System.gc();
//
//
//Requests the JVM to perform garbage collection.
//
//It may or may not run immediately.
//
//Using Runtime.getRuntime().gc()
//
//Runtime.getRuntime().gc();
//
//
//Same as System.gc(), just another way.
//
//Calls the JVM’s garbage collector.
