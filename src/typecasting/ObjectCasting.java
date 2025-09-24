package typecasting;
//Object Casting in Java
	class Lion {
	    void sound() {
	        System.out.println("Animal makes sound");
	    }
	}

	class Dogs extends Lion {
	    void sound() {
	        System.out.println("Dog barks");
	    }
	    void run() {
	        System.out.println("Dog runs fast");
	    }
	}
	public class ObjectCasting {
    public static void main(String[] args) {
        Lion a = new Dogs();  // Upcasting
        Dogs d = (Dogs) a;       // Downcasting
        d.run();               // Output: Dog runs fast
    }
}
