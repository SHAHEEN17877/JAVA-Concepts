package strings;
//The method intern() explicitly adds a string to the pool or returns the reference if it already exists.
public class StringIntern {

	    public static void main(String[] args) {
	        String s1 = new String("Hello");
	        String s2 = s1.intern();  // forces reference from String Pool
	        String s3 = "Hello";

	        System.out.println(s1 == s2); // false (heap vs pool)
	        System.out.println(s2 == s3); // true (both from pool)
	    }
	}
//String literals are stored in String Pool (inside Heap).
//
//Pool helps in memory optimization and performance.
//
//== checks reference, .equals() checks content.
//
//Strings created with new → stored in Heap, not pooled automatically.
//
//intern() can be used to add strings explicitly to the pool.

