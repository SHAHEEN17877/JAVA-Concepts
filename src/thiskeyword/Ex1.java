package thiskeyword;
//Always refers to the current object in context.
public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//To distinguish between instance variables and local variables
		class Student {
		    int id;
		    String name;

		    Student(int id, String name) {
		        this.id = id;   // Without 'this', it refers to the local variable
		        this.name = name;
		    }
		}
		
		
		//To call another constructor in the same class
		class Demo {
		    Demo() {
		        this(10); // Calls parameterized constructor
		        System.out.println("Default Constructor");
		    }
		    Demo(int x) {
		        System.out.println("Parameterized Constructor: " + x);
		    }
		}
		
		//To access current object members explicitly
		class Test {
		    void display() { System.out.println("Hello"); }
		    void show() {
		        this.display(); // Calls current object's display method
		    }
		}


	}

}
//this cannot be used in static methods, because static methods do not belong to any object.


