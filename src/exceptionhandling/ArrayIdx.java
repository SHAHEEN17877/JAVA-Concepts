package exceptionhandling;
//ArrayIndexOutOfBoundException
//t occurs when you try to access an array element using an index that is less than 0 or greater than/equal to the array size.

//It is a runtime exception (unchecked).
public class ArrayIdx {

	
	    public static void main(String[] args) {
	        int[] numbers = {10, 20, 30, 40};

	        // Valid access
	        System.out.println("Element at index 2: " + numbers[2]);

	        // Invalid access
	        System.out.println("Element at index 5: " + numbers[5]); // Exception
	    }
	}
