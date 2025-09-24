package thread;
//Every thread in Java has its own identity, which makes it distinguishable from other threads.
//This identity is defined by:
//
//Thread ID → A unique long number assigned by JVM.
//
//Thread Name → A human-readable name (default: "Thread-0", "Thread-1", etc., or user-defined).
//
//Thread Priority → A number (1 to 10) that suggests scheduling preference.
//
//Thread State → Current state (NEW, RUNNABLE, BLOCKED, WAITING, TIMED_WAITING, TERMINATED).
//
//🔹 Important Methods for Thread Identity
//Method	Description
//getId()	Returns unique ID of the thread.
//getName()	Returns name of the thread.
//setName(String)	Changes the thread’s name.
//getPriority()	Returns thread priority (default 5).
//getState()	Returns the current state of the thread.
//currentThread()	Returns reference to the currently running thread.


	public class ThreadIdentity extends Thread {
	    public void run() {
	        Thread t = Thread.currentThread();
	        System.out.println("Running: " + t.getName());
	        System.out.println("ID: " + t.getId());
	        System.out.println("Priority: " + t.getPriority());
	        System.out.println("State: " + t.getState());
	    }

	    public static void main(String[] args) {
	        ThreadIdentity t1 = new ThreadIdentity();
	        ThreadIdentity t2 = new ThreadIdentity();

	        t1.setName("Worker-1");
	        t2.setName("Worker-2");

	        t1.start();
	        t2.start();

	        // Main thread identity
	        Thread main = Thread.currentThread();
	        System.out.println("Main Thread Name: " + main.getName());
	        System.out.println("Main Thread ID: " + main.getId());
	    }
	}
//	Thread IDs are unique during a JVM run, but may repeat if JVM restarts.
//
//	Main thread is automatically created when the program starts, usually with ID = 1.
//
//	Naming threads (setName()) makes debugging easier.
