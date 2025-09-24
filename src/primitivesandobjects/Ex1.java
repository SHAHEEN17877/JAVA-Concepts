package primitivesandobjects;

public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int x = 5;            // primitive
		Integer y = x;        // wrapper object (autoboxing)

		System.out.println(y.toString());  // ✅ object method

	}

}
//In Java, everything falls into two big categories:

//Category	    Examples
//✅ Primitives	int, float, char, boolean, etc.
//🟦 Objects	    String, Scanner, ArrayList, custom classes, etc.


//Primitives (Low-level data types)
//These are the basic built-in types.
//They are not objects and store values directly in memory.

//2. Objects (Everything else in Java)
//Objects are instances of classes, and they contain data and methods.
//String s = "Hello";  // String is an object
//Scanner sc = new Scanner(System.in);  // Scanner is an object