package thread;
//It’s a static method in the Thread class (java.lang.Thread).
//
//Used to pause the execution of the current thread for a given time (in milliseconds, optionally nanoseconds).
//
//While sleeping:
//
//The thread is still alive but not running.
//
//After the time expires, the thread moves back to the Runnable state.
public class Sleep {

	    public static void main(String[] args) {
	        System.out.println("Program started...");

	        for (int i = 1; i <= 5; i++) {
	            System.out.println("Count: " + i);
	            try {
	                Thread.sleep(1000); // sleep for 1 second
	            } catch (InterruptedException e) {
	                System.out.println("Thread interrupted: " + e);
	            }
	        }

	        System.out.println("Program finished!");
	    }
	}
//The sleep() method is used to:
//
//Pause execution → Temporarily stop a thread from running.
//
//Simulate delays → Useful in animations, polling, retry logic, or scheduled tasks.
//
//Reduce CPU usage → Prevents continuous tight loops that consume 100% CPU.
//
//Coordinate threads → Helps when you want multiple threads to execute at interval