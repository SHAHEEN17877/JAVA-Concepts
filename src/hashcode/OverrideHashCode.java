package hashcode;
//By default, every object has a hash code derived from its memory address.
//
//If you override equals(), you must also override hashCode(), otherwise hash-based collections (HashMap, HashSet) will behave incorrectly.


	import java.util.Objects;
	import java.util.HashSet;

	class Studentq {
	    String name;
	    int age;

	    Studentq(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    // Override equals()
	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Studentq)) return false;
	        Studentq s = (Studentq) o;
	        return age == s.age && name.equals(s.name);
	    }

	    // Override hashCode()
	    @Override
	    public int hashCode() {
	        return Objects.hash(name, age);
	    }
	}

	public class OverrideHashCode {
	    public static void main(String[] args) {
	        Studentq s1 = new Studentq("Shaheen", 22);
	        Studentq s2 = new Studentq("Shaheen", 22);

	        HashSet<Studentq> set = new HashSet<>();
	        set.add(s1);
	        set.add(s2);

	        System.out.println("Set size: " + set.size()); 
	        // Output: 1 ✅ (since s1 and s2 are equal now)
	    }
	}

