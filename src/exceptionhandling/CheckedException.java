package exceptionhandling;
//What are Checked Exceptions?

//Checked Exceptions are exceptions that are checked at compile-time.
//
//If not handled (using try-catch or throws), the program will not compile.
//
//They usually occur during external resource operations like files, databases, or networking.
//
//Examples:
//
//IOException
//
//SQLException
//
//ClassNotFoundException
//
//InterruptedException
//public class CheckedException {
//
//	import java.io.*;
//
//	public class CheckedExample1 {
//	    public static void main(String[] args) {
//	        try {
//	            FileReader fr = new FileReader("test.txt"); // may throw FileNotFoundException
//	            System.out.println("File opened successfully!");
//	        } 
//	        catch (FileNotFoundException e) {
//	            System.out.println("Error: File not found!");
//	        }
//	    }
//	}


//Using throws keyword
//
//We declare the exception in the method signature, so the caller must handle it.
//
//import java.io.*;
//
//public class CheckedExample2 {
//    public static void readFile() throws IOException {
//        FileReader fr = new FileReader("test.txt"); // may throw IOException
//        System.out.println("File opened successfully!");
//    }
//
//    public static void main(String[] args) {
//        try {
//            readFile();
//        } 
//        catch (IOException e) {
//            System.out.println("Error: " + e.getMessage());
//        }
//    }
//}


//import java.io.*;
//
//public class CheckedExample3 {
//    public static void main(String[] args) {
//        FileReader fr = null;
//        try {
//            fr = new FileReader("test.txt");
//            System.out.println("File opened successfully!");
//        } 
//        catch (FileNotFoundException e) {
//            System.out.println("Error: File not found!");
//        } 
//        finally {
//            System.out.println("Finally block executed.");
//        }
//    }
//}

