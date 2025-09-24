package collections.listinterface;
import java.util.*;
public class ArrayLists {

	    public static void main(String[] args) {
	        List<String> list = new ArrayList<>();

	        list.add("Apple");
	        list.add("Mango");
	        list.add("Banana");
	        list.add("Apple"); // duplicates allowed

	        System.out.println("ArrayList: " + list);

	        // Access
	        System.out.println("Element at index 1: " + list.get(1));

	        // Modify
	        list.set(1, "Grapes");
	        System.out.println("After modification: " + list);
	    }
	}
//Based on dynamic array.
//
//Fast for retrieval (get, set) → O(1).
//
//Slow for insert/delete in middle → O(n).
//
//Not synchronized (not thread-safe).
//
//Preferred when read operations are more frequent.


