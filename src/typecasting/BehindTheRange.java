package typecasting;
//Type Casting In Action Beyond Range

//When you cast a value from one data type to another and the target type can’t hold that value, 
//Java doesn't throw an error — it silently wraps the value using a mechanism called overflow or underflow.


public class BehindTheRange {
	    public static void main(String[] args) {
	        int bigNumber = 260;

	        byte smallByte = (byte) bigNumber;

	        System.out.println("Original int: " + bigNumber);
	        System.out.println("After casting to byte: " + smallByte);
	    }
	}
//Java assumes you know what you're doing when you cast explicitly. It says:

//"Hey, you're telling me to force this value into a smaller box, so I'll just do it — but if something gets lost, that's on you."




//Convert 260 to binary: 0001 0000 0100
//Take the lowest 8 bits: 0000 0100 = 4
//So, (byte) 260 = 4