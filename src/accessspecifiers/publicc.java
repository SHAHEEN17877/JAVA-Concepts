package accessspecifiers;
//They basically control the scope of access.
//Accessible from anywhere (inside the same class, package, subclass, and different packages).
public class publicc {
	
	    public String model = "BMW";  // can be accessed anywhere
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

}


//# PROTECTED
//Inside the same class ✅
//Inside the same package ✅
//Inside subclasses in other packages 
class Vehicle {
    protected int speed = 100;
}

class Bike extends Vehicle {
    void display() {
        System.out.println(speed); // allowed, because it's inherited
    }
}


//#default
//Accessible only within the same package.
class Student {
    int age = 20; // default → accessible only in same package
}


//#private
//Accessible only inside the same class.
class Account {
    private double balance = 5000;

    private void showBalance() {
        System.out.println(balance);
    }
}

//To secure sensitive data.
