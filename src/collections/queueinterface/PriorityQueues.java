package collections.queueinterface;
//Definition: A Queue is a collection used to store elements prior to processing.
//
//Behavior: Usually FIFO (First In, First Out).
//
//Important methods:
//
//add(e) / offer(e) → insert element
//
//remove() / poll() → remove head element
//
//element() / peek() → get head element without removing


	import java.util.*;
	public class PriorityQueues {
	    public static void main(String[] args) {
	        Queue<Integer> pq = new PriorityQueue<>();

	        pq.add(30);
	        pq.add(10);
	        pq.add(20);
	        pq.add(40);

	        System.out.println("PriorityQueue: " + pq);

	        // Head element (smallest)
	        System.out.println("Head: " + pq.peek());

	        // Removing elements
	        while (!pq.isEmpty()) {
	            System.out.println("Removed: " + pq.poll());
	        }
	    }
	}

//PriorityQueue
//
//Based on heap data structure.
//
//Ordered by natural ordering or a custom comparator.
//
//Not thread-safe.
//
//Allows null? ❌ No.
//
//Can contain duplicates.
//
//Elements are not stored in insertion order; instead, the smallest (or highest priority) element comes first.