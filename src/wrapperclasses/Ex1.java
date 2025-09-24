package wrapperclasses;
// wrapper classes are used to wrap primitive data types into objects.
public class Ex1 {

	    public static void main(String[] args) {
	        int a = 10;

	        // Boxing: converting int to Integer
	        Integer aObj = Integer.valueOf(a); // Explicit boxing
	        Integer bObj = a; // Auto-boxing

	        // Unboxing: converting Integer to int
	        int c = aObj.intValue(); // Explicit unboxing
	        int d = bObj; // Auto-unboxing

	        System.out.println("Primitive: " + a);
	        System.out.println("Wrapper Object: " + bObj);
	    }
	}
//Collections Only Store Objects
//You can’t directly store primitives in collections like ArrayList, but you can store wrapper objects.
//
//ArrayList<Integer> list = new ArrayList<>();
//list.add(10); 
//Object-Oriented Programming
//Everything in Java is an object. Wrapper classes let you treat primitives as objects when necessary.
//
//Utility Methods
//Wrapper classes provide useful methods:
//
//int num = Integer.parseInt("123"); // convert String to int
//Serialization
//Wrapper objects can be serialized (converted into a byte stream), but primitives can’t.
//
//Null Values
//Wrapper classes can be null; primitives cannot. This is useful for optional values.


