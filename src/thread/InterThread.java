package thread;
//. InterThread Communication
//Inter-thread communication is the mechanism that allows threads to communicate and coordinate with each other.
//
//Used when one thread’s action depends on another thread’s action.
//
//Achieved using methods from the Object class:
//
//wait()
//
//notify()
//
//notifyAll()


	class SharedData {
	    private int data;
	    private boolean hasData = false;

	    public synchronized void produce(int value) {
	        while (hasData) { // wait if data not consumed yet
	            try { wait(); } catch (InterruptedException e) {}
	        }
	        data = value;
	        System.out.println("Produced: " + data);
	        hasData = true;
	        notify(); // notify consumer
	    }

	    public synchronized void consume() {
	        while (!hasData) { // wait if no data yet
	            try { wait(); } catch (InterruptedException e) {}
	        }
	        System.out.println("Consumed: " + data);
	        hasData = false;
	        notify(); // notify producer
	    }
	}

	public class InterThread {
	    public static void main(String[] args) {
	        SharedData shared = new SharedData();

	        Thread producer = new Thread(() -> {
	            for (int i = 1; i <= 5; i++) {
	                shared.produce(i);
	                try { Thread.sleep(500); } catch (InterruptedException e) {}
	            }
	        });

	        Thread consumer = new Thread(() -> {
	            for (int i = 1; i <= 5; i++) {
	                shared.consume();
	                try { Thread.sleep(500); } catch (InterruptedException e) {}
	            }
	        });

	        producer.start();
	        consumer.start();
	    }
	}

//If we only use synchronized, threads will run one after another, but they won’t know when to wait or resume.
//👉 Inter-thread communication allows threads to pause and resume in a controlled way.