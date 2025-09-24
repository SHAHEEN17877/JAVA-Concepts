package exceptionhandling;

public class AssertHandsOn {

	    public static void main(String[] args) {
	        int[] arr = {10, 20, 30};
	        int index = 3;

	        // Assert index must be within array bounds
	        assert index >= 0 && index < arr.length : "Index out of bounds!";

	        System.out.println("Value at index: " + arr[index]);
	    }
	}

