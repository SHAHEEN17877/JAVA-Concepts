package MethodOverloading;

	class VarargsDemo {
	    void show(int... a) {
	        System.out.println("int varargs method");
	    }
	    void show(String s, int a) {
	        System.out.println("String + int method");
	    }
	}

	public class AutoPromotionWithVarArgs {
	    public static void main(String[] args) {
	        VarargsDemo obj = new VarargsDemo();
	        obj.show(10, 20, 30);    // Calls varargs method
	        obj.show("Hello", 5);    // Calls String + int method
	    }
	
}
