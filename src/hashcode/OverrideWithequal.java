package hashcode;
//The default equals() method in the Object class compares memory addresses (reference equality).
//
//If you want to compare two objects by their data/values, you need to override it.


	import java.util.Objects;

	class Students {
	    String name;
	    int age;

	    Students(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    // Override equals()
	    @Override
	    public boolean equals(Object o) {
	        // If same reference
	        if (this == o) return true;

	        // If not the same type
	        if (!(o instanceof Students)) return false;

	        // Typecast and compare values
	        Students s = (Students) o;
	        return age == s.age && name.equals(s.name);
	    }

	    // Good practice: also override hashCode()
	    @Override
	    public int hashCode() {
	        return Objects.hash(name, age);
	    }
	}
	public class OverrideWithequal {
	    public static void main(String[] args) {
	    	Students s1 = new Students("Shaheen", 22);
	    	Students s2 = new Students("Shaheen", 22);

	        System.out.println(s1.equals(s2)); 
	        // true ✅ (compares values, not addresses)
	    }
	}

