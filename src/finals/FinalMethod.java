package finals;


	class Parent {
	    // final method
	    public final void show() {
	        System.out.println("This is a final method in Parent.");
	    }
	}

	class Child extends Parent {
	    // ❌ Cannot override final method
	    // public void show() { 
	    //     System.out.println("Trying to override..."); 
	    // }
	}

	public class FinalMethod {
	    public static void main(String[] args) {
	        Child obj = new Child();
	        obj.show();  // Calls Parent's final method
	    }
	}


