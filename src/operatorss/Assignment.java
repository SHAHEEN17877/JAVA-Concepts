package operatorss;
//The assignment operator is used to assign a value to a variable.
public class Assignment {

	
	    public static void main(String[] args) {
	        int balance = 10000;  // Initial balance
	        int deposit = 2500;
	        int withdrawal = 3000;
	        int monthlyFee = 100;

	        // Adding deposit
	        balance += deposit;     // balance = balance + deposit

	        // Deducting withdrawal
	        balance -= withdrawal;  // balance = balance - withdrawal

	        // Deducting monthly fee
	        balance -= monthlyFee;  // balance = balance - monthlyFee

	        // Applying 5% annual interest (approx)
	        balance += balance * 5 / 100;

	        System.out.println("Final balance: ₹" + balance);
	    }
	}



