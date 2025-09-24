package collections.setinterface;


	import java.util.*;

public class TreeSets {
	    public static void main(String[] args) {
	        Set<Integer> set = new TreeSet<>();

	        set.add(30);
	        set.add(10);
	        set.add(20);
	        set.add(10); // duplicate ignored
	        // set.add(null); // ❌ NullPointerException

	        System.out.println("TreeSet: " + set);
	    }
	}
//
//TreeSet
//
//Based on TreeMap (Red-Black Tree).
//
//Maintains sorted order (natural ordering).
//
//Does not allow null (throws NullPointerException).
//
//Slower than HashSet & LinkedHashSet → O(log n) operations.


//| Feature            | HashSet        | LinkedHashSet   | TreeSet            |
//| ------------------ | -------------- | --------------- | ------------------ |
//| Ordering           | No order       | Insertion order | Sorted order       |
//| Duplicates allowed | ❌ No           | ❌ No            | ❌ No               |
//| Nulls allowed      | ✅ One          | ✅ One           | ❌ Not allowed      |
//| Performance        | Fastest (O(1)) | Slightly slower | Slowest (O(log n)) |
