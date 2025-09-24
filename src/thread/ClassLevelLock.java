package thread;
//A class-level lock is used to synchronize static methods or synchronized blocks with the class object.
//
//Since static methods/variables belong to the class (not objects) → only one lock per class exists, no matter how many objects are created.
//
//If one thread is executing a static synchronized method, no other thread (from any object of that class) can execute any static synchronized method of that class until the lock is released.


	class MyClass {
	    // static variable (shared across all objects)
	    static int count = 0;

	    // static synchronized method
	    public static synchronized void increment(String threadName) {
	        for (int i = 1; i <= 5; i++) {
	            count++;
	            System.out.println(threadName + " -> Count: " + count);
	            try { Thread.sleep(500); } catch (InterruptedException e) {}
	        }
	    }
	}

	public class ClassLevelLock {
	    public static void main(String[] args) {
	        MyClass obj1 = new MyClass();
	        MyClass obj2 = new MyClass();

	        Thread t1 = new Thread(() -> MyClass.increment("Thread-1"));
	        Thread t2 = new Thread(() -> MyClass.increment("Thread-2"));

	        t1.start();
	        t2.start();
	    }
	}
//	Protecting static variables.
//
//	Making static methods thread-safe.
//
//	Ensuring synchronization across all objects of a class.
//
//	Preventing race conditions in shared/global resources.
//
//	Implementing thread-safe Singleton patterns.
//
