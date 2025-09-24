package thread;
//Calculating Time
public class CalculatingTime {

	    public static void main(String[] args) {
	        long start = System.currentTimeMillis();

	        // Code to measure
	        for (int i = 0; i < 1000000; i++) {
	            Math.sqrt(i);
	        }

	        long end = System.currentTimeMillis();
	        System.out.println("Execution time: " + (end - start) + " ms");
	    }
	}

