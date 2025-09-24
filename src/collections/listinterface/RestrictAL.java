package collections.listinterface;
//Restricting the ArrayList Type
//ou’re asking about restricting the type of elements in an ArrayList.
//This is exactly what Generics are for in Java.

	import java.util.*;
	public class RestrictAL {
	    public static void main(String[] args) {
	        ArrayList<String> names = new ArrayList<>();

	        names.add("Alice");
	        names.add("Bob");
	        // names.add(100); // ❌ Compile-time error

	        for (String name : names) {
	            System.out.println(name.toUpperCase());
	        }
	    }
	}

