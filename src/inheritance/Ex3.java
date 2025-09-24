package inheritance;

//multi level inheritance



//Parent class
class Animal {
 void eat() {
     System.out.println("Animal is eating...");
 }
}

//Child class of Animal
class Mammal extends Animal {
 void walk() {
     System.out.println("Mammal walks on legs...");
 }
}

//Child class of Mammal (grandchild of Animal)
class Dog extends Mammal {
 void bark() {
     System.out.println("Dog is barking...");
 }
}

//Main class
public class Ex3 {
 public static void main(String[] args) {
     Dog myDog = new Dog();

     myDog.eat();   // From Animal
     myDog.walk();  // From Mammal
     myDog.bark();  // From Dog
 }
}


