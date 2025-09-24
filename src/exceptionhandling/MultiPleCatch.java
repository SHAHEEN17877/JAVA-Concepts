package exceptionhandling;
//A try block can throw different types of exceptions.

//To handle them separately, we use multiple catch blocks.

//Each catch block handles a specific exception.
public class MultiPleCatch {

	    public static void main(String[] args) {
	        try {
	            int[] arr = new int[3];
	            arr[5] = 10; // ArrayIndexOutOfBoundsException

	            String str = null;
	            System.out.println(str.length()); // NullPointerException
	        } 
	        catch (ArrayIndexOutOfBoundsException e) {
	            System.out.println("Error: Invalid array index!");
	        } 
	        catch (NullPointerException e) {
	            System.out.println("Error: Null reference accessed!");
	        } 
	        catch (Exception e) {
	            System.out.println("General Exception: " + e.getMessage());
	        }
	    }
	}
