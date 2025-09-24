package encapsulation;
//bank account
  class Account{
    private double balance;

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Deposited: " + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public void withdraw(double amount) {
        if (amount <= balance) {
            balance -= amount;
            System.out.println("Withdrawn: " + amount);
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    public double getBalance() {
        return balance;
    }
}
public class Ex7 {

    public static void main(String[] args) {
         Account account= new Account();

        account.deposit(1000);      // Deposits 1000
        account.withdraw(500);      // Withdraws 500
        account.withdraw(600);      // Tries to withdraw 600, should fail
        System.out.println("Final Balance: " + account.getBalance());
    }
}


