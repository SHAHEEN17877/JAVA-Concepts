package thread;
//Runnable is a functional interface (only one method: run()).
//
//It represents a task that can be executed by a thread.
//
//Preferred over extending Thread because:
//
//Java allows only single inheritance (so extending Thread blocks other inheritance).
//
//Separation of task from thread (Runnable = task, Thread = execution).


	class MyTask implements Runnable {
	    public void run() {
	        for (int i = 1; i <= 5; i++) {
	            System.out.println(Thread.currentThread().getName() + " - Count: " + i);
	            try {
	                Thread.sleep(500); // simulate work
	            } catch (InterruptedException e) {
	                e.printStackTrace();
	            }
	        }
	    }
	}
	public class RunnableInterface {
	    public static void main(String[] args) {
	        MyTask task = new MyTask();

	        Thread t1 = new Thread(task, "Worker-1");
	        Thread t2 = new Thread(task, "Worker-2");

	        t1.start();
	        t2.start();
	    }
	}

//Steps to Use Runnable
//
//Create a class that implements Runnable.
//
//Override the run() method (this contains the code to execute in the thread).
//
//Create a Thread object and pass the Runnable object to it.
//
//Start the thread using start().
