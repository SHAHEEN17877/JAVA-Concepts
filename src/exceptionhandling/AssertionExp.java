package exceptionhandling;

public class AssertionExp {

	    private double balance = 1000;

	    public void withdraw(double amount) {
	        assert amount > 0 : "Withdrawal amount must be positive!";
	        assert amount <= balance : "Insufficient balance!";
	        balance -= amount;
	        System.out.println("Withdrawal successful. Balance: " + balance);
	    }

	    public static void main(String[] args) {
	        AssertionExp acc = new AssertionExp();
	        acc.withdraw(500);   // ok
	        acc.withdraw(600);   // triggers assertion if enabled
	    }
	}

