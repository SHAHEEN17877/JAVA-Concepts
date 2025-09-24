package stringandobject;

//An object is an instance of a class.
//
//It contains state (fields) and behavior (methods).
//
//Objects are created using the new keyword.

	class Car {
	    String color;
	    int speed;

	    void drive() {
	        System.out.println("Driving at " + speed + " km/h");
	    }
	}

	public class Ex1 {
	    public static void main(String[] args) {
	        Car myCar = new Car(); // Object creation
	        myCar.color = "Red";
	        myCar.speed = 100;
	        myCar.drive(); // Output: Driving at 100 km/h
	    }
	
	}
	
	//2.String
//	String is a class in java.lang package.
//
//	It represents a sequence of characters.
//
//	Strings are immutable (unchangeable after creation).
//	String str = "Java Programming";
//	System.out.println(str.length());           // 16
//	System.out.println(str.charAt(5));          // P
//	System.out.println(str.substring(5));       // Programming
//	System.out.println(str.toLowerCase());      // java programming
//	System.out.println(str.replace("a", "@"));  // J@v@ Progr@mming

	


