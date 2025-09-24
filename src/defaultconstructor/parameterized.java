package defaultconstructor;



	class Student {
	    String name;
	    int age;

	    // Parameterized constructor
	    public Student(String n, int a) {
	        name = n;
	        age = a;
	    }

	    void display() {
	        System.out.println("Name: " + name + ", Age: " + age);
	    }
	}

	public class parameterized {
	    public static void main(String[] args) {
	        // Creating objects using parameterized constructor
	        Student s1 = new Student("Chatu", 21);
	        Student s2 = new Student("Shaheen", 22);

	        s1.display();
	        s2.display();
	    }
	
}
