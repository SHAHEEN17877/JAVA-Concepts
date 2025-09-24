package strings;
//StringBuilder is like StringBuffer, but it is not synchronized.
//
//It is mutable (you can change the content without creating a new object).
//
//Introduced in Java 5 for better performance in single-threaded programs.
//
//Belongs to java.lang package.
//
//🔹 Key Points
//
//Mutable → Can be modified (append, insert, delete, replace).
//
//Not Thread-safe → No synchronization → faster than StringBuffer.
//
//Resizable → Capacity grows automatically when needed.
//
//Designed for single-threaded applications.
public class StringBuilder1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuilder sb = new StringBuilder("Java");

		// Append
		sb.append(" Programming");     // "Java Programming"

		// Insert at index
		sb.insert(4, " Language");     // "Java Language Programming"

		// Replace (start, end, newText)
		sb.replace(5, 13, "Code");     // "Java Code Programming"

		// Delete (start, end)
		sb.delete(5, 9);               // "Java Programming"

		// Reverse
		sb.reverse();                  // "gnimmargorP avaJ"

		// Length & Capacity
		int len = sb.length();         // number of chars
		int cap = sb.capacity();       // current buffer capacity

	}

}
