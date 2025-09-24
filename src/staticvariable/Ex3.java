package staticvariable;
//finding area of circle
public class Ex3 {

	class MathUtils {
	    static double pi = 3.14159; // Static variable

	    static double areaOfCircle(double radius) {
	        return pi * radius * radius;
	    }

	    public static void main(String[] args) {
	        System.out.println("Area: " + areaOfCircle(5)); // Area using static method and variable
	    }
	}


}
