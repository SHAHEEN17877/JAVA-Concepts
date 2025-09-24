package flowcontrolstmts;

public class lebelledbreak {

	
	    public static void main(String[] args) {
	        outerLoop: // label for outer loop
	        for (int i = 1; i <= 3; i++) {
	            for (int j = 1; j <= 3; j++) {
	                if (j == 2) {
	                    break outerLoop;  // breaks outer loop directly
	                }
	                System.out.println("i=" + i + " j=" + j);
	            }
	        }
	    }
	}


