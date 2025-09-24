package staticmethod;
//Static Method in Another Class
public class Ex4 {
	class Utility {
	    static void showMessage() {
	        System.out.println("Message from Utility class");
	    }
	}

	
	    public static void main(String[] args) {
	        Utility.showMessage(); // calling using class name
	    }
	}
