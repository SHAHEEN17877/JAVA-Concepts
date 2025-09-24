package staticblock;
//anonymous runnable class
//It is an anonymous inner class that implements the Runnable interface.
//
//Used to create and run a thread without writing a separate Runnable implementation class.
//
//Very common for quick, one-time tasks.
public class Runnables {

	    public static void main(String[] args) {
	        // Creating a thread with an anonymous Runnable
	        Thread t = new Thread(new Runnable() {
	            @Override
	            public void run() {
	                System.out.println("Thread is running...");
	            }
	        });

	        t.start();
	    }
	}
