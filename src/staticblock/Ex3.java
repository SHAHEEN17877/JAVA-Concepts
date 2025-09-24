package staticblock;
//static block before object creation
public class Ex3 {

		    static {
		        System.out.println("Class is being loaded");
		    }

		    Ex3() {
		        System.out.println("Constructor called");
		    }

		    public static void main(String[] args) {
		        Ex3 obj = new Ex3();  // object creation
		    }
		
}
//so that we can access without creation of  object and static will execute 1st 
