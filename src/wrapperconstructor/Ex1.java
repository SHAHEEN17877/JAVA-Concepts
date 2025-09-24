package wrapperconstructor;

public class Ex1 {
//
//	 Using valueOf() (static factory method)
//	
//	 Integer num = Integer.valueOf(10);
//	 Double pi = Double.valueOf(3.14);
//	 Boolean flag = Boolean.valueOf("true");
//	 2. Autoboxing
//	 Automatically converts a primitive to its wrapper type:
//
//	 int x = 5;
//	 Integer num = x;  // Autoboxing
//
//	 char c = 'A';
//	 Character ch = c; // Autoboxing
//	 🔄 Also: Unboxing (Object to Primitive)
//	 
//	 Integer num = 20;
//	 int x = num;   // unboxing
//
//	 Boolean b = Boolean.TRUE;
//	 boolean flag = b; // unboxing
public static void main(String...args) {
	System.out.println("hello world");
}
}
//Because valueOf() uses caching for small values: