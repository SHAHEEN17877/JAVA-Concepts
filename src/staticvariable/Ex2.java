package staticvariable;
//Count Number of Objects Created
public class Ex2 {

	    static int count = 0; // Static variable

	    Ex2() {
	        count++;
	        System.out.println("Object created: " + count);
	    }

	    public static void main(String[] args) {
	        new Ex2(); // Object 1
	        new Ex2(); // Object 2
	        new Ex2();; // Object 3
	    }
	}


