package collections.listinterface;
import java.util.*;
public class ListInterface {

	
		    public static void main(String[] args) {
		        List<String> fruits = new ArrayList<>();

		        // Adding elements
		        fruits.add("Apple");
		        fruits.add("Mango");
		        fruits.add("Banana");
		        fruits.add("Apple"); // duplicates allowed

		        // Accessing
		        System.out.println("First fruit: " + fruits.get(0));

		        // Iterating
		        for (String fruit : fruits) {
		            System.out.println(fruit);
		        }

		        // Removing
		        fruits.remove("Mango");
		        System.out.println("After removal: " + fruits);	


	}

}
//List Interface in Java
//
//Definition:
//A List is an ordered collection (sequence) in Java that can contain duplicate elements.
//It is part of the Collections Framework and extends the Collection interface.
//
//Key Features of List:
//
//Ordered → Elements are stored in insertion order.
//
//Indexed → Access elements by index (like arrays, but dynamic).
//
//Allows duplicates → Can store multiple identical values.
//
//Dynamic sizing → Size grows/shrinks automatically.
