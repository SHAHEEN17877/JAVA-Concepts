package collections.setinterface;



	import java.util.*;

	public class LinkedHashSets {
	    public static void main(String[] args) {
	        Set<String> set = new LinkedHashSet<>();

	        set.add("Dog");
	        set.add("Cat");
	        set.add("Horse");
	        set.add("Dog"); // duplicate ignored
	        set.add(null);  // allowed

	        System.out.println("LinkedHashSet: " + set);
	    }
	}
//
//LinkedHashSet
//
//Based on HashMap + LinkedList internally.
//
//Maintains insertion order.
//
//Allows one null.
//
//Slightly slower than HashSet (due to order maintenance).
