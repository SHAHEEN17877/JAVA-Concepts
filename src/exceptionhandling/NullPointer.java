package exceptionhandling;
//NullPointerException
//It occurs when you try to use an object reference that has not been initialized (i.e., it points to null).

//It is a runtime exception (unchecked).
public class NullPointer {

	    public static void main(String[] args) {
	        String str = null;  

	        try {
	            System.out.println("Length: " + str.length());  // risky code
	        } 
	        catch (NullPointerException e) {
	            System.out.println("Error: Attempted to access a null object!");
	        } 
	        finally {
	            System.out.println("Execution completed.");
	        }
	    }
	}

