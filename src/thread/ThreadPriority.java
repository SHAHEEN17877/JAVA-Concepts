package thread;
//Each Java thread is assigned a priority between 1 and 10.
//
//It acts as a hint to the thread scheduler (JVM + OS decides actual scheduling).
//
//Higher priority threads are more likely to be executed before lower ones, but not guaranteed (depends on JVM/OS).
//
//🔹 Thread Priority Range
//
//Thread.MIN_PRIORITY = 1 (lowest)
//
//Thread.NORM_PRIORITY = 5 (default)
//
//Thread.MAX_PRIORITY = 10 (highest)
//setPriority(int newPriority)	Sets thread priority (1–10).
//getPriority()	Returns thread priority.

	class MyThread extends Thread {
	    public void run() {
	        System.out.println(getName() + " with priority " + getPriority() + " is running");
	    }
	}

	public class ThreadPriority {

	    public static void main(String[] args) {
	        MyThread t1 = new MyThread();
	        MyThread t2 = new MyThread();
	        MyThread t3 = new MyThread();

	        t1.setName("LowPriorityThread");
	        t2.setName("NormalPriorityThread");
	        t3.setName("HighPriorityThread");

	        t1.setPriority(Thread.MIN_PRIORITY);   // 1
	        t2.setPriority(Thread.NORM_PRIORITY);  // 5 (default)
	        t3.setPriority(Thread.MAX_PRIORITY);   // 10

	        t1.start();
	        t2.start();
	        t3.start();
	    }
	}
