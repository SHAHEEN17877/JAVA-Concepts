package datatypes;
//data types are used to define the type of data a variable can hold.
//Java is a strongly typed language, which means every variable must be declared with a data type before use.
//int-4,float-4,double-8,long-8,char-2,boolean-1bit,short-2byte,byte-1byte

public class Primitives {

	public static void main(String[] args) {
		// TODO Auto-generated method s

		        // 🔹 Integer types
		        byte myByte = 127;               // 1 byte: -128 to 127
		        short myShort = 32000;           // 2 bytes: -32,768 to 32,767
		        int myInt = 100000;              // 4 bytes: -2^31 to 2^31-1
		        long myLong = 10000000000L;      // 8 bytes: -2^63 to 2^63-1 (L at end)

		        // 🔹 Floating-point types
		        float myFloat = 5.75f;           // 4 bytes: use 'f' at end
		        double myDouble = 19.99;         // 8 bytes: more precision than float

		        // 🔹 Character type
		        char myChar = 'J';               // 2 bytes: stores a single Unicode character

		        // 🔹 Boolean type
		        boolean myBoolean = true;        // 1 bit: only true or false

		        // 🔹 Displaying the values
		        System.out.println("byte value: " + myByte);
		        System.out.println("short value: " + myShort);
		        System.out.println("int value: " + myInt);
		        System.out.println("long value: " + myLong);
		        System.out.println("float value: " + myFloat);
		        System.out.println("double value: " + myDouble);
		        System.out.println("char value: " + myChar);
		        System.out.println("boolean value: " + myBoolean);
		    }
		}
//To Tell the Compiler What Type of Data We’re Using


