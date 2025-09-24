package inheritance;
//Heirachical inheritance
//Multiple child classes inherit from a single parent class.

class Animallu {
    void eat() {
        System.out.println("Animal eats food");
    }
}

class Doggu extends Animallu {
    void bark() {
        System.out.println("Dog barks");
    }
}

class Cat extends Animallu {
    void meow() {
        System.out.println("Cat meows");
    }
}

public class Ex4 {
    public static void main(String[] args) {
        Dog d = new Dog();
        d.eat();
        d.bark();

        Cat c = new Cat();
        c.eat();
        c.meow();
    }
}

