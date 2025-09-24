package thread;
//Synchronization in Java is a mechanism to control the access of multiple threads to shared resources.
//
//Without synchronization, multiple threads may interfere with each other’s operations → leading to data inconsistency.
//
//Example: Two threads trying to update the same bank account balance at the same time


	class Counter {
	    int count = 0;

	    // synchronized method
	    public synchronized void increment() {
	        count++;
	    }
	}

	public class Synchronization {
	    public static void main(String[] args) throws InterruptedException {
	        Counter counter = new Counter();

	        Thread t1 = new Thread(() -> {
	            for (int i = 1; i <= 1000; i++) {
	                counter.increment();
	            }
	        });

	        Thread t2 = new Thread(() -> {
	            for (int i = 1; i <= 1000; i++) {
	                counter.increment();
	            }
	        });

	        t1.start();
	        t2.start();

	        t1.join();
	        t2.join();

	        System.out.println("Final Count: " + counter.count);
	    }
	}

//Prevents race conditions.
//
//Ensures thread safety.
//
//Guarantees data consistency.

//Types of Synchronization
//
//Synchronized Method → entire method is synchronized.
//
//Synchronized Block → only a portion of code is synchronized.
//
//Static Synchronization → locks at the class level, not object level.
