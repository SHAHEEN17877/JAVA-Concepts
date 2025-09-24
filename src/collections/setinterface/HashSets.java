package collections.setinterface;

import java.util.*;

//Set Interface in Java

//Definition:
//A Set is a collection of unique elements (no duplicates allowed).
//
//Features:
//
//No duplicate elements.
//
//Unordered (except some implementations).
//
//Can store null (HashSet allows one, LinkedHashSet allows one, TreeSet does not allow null).
public class HashSets {

	    public static void main(String[] args) {
	        Set<String> set = new HashSet<>();
	        
	        set.add("Apple");
	        set.add("Banana");
	        set.add("Mango");
	        set.add("Apple"); // duplicate ignored
	        set.add(null);    // allowed

	        System.out.println("HashSet: " + set);
	    }
	}

//HashSet
//
//Based on HashMap internally.
//
//Unordered, unsorted (does not maintain insertion order).
//
//Allows one null.
//
//Fast operations → O(1) average for add, remove, search.
