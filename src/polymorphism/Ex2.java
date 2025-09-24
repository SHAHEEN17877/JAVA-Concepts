package polymorphism;
//runtime polymorphism (method overrding)
class Hi {
    void show() {
        System.out.println("I am parent class");
    }
}

class Ex2 extends Hi {
    void show() {
        System.out.println("I am child class");
    }

    public static void main(String[] args) {
        Ex2 e = new Ex2();
        e.show();  // Output: I am child class
    }
}
//When the method call is resolved at runtime (execution time) instead of compile time, it is called Run Time Polymorphism.
//
//👉 It is also known as:
//
//Dynamic Binding
//
//Late Binding
//Run Time Polymorphism is achieved through Method Overriding + Inheritance.