package thread;
//A synchronized block in Java is a smaller section of code inside a method that is synchronized.
//A synchronized block in Java is a smaller section of code inside a method that is synchronized.
//
//Unlike a synchronized method (which locks the whole method), a synchronized block allows you to lock only a specific piece of code.
//
//This improves performance, since only the critical section is locked, not the entire method.is improves performance, since only the critical section is locked, not the entire method.



////Object-level lock → when you synchronize an instance method or use synchronized(this)
	class Printer {
	    public void printMessage(String msg) {
	        synchronized (this) {  // lock on the current object
	            System.out.print("[" + msg);
	            try { Thread.sleep(500); } catch (InterruptedException e) {}
	            System.out.println("]");
	        }
	    }
	}

	public class SynchroBlock {
	    public static void main(String[] args) {
	        Printer printer = new Printer();

	        Thread t1 = new Thread(() -> printer.printMessage("Hello"));
	        Thread t2 = new Thread(() -> printer.printMessage("World"));

	        t1.start();
	        t2.start();
	    }
	}


//
//Class-level lock → when you synchronize a static method or use synchronized(ClassName.class)
//	class Bank {
//	    private static int balance = 1000;
//
//	    public static void deposit(int amount) {
//	        synchronized (Bank.class) {   // class-level lock
//	            balance += amount;
//	            System.out.println(Thread.currentThread().getName() + " deposited, Balance: " + balance);
//	        }
//	    }
//	}
//
//	public class ClassSyncBlockDemo {
//	    public static void main(String[] args) {
//	        Thread t1 = new Thread(() -> Bank.deposit(500), "Thread-1");
//	        Thread t2 = new Thread(() -> Bank.deposit(1000), "Thread-2");
//
//	        t1.start();
//	        t2.start();
//	    }
//	}
