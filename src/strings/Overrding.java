package strings;
//Why Override toString()?

//To give a meaningful string representation of an object.
//
//Makes debugging and logging easier.
public class Overrding {

	class Student {
	    String name;
	    int age;

	    Student(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    @Override
	    public String toString() {   // ← This OVERRIDES Object.toString()
	        return "Student{name='" + name + "', age=" + age + "}";
	    }
	}}
