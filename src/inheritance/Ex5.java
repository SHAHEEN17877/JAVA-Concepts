package inheritance;
//multiple inheritance
//a single child class can inherit features (methods and properties) from more than one parent class.
interface Engine {
    void startEngine();
}

interface Brake {
    void applyBrake();
}

// Implements multiple interfaces
class Car implements Engine, Brake {
    public void startEngine() {
        System.out.println("Engine Started");
    }

    public void applyBrake() {
        System.out.println("Brake Applied");
    }
}

public class Ex5 {
    public static void main(String[] args) {
        Car c = new Car();
        c.startEngine();
        c.applyBrake();
    }
}

