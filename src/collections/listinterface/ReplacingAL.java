package collections.listinterface;
//insert and replace in arraylist

	import java.util.*;

	class Student {
	    String name;
	    Student(String name) { this.name = name; }
	    public String toString() { return name; }
	}


public class ReplacingAL {
	    public static void main(String[] args) {
	        ArrayList<Student> students = new ArrayList<>();

	        // Inserting
	        students.add(new Student("Shaheen"));
	        students.add(new Student("Aisha"));
	        students.add(new Student("Rahul"));

	        System.out.println("Initial List: " + students);

	        // Insert at index 1
	        students.add(1, new Student("Imran"));
	        System.out.println("After Insertion: " + students);

	        // Replace at index 2
	        students.set(2, new Student("Zara"));
	        System.out.println("After Replacement: " + students);
	    }
	}
//add all method
//import java.util.*;
//
//public class AddAllExample {
//    public static void main(String[] args) {
//        List<String> list1 = new ArrayList<>();
//        list1.add("Apple");
//        list1.add("Banana");
//
//        List<String> list2 = new ArrayList<>();
//        list2.add("Mango");
//        list2.add("Grapes");
//
//        // Adding all from list2 to list1
//        list1.addAll(list2);
//        System.out.println("After addAll: " + list1);
//
//        // Insert list2 at index 1
//        list1.addAll(1, list2);
//        System.out.println("After addAll at index 1: " + list1);
//    }
//}
//
//
////contains method
//import java.util.*;
//
//public class ContainsExample {
//    public static void main(String[] args) {
//        List<Integer> numbers = new ArrayList<>();
//        numbers.add(10);
//        numbers.add(20);
//        numbers.add(30);
//
//        System.out.println("List: " + numbers);
//
//        System.out.println("Contains 20? " + numbers.contains(20));
//        System.out.println("Contains 50? " + numbers.contains(50));
//    }
//}
//
