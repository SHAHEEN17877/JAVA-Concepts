package polymorphism;

// 1. Run Time Polymorphism with Interfaces
interface Nock {
    void show();
}

class Nock2 implements Nock {
    @Override
    public void show() {
        System.out.println("this is first phase");
    }
}

class Nock3 implements Nock {
    @Override
    public void show() {
        System.out.println("this is second phase");
    }
}

public class RuntimewithInterface {
    public static void main(String[] args) {
        Nock n;   // interface reference

        n = new Nock2();  // object of Nock2
        n.show();         // Output: this is first phase

        n = new Nock3();  // object of Nock3
        n.show();         // Output: this is second phase
    }
}
//Flexibility in Code (One reference, many objects)