package thread;
//A single-threaded program has only one thread (the main thread).
//
//Tasks execute sequentially (one after another).
//
//No concurrency or parallelism.
public class SingleThread {

	    public static void main(String[] args) {
	        System.out.println("Program started...");

	        task1();  // executed first
	        task2();  // executed second
	        task3();  // executed third

	        System.out.println("Program finished.");
	    }

	    static void task1() {
	        System.out.println("Task 1 running...");
	    }

	    static void task2() {
	        System.out.println("Task 2 running...");
	    }

	    static void task3() {
	        System.out.println("Task 3 running...");
	    }
	}
//imagine you’re writing a program to:
//
//Read user input
//
//Validate it
//
//Save to a database
//
//👉 This flow must happen step by step (you can’t validate before reading input).
//So single-threading is ideal here.


//8 disadvantages of traditional thread creation in short:
//
//Manual management → You must create/start/stop threads yourself.
//
//Resource heavy → Too many threads = memory issues.
//
//No reuse → Once finished, a thread can’t be restarted.
//
//Hard control → No built-in thread pool or limit.
//
//Unpredictable scheduling → Output may differ every run.
//
//No return values → run() can’t return results.
//
//Error handling hard → Exceptions in threads are tricky.
//
//Poor scalability → Not suitable for large apps/servers.
