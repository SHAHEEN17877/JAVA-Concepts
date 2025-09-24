package thread;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

//. Implement CheckProcessorTask
//CheckProcessorTask, which is a classic multithreading + ExecutorService example used in banking systems (processing multiple checks in parallel).


	class CheckProcessorTask implements Runnable {
	    private String checkSource;

	    public CheckProcessorTask(String checkSource) {
	        this.checkSource = checkSource;
	    }

	    @Override
	    public void run() {
	        System.out.println(Thread.currentThread().getName() 
	                           + " started processing check from " + checkSource);

	        try {
	            Thread.sleep(2000); // simulate time taken to process
	        } catch (InterruptedException e) {
	            e.printStackTrace();
	        }

	        System.out.println(Thread.currentThread().getName() 
	                           + " finished processing check from " + checkSource);
	    }
	}
	
	public class CheckProcessor {
	    public static void main(String[] args) {
	        // Sources of checks (like different bank branches)
	        String[] banks = {"HDFC", "ICICI", "SBI", "AXIS", "PNB"};

	        // Create a thread pool of size 3
	        ExecutorService executor = Executors.newFixedThreadPool(3);

	        // Assign each check source to the executor
	        for (String bank : banks) {
	            CheckProcessorTask task = new CheckProcessorTask(bank);
	            executor.execute(task);
	        }

	        executor.shutdown(); // stop accepting new tasks
	    }
	}


