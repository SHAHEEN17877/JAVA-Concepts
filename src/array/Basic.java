package array;

public class Basic {

	    public static void main(String[] args) {
	        // Declare and initialize
	        int[] numbers = {10, 20, 30, 40, 50};

	        // Access elements
	        System.out.println("First element: " + numbers[0]);
	        System.out.println("Last element: " + numbers[numbers.length - 1]);

	        // Loop through array
	        for (int num : numbers) {
	            System.out.println(num);
	        }
	    }
	}
