package MethodOverloading;

	class OverloadDemo {
	    void show(int a) {
	        System.out.println("int method: " + a);
	    }
	    void show(String s) {
	        System.out.println("String method: " + s);
	    }
	}

	public class Ex1 {
	    public static void main(String[] args) {
	        OverloadDemo obj = new OverloadDemo();
	        obj.show(10);          // Calls int method
	        obj.show("Hello");     // Calls String method
	    }
	}



