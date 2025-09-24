package thread;
//Executor Framework Introduction
//What is it?
//
//Introduced in Java 5 (java.util.concurrent package).
//
//Provides a higher-level replacement for manually creating threads.
//
//Manages a pool of threads to efficiently execute tasks.
//
//Decouples task submission from thread management.
//

	import java.util.concurrent.*;

	public class ExecutorFramework {
    public static void main(String[] args) {
        ExecutorService executor = Executors.newFixedThreadPool(3);

        Runnable task1 = () -> {
            System.out.println(Thread.currentThread().getName() + " is running task1");
        };

        Runnable task2 = () -> {
            System.out.println(Thread.currentThread().getName() + " is running task2");
        };

        executor.execute(task1);
        executor.execute(task2);

        executor.shutdown(); // shutdown after tasks complete
    }
}
	//2. Why Executors? (Advantages over Thread class)
			//
			//✅ Reuses threads (via thread pool).
			//
			//✅ Handles task scheduling automatically.
			//
			//✅ Can limit max threads (avoids resource exhaustion).
			//
			//✅ Supports return values using Callable + Future.
			//
			//✅ Easier error handling.
			//
			//✅ More scalable and maintainable than traditional threads.


