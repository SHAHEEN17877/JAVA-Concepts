package interfaces;

public class Ex2 {

	interface Payment {
	    void pay(int amount);  // abstract method
	}

	class CreditCard implements Payment {
	    public void pay(int amount) {
	        System.out.println("Paid " + amount + " using Credit Card");
	    }
	}

}
