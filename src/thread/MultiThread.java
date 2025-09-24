package thread;
//Multi-threading = running multiple threads at the same time.
//
//Each thread is like a separate path of execution inside the same program.
//
//Enables concurrency (tasks run independently, sometimes in parallel).
//
//Useful for faster execution and responsive applications.


	class Task1 extends Thread {
	    public void run() {
	        for (int i = 1; i <= 5; i++) {
	            System.out.println("Task 1 - Step " + i);
	            try {
	                Thread.sleep(500); // pause for half a second
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	}

	class Task2 extends Thread {
	    public void run() {
	        for (int i = 1; i <= 5; i++) {
	            System.out.println("Task 2 - Step " + i);
	            try {
	                Thread.sleep(500);
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	}

	public class MultiThread {
	    public static void main(String[] args) {
	        Task1 t1 = new Task1();
	        Task2 t2 = new Task2();

	        t1.start(); // starts Task1 in a separate thread
	        t2.start(); // starts Task2 in a separate thread

	        System.out.println("Main thread finished starting tasks...");
	    }
	}
