package strings;
//String Comparison
public class Comparision {

	    public static void main(String[] args) {
	        String s1 = "Hello";     // String literal → stored in String Pool
	        String s2 = "Hello";     // Reuses the same object
	        String s3 = new String("Hello"); // Creates new object in heap

	        System.out.println(s1 == s2); // true (same pool object)
	        System.out.println(s1 == s3); // false (different object)
	        
	        
	        
//	      
//	                String s1 = "Java";
//	                String s2 = new String("Java");
//
//	                System.out.println(s1.equals(s2)); // true (same content)
//	                
//	                
//	            
//	                        String s1 = "Hello";
//	                        String s2 = "hello";
//
//	                        System.out.println(s1.equalsIgnoreCase(s2)); // true
//	                        
//	                        
//	                       
//	                                String s1 = "Apple";
//	                                String s2 = "Banana";
//	                                String s3 = "Apple";
//
//	                                System.out.println(s1.compareTo(s2)); // negative (Apple < Banana)
//	                                System.out.println(s2.compareTo(s1)); // positive (Banana > Apple)
//	                                System.out.println(s1.compareTo(s3)); // 0 (equal)
	                            }
	                        }

	                    
//	| Method                | What it Compares        | Case-sensitive | Returns             |
//	| --------------------- | ----------------------- | -------------- | ------------------- |
//	| `==`                  | Reference (memory)      | Yes            | `true/false`        |
//	| `.equals()`           | Content (characters)    | Yes            | `true/false`        |
//	| `.equalsIgnoreCase()` | Content                 | No             | `true/false`        |
//	| `.compareTo()`        | Content (Unicode order) | Yes            | `int` (-ve, 0, +ve) |
//
//
