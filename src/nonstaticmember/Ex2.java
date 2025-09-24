package nonstaticmember;
//Create Non Static Variables Blocks and Constructor
public class Ex2 {


	    int num = 5;  // Non-static variable

	    {  // Non-static block
	        System.out.println("Non-static block executed");
	        num = 10;
	    }

	    Ex2() {  // Constructor
	        System.out.println("Constructor executed");
	    }

	    void show() {
	        System.out.println("num = " + num);
	    }

	    public static void main(String[] args) {
	    	 Ex2 d = new  Ex2();  // Object created
	        d.show();             // Output value of num
	    }
	}

