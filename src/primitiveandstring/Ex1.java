package primitiveandstring;
//| Feature     | Primitives     | String                     |

//| ----------- | -------------- | -------------------------- |
//| Type        | Built-in types | Class (java.lang.String)   |
//| Mutable     | Yes            | No (Immutable)             |
//| Stored in   | Stack          | Heap (string pool/literal) |
//| Performance | Very Fast      | Slower than primitives     |

public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str = "Hello World";
		 System.out.println(str.length());          // 11
		 System.out.println(str.toUpperCase());    // HELLO WORLD
		 System.out.println(str.contains("World")); // true
	}
	 
}
//String is not a primitive, but a class in the java.lang package.
//
//Used to store sequences of characters (text).
//
//Immutable: Once created, cannot be changed.
