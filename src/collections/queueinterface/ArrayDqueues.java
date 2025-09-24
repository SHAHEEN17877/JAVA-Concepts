package collections.queueinterface;

	import java.util.*;

public class ArrayDqueues {
	    public static void main(String[] args) {
	        Deque<String> dq = new ArrayDeque<>();

	        // Add elements at both ends
	        dq.add("A");
	        dq.add("B");
	        dq.addFirst("Start");
	        dq.addLast("End");

	        System.out.println("ArrayDeque: " + dq);

	        // Peek elements
	        System.out.println("First: " + dq.peekFirst());
	        System.out.println("Last: " + dq.peekLast());

	        // Remove elements
	        System.out.println("Removed First: " + dq.removeFirst());
	        System.out.println("Removed Last: " + dq.removeLast());
	        System.out.println("After removals: " + dq);
	    }
	}

//ArrayDeque
//
//Based on resizable array (double-ended queue).
//
//Faster than Stack and LinkedList for stack/queue operations.
//
//Can be used as Queue (FIFO) or Deque (Double-ended).
//
//Null not allowed.
//
//Allows duplicates.
