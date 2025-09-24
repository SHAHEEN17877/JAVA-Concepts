package thread;
//yield() is a static method of the Thread class.
//
//Tells the thread scheduler that the current thread is willing to pause and give other threads of the same or higher priority a chance to execute.
//
//Not guaranteed → depends on JVM and OS scheduler.
//
//Mostly used for testing, learning, or fine-tuning scheduling.

	class MyThread1 extends Thread {
	    public void run() {
	        for (int i = 1; i <= 5; i++) {
	            System.out.println(getName() + " - Step " + i);

	            // current thread suggests yielding
	            Thread.yield();
	        }
	    }
	}

public class Yield {

	    public static void main(String[] args) {
	        MyThread t1 = new MyThread();
	        MyThread t2 = new MyThread();

	        t1.setName("Thread-1");
	        t2.setName("Thread-2");

	        t1.start();
	        t2.start();
	    }
	}
//Used to improve responsiveness of multithreaded programs.
//
//Doesn’t release any locks/monitors.
//
//Best combined with other methods like sleep() or join() for predictable coordination.
//
//Rarely used in real-world apps (more useful in experiments/demos).
//
