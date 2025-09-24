package wrapperclassesintro;
//Wrapper Classes Introduction
//A Wrapper Class in Java is used to wrap (or box) a primitive data type into an object.

//Java is an object-oriented language, but primitive types (like int, char) are not objects.
//Wrapper classes allow you to treat them like objects.
public class Ex1 {

	public class AllWrapperClassesExample {
	    public static void main(String[] args) {
	        // 1. Byte
	        byte b = 10;
	        Byte byteObj = b; // Autoboxing
	        System.out.println("Byte: " + byteObj);

	        // 2. Short
	        short s = 100;
	        Short shortObj = s;
	        System.out.println("Short: " + shortObj);

	        // 3. Integer
	        int i = 500;
	        Integer intObj = i;
	        System.out.println("Integer: " + intObj);

	        // 4. Long
	        long l = 100000L;
	        Long longObj = l;
	        System.out.println("Long: " + longObj);

	        // 5. Float
	        float f = 3.14f;
	        Float floatObj = f;
	        System.out.println("Float: " + floatObj);

	        // 6. Double
	        double d = 99.99;
	        Double doubleObj = d;
	        System.out.println("Double: " + doubleObj);

	        // 7. Character
	        char c = 'A';
	        Character charObj = c;
	        System.out.println("Character: " + charObj);

	        // 8. Boolean
	        boolean flag = true;
	        Boolean boolObj = flag;
	        System.out.println("Boolean: " + boolObj);
	    }
	}


}
// Auto-boxing (primitive → object)
//int x = 5;
//Integer y = x;  // Auto-boxing

//Unboxing (object → primitive)
//Integer a = 100;
//int b = a;      // Unboxing



//Wrapper classes allow primitive data types to behave like objects.
//Java is an object-oriented language, but primitive types (int, char, etc.) are not objects. 
//Wrapper classes "wrap" these values inside objects, unlocking extra power.
//Use with Collections (e.g., ArrayList)