package strings;

//toString() → Returns a string representation of the object.

	class Student {
	    String name;
	    Student(String name) { this.name = name; }

	    @Override
	    public String toString() {
	        return "Student name: " + name;
	    }
	}
	public class ToString {
	    public static void main(String[] args) {
	        Student s = new Student("Shaheen");
	        System.out.println(s.toString());  // Student name: Shaheen
	    }
	}
