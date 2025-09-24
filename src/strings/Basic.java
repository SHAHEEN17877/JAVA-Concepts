package strings;
//A String in Java is a sequence of characters (text).
//
//Strings are objects of the String class in java.lang package.
//
//They are immutable → once created, their value cannot be changed.

public class Basic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Java Programming";

		System.out.println(str.length());          // 16
		System.out.println(str.charAt(2));         // v
		System.out.println(str.toUpperCase());     // JAVA PROGRAMMING
		System.out.println(str.toLowerCase());     // java programming
		System.out.println(str.substring(5));      // Programming
		System.out.println(str.contains("Java"));  // true
		System.out.println(str.equals("Java"));    // false
		System.out.println(str.equalsIgnoreCase("java programming")); // true
		System.out.println(str.replace("Java", "Python")); // Python Programming

	}

}
//Using String Literals (String Pool in Heap memory)
//
//String s1 = "Hello";  
//String s2 = "Hello";  
//System.out.println(s1 == s2); // true (same reference from String pool)
//
//
//Using new keyword (always creates new object in Heap)
//
//String s3 = new String("Hello");  
//System.out.println(s1 == s3); // false (different objects)
//
//🔹 Why Strings are Immutable?
//
//Once created, a String’s value cannot change.
//
//If you modify it, a new String object is created.
//
//Reasons:
//
//Security – Strings are often used in network connections, DB credentials.
//
//Caching (String Pool) – Saves memory by reusing objects.
//
//Thread-safety – Immutable objects are automatically safe for multithreading.
