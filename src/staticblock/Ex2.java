package staticblock;
//Initializing static variable
public class Ex2 {

		    static int x;

		    static {
		        x = 10;
		        System.out.println("x initialized to: " + x);
		    }

		    public static void main(String[] args) {
		        System.out.println("x in main: " + x);
		    }
		

}
//Share a Common Value Across All Objects
