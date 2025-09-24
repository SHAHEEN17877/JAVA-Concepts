package flowcontrolstmts;

public class continueex {

	    public static void main(String[] args) {
	        for (int i = 1; i <= 10; i++) {
	            if (i == 5) {
	                continue;  // skip this iteration when i = 5
	            }
	            System.out.println(i);
	        }
	    }
	}



