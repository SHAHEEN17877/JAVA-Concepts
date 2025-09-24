package operatorss;
//. short circuit operators
//in Java, short-circuit operators are logical operators that stop evaluating as soon as the result is determined.

//1. && (Short-circuit AND)
//If the left side is false, the right side won’t be evaluated because the result will always be false.

public class shortcircuitOperator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 5;
		int b = 10;

		if (a > 10 && b++ > 5) {
		    // this block won't run
		}
		System.out.println(b);  // prints 10 — because b++ is not evaluated


	}

}
//2. || (Short-circuit OR)
////int a = 5;
//int b = 10;
//
//if (a < 10 || b++ > 5) {
//    // this block will run
//}
//System.out.println(b);  // prints 10 — because b++ is not evaluated
//If the left side is true, the right side won’t be evaluated because the result is already true.

//Why use short-circuit operators?
//Efficiency: Avoid unnecessary computation
//
//Safety: Prevent errors like null pointer exceptions
