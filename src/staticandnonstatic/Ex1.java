package staticandnonstatic;
//static context
//he static keyword is used to indicate that a member (variable, method, block, or nested class) belongs to
//the class itself rather than to instances (objects) of the class.


//Belongs to the class, not to any specific object.
//Can be accessed without creating an object.
//Commonly used for utility methods, main method, and shared variables.

//| `static` can be applied to | Purpose / Behavior                                |
//| -------------------------- | ------------------------------------------------- |
//| Variables                  | Shared by all instances (class-level memory)      |
//| Methods                    | Call without object; can't access non-static data |
//| Blocks                     | Runs once when class is loaded                    |
//| Nested Classes             | Belongs to outer class, no outer object needed    |

public class Ex1 {
	static int age=60;
	static void display() {
		System.out.println("i am too old");
	}


	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex1.display();

	}

	}
//To Save Memory (One Copy for All)
//To Call Methods Without Creating Objects
