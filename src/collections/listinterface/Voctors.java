package collections.listinterface;
import java.util.*;
public class Voctors {

	    public static void main(String[] args) {
	        Vector<Integer> vector = new Vector<>();

	        vector.add(10);
	        vector.add(20);
	        vector.add(30);
	        vector.add(10); // duplicates allowed

	        System.out.println("Vector: " + vector);

	        // Access
	        System.out.println("First element: " + vector.firstElement());
	        System.out.println("Last element: " + vector.lastElement());

	        // Remove
	        vector.remove(2);
	        System.out.println("After removing index 2: " + vector);
	    }
	}
//Vector
//
//Legacy class (introduced in Java 1.0).
//
//Similar to ArrayList (dynamic array).
//
//Synchronized (thread-safe) → Slower than ArrayList.
//
//Rarely used now, mostly replaced by ArrayList or Collections.synchronizedList().

