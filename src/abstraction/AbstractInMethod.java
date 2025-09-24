package abstraction;


abstract class AbstractInMethod {
    abstract void greet();

    public static void main(String[] args) {
        // Create object of subclass
        AbstractInMethod obj = new Child();
        obj.greet();
    }
}

class Child extends AbstractInMethod {
    @Override
    void greet() {
        System.out.println("Hello from Child class!");
    }
}
//polymorphism demonstration
//
//Having main in the abstract class shows runtime polymorphism in action.
//
//You create objects of subclasses, but reference them with the abstract class type.
//Testing abstract classes.
//
//Demonstrating polymorphism.
//
//Providing a single entry point.
//

