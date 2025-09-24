package inheritance;
//When a child class overrides a method of its parent class, sometimes you still want to call the parent’s version of that method.

	class Tiger {
	    void sound() {
	        System.out.println("Animal makes sound");
	    }
	}

	class Dogy extends Tiger {
	    @Override
	    void sound() {
	        System.out.println("Dog barks");
	    }

	    void printSounds() {
	        sound();        // Child method
	        super.sound();  // Parent method
	    }
	}

	public class Supermethod {
	    public static void main(String[] args) {
	        Dogy d = new Dogy();
	        d.printSounds();
	    }
	}



