package staticvariable;

//A static variable is a class-level variable—shared among all instances of the class.
//It's declared using the static keyword and gets memory only once, at the time of class loading.

//Only one copy exists in memory (shared across all instances).
public class Ex1 {
	class Student {
	    int rollNo;             // Instance variable
	    static String college = "ABC College"; // Static variable

	    Student(int r) {
	        rollNo = r;
	    }

	    void display() {
	        System.out.println(rollNo + " " + college);
	    }
	}}
	


//Sharing a constant value (e.g., PI = 3.14).
