package collections.listinterface;
import java.util.*;
public class LinkedLists {

	    public static void main(String[] args) {
	        List<String> list = new LinkedList<>();

	        list.add("Red");
	        list.add("Green");
	        list.add("Blue");
	        list.add("Red"); // duplicates allowed

	        System.out.println("LinkedList: " + list);

	        // Add at first and last
	        ((LinkedList<String>) list).addFirst("Black");
	        ((LinkedList<String>) list).addLast("White");

	        System.out.println("After addFirst & addLast: " + list);

	        // Remove first and last
	        ((LinkedList<String>) list).removeFirst();
	        ((LinkedList<String>) list).removeLast();

	        System.out.println("After removeFirst & removeLast: " + list);
	    }
	}
//LinkedList
//
//Based on doubly linked list.
//
//Fast for insertion & deletion (especially in middle) → O(1).
//
//Slow for random access (get) → O(n).
//
//Can be used as List, Queue, Deque.
//
//Preferred when insert/delete operations are frequent.
