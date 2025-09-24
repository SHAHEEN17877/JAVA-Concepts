package strings;
//A utility class in java.util package.
//
//Used to split a string into tokens (small parts) based on delimiters (like spaces, commas, etc.).
//
//Legacy class (introduced before Java 1.4).
//
//Today, people often use String.split() or Regex, but StringTokenizer is still useful for simple cases.
import java.util.StringTokenizer;
//A utility class in java.util package.
//Used to split a string into tokens (small parts) based on delimiters (like spaces, commas, etc.). // 
//Legacy class (introduced before Java 1.4). // 
//Today, people often use String.split() or Regex, but StringTokenizer is still useful for simple cases.
public class StringTokenizers {

	    public static void main(String[] args) {
//	        StringTokenizer st = new StringTokenizer("Java is fun to learn");
//
//	        while (st.hasMoreTokens()) {
//	            System.out.print(st.nextToken());
//	        }
//	    }
//}



//boolean hasMoreTokens() → checks if more tokens exist.
//
//String nextToken() → returns the next token.
//
//int countTokens() → returns how many tokens are left.
	    	
	    	//custom

  //  public static void main(String[] args) {
//        StringTokenizer st = new StringTokenizer("Apple,Mango,Banana,Orange", ",");
//
//        while (st.hasMoreTokens()) {
//            System.out.println(st.nextToken());
//        }
//    }
//}


   //Returning delimiters also
   // public static void main(String[] args) {
        StringTokenizer st = new StringTokenizer("10-20-30", "-", true);

        while (st.hasMoreTokens()) {
            System.out.println(st.nextToken());
        }
    }
}

