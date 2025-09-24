package strings;

public class StringPool {

	    public static void main(String[] args) {
	        String s1 = "Java";        // stored in String Pool
	        String s2 = "Java";        // reused from String Pool
	        String s3 = new String("Java"); // new object in heap

	        System.out.println(s1 == s2); // true (same reference from pool)
	        System.out.println(s1 == s3); // false (different objects)
	        System.out.println(s1.equals(s3)); // true (same content)
	    }
	}

//String Pool (a.k.a. String Intern Pool) is a special memory region inside the Heap where Java stores string literals.
//
//If two strings have the same literal value, Java reuses the same object from the pool instead of creating a new one.
//
//👉 This saves memory and improves performance.
//
//🔹 How String Pooling Works
//
//When you create a string using literals, JVM first checks in the String Pool.
//
//If it exists → reference is reused.
//
//If not → new string is created and added to the pool.
//
//When you use the new keyword, it always creates a new object in the heap, even if the value exists in the pool.


