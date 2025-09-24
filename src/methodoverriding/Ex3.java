package methodoverriding;


	class Student {
	    String name;
	    int age;

	    Student(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    // overriding Object.toString()
	    public String toString() {
	        return "Student{name=" + name + ", age=" + age + "}";
	    }
	}

	public class Ex3 {
	    public static void main(String[] args) {
	        Student s = new Student("Shaheen", 22);
	        System.out.println(s); // Student{name='Shaheen', age=22}
	    }
	}


