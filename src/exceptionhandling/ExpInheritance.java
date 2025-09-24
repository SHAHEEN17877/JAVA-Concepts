//package exceptionhandling;
//import java.lang.*;
//import java.io.IOException;
//	class Parent {
//	    void readFile() throws IOException {
//	        throw new IOException("File not found in Parent");
//	    }
//	}
//
//	class Child extends Parent {
////	    @Override
////	    void readFile() throws FileNotFoundException { // allowed (narrower)
////	        throw new FileNotFoundException("File not found in Child");
////	    }
////	}
//	public class ExpInheritance {
//	    public static void main(String[] args) {
//	        Parent p = new Child();
//	        try {
//	            p.readFile();
//	        } catch (IOException e) {
//	            System.out.println("Handled: " + e.getMessage());
//	        }
//	    }
//	}
