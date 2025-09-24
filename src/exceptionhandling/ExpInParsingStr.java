package exceptionhandling;
//Exception while parsing a String
public class ExpInParsingStr {
	
	    public static void main(String[] args) {
	        String str1 = "123";     // valid number
	        String str2 = "abc";     // invalid number

	        try {
	            int num1 = Integer.parseInt(str1); // works fine
	            System.out.println("Parsed number: " + num1);

	            int num2 = Integer.parseInt(str2); // risky code
	            System.out.println("Parsed number: " + num2);
	        } 
	        catch (NumberFormatException e) {
	            System.out.println("Error: Cannot parse string to integer. Invalid format!");
	        } 
	        finally {
	            System.out.println("Parsing attempt completed.");
	        }
	    }
	}
