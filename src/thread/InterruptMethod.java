package thread;
//interrupt() is a method in the Thread class.
//
//It is used to signal a thread to stop what it’s doing.
//
//But ⚠️ it does not forcibly stop the thread. Instead:
//
//If the thread is sleeping/waiting/joining, it throws InterruptedException.
//
//If the thread is running normally, the interrupt flag is set (true) and must be checked manually with isInterrupted().
//Example 2: Interrupting Active Thread (Checking Flag)

	class MyTask1 implements Runnable {
	    public void run() {
	        for (int i = 1; i <= 10; i++) {
	            if (Thread.currentThread().isInterrupted()) {
	                System.out.println(Thread.currentThread().getName() + " was interrupted, stopping task...");
	                return; // stop task
	            }
	            System.out.println(Thread.currentThread().getName() + " - Step " + i);
	            try {
	                Thread.sleep(500);
	            } catch (InterruptedException e) {
	                System.out.println(Thread.currentThread().getName() + " interrupted during sleep, stopping...");
	                return;
	            }
	        }
	    }
	}

	public class InterruptMethod {
	    public static void main(String[] args) {
	        Thread t1 = new Thread(new MyTask(), "Worker-Thread");
	        t1.start();

	        try {
	            Thread.sleep(2000); // let it run a bit
	        } catch (InterruptedException e) {}

	        t1.interrupt(); // send interrupt signal
	    }
	}

