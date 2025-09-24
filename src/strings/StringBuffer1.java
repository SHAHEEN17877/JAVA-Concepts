package strings;
//StringBuffer is a mutable sequence of characters.
//
//Unlike String, whose objects are immutable, StringBuffer objects can be modified without creating a new object.
//
//It is present in the java.lang package.
//
//🔹 Key Points
//
//Mutability → You can change the content (append, insert, delete, replace).
//
//Thread-safe → All methods are synchronized, so multiple threads can use it safely (slower than StringBuilder).
//
//Resizable → The size grows automatically when needed.
//
//Stored in Heap memory.
public class StringBuffer1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		StringBuffer sb = new StringBuffer("Java");

		// Append text
		sb.append(" Programming");  // "Java Programming"

		// Insert at index
		sb.insert(4, " Language");  // "Java Language Programming"

		// Replace (start, end, newText)
		sb.replace(5, 13, "Code");  // "Java Code Programming"

		// Delete (start, end)
		sb.delete(5, 9);            // "Java Programming"

		// Reverse
		sb.reverse();               // "gnimmargorP avaJ"

		// Length & Capacity
		int len = sb.length();      // number of chars
		int cap = sb.capacity();    // current buffer capacity


	}

}
