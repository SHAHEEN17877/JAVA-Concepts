package MethodOverloading;

//Auto promotion
//uto Promotion in Java refers to the automatic conversion of a smaller data type into a larger (compatible) data type when an 
//exact match method is not available during method overloading resolution.

	class AutoPromotionDemo {
	    void show(int a) {
	        System.out.println("int method: " + a);
	    }
	    void show(double d) {
	        System.out.println("double method: " + d);
	    }
	}

	public class AutoPromotion {
	    public static void main(String[] args) {
	        AutoPromotionDemo obj = new AutoPromotionDemo();
	        obj.show(5);      // Exact match → int method
	        obj.show(5.5f);   // float → promoted to double → double method
	        obj.show('A');    // char → promoted to int → int method
	    }
	}


