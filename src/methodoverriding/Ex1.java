package methodoverriding;
//Overriding = same method name, same parameters, different class (inheritance).
//
//Happens at runtime (dynamic polymorphism).
//
//Access modifier can be changed but must be same or more visible (not less).
//
//Static methods cannot be overridden (only hidden).
class Bank {
    int getRateOfInterest() {
        return 0;
    }
}

class SBI extends Bank {
    int getRateOfInterest() {
        return 7;
    }
}

class ICICI extends Bank {
    int getRateOfInterest() {
        return 8;
    }
}

public class Ex1 {
    public static void main(String[] args) {
        Bank b = new SBI();
        System.out.println("SBI Rate: " + b.getRateOfInterest()); // 7
    }
}

