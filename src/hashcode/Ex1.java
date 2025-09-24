 package hashcode;
//ashCode() is a method defined in the Object class.
//
//It returns an integer hash value for an object.
//
//The value is used in hash-based collections like HashMap, HashSet, and Hashtable.package hashcode;



	class Student {
	    String name;
	    Student(String name) { this.name = name; }
	}

	public class Ex1 {
	    public static void main(String[] args) {
	        Student s1 = new Student("Shaheen");
	        Student s2 = new Student("Shaheen");

	        System.out.println(s1.hashCode()); // e.g. 12345678
	        System.out.println(s2.hashCode()); // e.g. 87654321 (different!)
	    }
	}
