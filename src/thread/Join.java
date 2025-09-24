package thread;
//The join() method belongs to the Thread class.
//
//It allows one thread to wait for another thread to finish before continuing.
//
//Useful for ensuring sequential execution in a multithreaded program.

	class Worker extends Thread {
	    public void run() {
	        for (int i = 1; i <= 3; i++) {
	            System.out.println(Thread.currentThread().getName() + " - Step " + i);
	            try {
	                Thread.sleep(500); // simulate work
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	}

	public class Join {

	    public static void main(String[] args) {
	        Worker t1 = new Worker();
	        Worker t2 = new Worker();

	        t1.start();
	        try {
	            t1.join(); // Main waits for t1 to finish
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        t2.start(); // This will only start after t1 completes
	    }
	}
//	join() → wait until another thread completes.
//
//	join(ms) → wait at most ms milliseconds.
//
//	Common usage:
//
//	Sequential execution (one thread after another).
//
//	Waiting for worker/background threads to finish.
//
//	Coordinating multiple tasks before moving ahead.
//
