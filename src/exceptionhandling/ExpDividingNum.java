package exceptionhandling;
import java.util.Scanner;
//. Exception while dividing numbers
public class ExpDividingNum {

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        try {
	            System.out.print("Enter first number: ");
	            int num1 = sc.nextInt();

	            System.out.print("Enter second number: ");
	            int num2 = sc.nextInt();

	            int result = num1 / num2;   // risky code
	            System.out.println("Result: " + result);
	        } 
	        catch (ArithmeticException e) {
	            System.out.println("Error: Division by zero is not allowed!");
	        } 
	        catch (Exception e) {
	            System.out.println("Error: Invalid input or other issue occurred.");
	        } 
	        finally {
	            System.out.println("Program execution completed.");
	            sc.close();
	        }
	    }
	}

