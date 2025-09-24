package interfaces;



	interface Calculator {
	    int add(int a, int b);   // abstract method
	}

	class MyCalc implements Calculator {
	    public int add(int a, int b) {   // must override
	        return a + b;
	    }
	}
	public class MethodsinInterface {
	    public static void main(String[] args) {
	        Calculator calc = new MyCalc();
	        System.out.println("Sum = " + calc.add(5, 10));
	    }
	}



