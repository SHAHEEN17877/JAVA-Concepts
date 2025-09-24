package flowcontrolstmts;
//if you don’t use break in a switch case, the program continues executing the next cases until it finds a break or reaches the end of the switch block.
//This behavior is called fall-through.
public class switchfallthrough {

	
	    public static void main(String[] args) {
	        int day = 5;

	        switch (day) {
	            case 1:
	                System.out.println("Monday");
	            case 2:
	                System.out.println("Tuesday");
	            case 3:
	                System.out.println("Wednesday");
	            case 4:
	                System.out.println("Thursday");
	            case 5:
	                System.out.println("Friday");
	            case 6:
	                System.out.println("Saturday");
	            case 7:
	                System.out.println("Sunday");
	            default:
	                System.out.println("Invalid Day");
	        }
	    }
	}
//Here, because there is no break after case 5, execution falls through and prints everything after it.


