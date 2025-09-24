package collections;

import java.util.ArrayList;

//A Collection in Java is a framework that provides an architecture to store and manipulate a group of objects.
//It is part of the java.util package.
//
//Why use Collections?
//
//To store dynamic data (not fixed like arrays).
//
//To perform operations like searching, sorting, insertion, deletion easily.
//
//To avoid writing boilerplate data structure logic (Java provides built-in implementations).
public class Ex1 {
       public static void main(String[]args) {
	ArrayList<String> list = new ArrayList<>();
	list.add("Hello");
	// list.add(10);  // ❌ Compile-time error
	String s = list.get(0);  // No casting needed
}}
//Iterable (interface)
//↑
//Collection (interface)
//├── List (interface) → ArrayList, LinkedList, Vector, Stack
//├── Set (interface) → HashSet, LinkedHashSet, TreeSet
//└── Queue (interface) → PriorityQueue, ArrayDeque
//
//
//generics
//enerics allow you to write type-safe code by parameterizing data types.
//Instead of working with raw types (Object), you can specify the type (Integer, String, etc.).
//
//Why use Generics?
//
//Type safety → Prevents ClassCastException at runtime.
//
//Code reusability → One class/method works with multiple data types.
//
//Compile-time checking → Errors are caught earlier.
