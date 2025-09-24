package thread;
//Create a pool of threads

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

	class Task implements Runnable {
	    private String name;

	    public Task(String name) {
	        this.name = name;
	    }

	    @Override
	    public void run() {
	        System.out.println("Task " + name + " is running by " 
	                           + Thread.currentThread().getName());
	        try {
	            Thread.sleep(2000); // Simulate some work
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }
	        System.out.println("Task " + name + " finished by " 
	                           + Thread.currentThread().getName());
	    }
	}
	public class ThreadPool {
	    public static void main(String[] args) {
	        // Create a pool of 3 threads
	        ExecutorService executor = Executors.newFixedThreadPool(3);

	        // Submit 6 tasks to the pool
	        for (int i = 1; i <= 6; i++) {
	            Task task = new Task("Task-" + i);
	            executor.submit(task);
	        }

	        // Shut down the pool after finishing tasks
	        executor.shutdown();
	    }
	}
	
//	
//	Executors.newFixedThreadPool(3) → Creates a pool of 3 worker threads.
//
//	When you submit tasks, at most 3 run simultaneously. Remaining tasks wait in a queue.
//
//	executor.shutdown() → Stops accepting new tasks and gracefully shuts down after finishing existing ones.
//
//	👉 Thread pools are used because creating new threads for every task is costly in terms of memory and CPU.
