package hashcode;
//Java defines strict rules (from the Object class documentation):
//
//1. If two objects are equal according to equals(),
//
//👉 then they must have the same hash code.
//
//2. If two objects have the same hash code,
//
//👉 they are not required to be equal (hash collisions can happen).
//
//3. During a single execution, the hashCode() of an object must stay the same as long as the object’s fields used in equals() do not change.


	import java.util.HashSet;
	import java.util.Objects;

	class Studentt {
	    String name;
	    int age;
	    Studentt(String name, int age) {
	        this.name = name;
	        this.age = age;
	    }

	    @Override
	    public boolean equals(Object o) {
	        if (this == o) return true;
	        if (!(o instanceof Student)) return false;
	        Studentt s = (Studentt) o;
	        return age == s.age && Objects.equals(name, s.name);
	    }

	    @Override
	    public int hashCode() {
	        return Objects.hash(name, age);
	    }
	}

	public class WithEqulasAndHashCode {
	    public static void main(String[] args) {
	        Studentt s1 = new Studentt("Shaheen", 22);
	        Studentt s2 = new Studentt("Shaheen", 22);

	        HashSet<Studentt> set = new HashSet<>();
	        set.add(s1);
	        set.add(s2);

	        System.out.println("Set size: " + set.size()); // 1 ✅
	    }
	}

