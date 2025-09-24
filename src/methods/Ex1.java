package methods;
//| Type                     | Example                  | Description                       |
//| ------------------------ | ------------------------ | --------------------------------- |
//| **Predefined methods**   | `System.out.println()`   | Already defined in Java libraries |
//| **User-defined methods** | `sum(int a, int b)`      | Created by programmer             |
//| **Static methods**       | `static int cube(int x)` | Called without creating object    |
//| **Instance methods**     | `obj.methodName()`       | Called using object of class      |


public class Ex1 {



		    /* ---------- 1) Predefined method ---------- */
		    // We'll just call System.out.println in main – it's predefined.

		    /* ---------- 2) Static, value‑returning method ---------- */
		    public static int add(int a, int b) {          // returns int
		        return a + b;
		    }

		    /* ---------- 3) Static, void method ---------- */
		    public static void greet(String name) {        // returns nothing
		        System.out.println("Hello, " + name);
		    }

		    /* ---------- 4) Instance (non‑static) method ---------- */
		    public void showInstance() {
		        System.out.println("Instance method executed!");
		    }

		    /* ---------- 5) Method overloading ---------- */
		    public static void print(int x) {
		        System.out.println("Overload int  : " + x);
		    }
		    public static void print(String s) {
		        System.out.println("Overload String: " + s);
		    }

		    /* ---------- 6) Recursive method ---------- */
		    public static long factorial(int n) {
		        return (n == 0) ? 1 : n * factorial(n - 1);
		    }

		    /* ---------- 7) Main method (driver) ---------- */
		    public static void main(String[] args) {

		        System.out.println("=== Java Method Showcase ===");   // predefined method call

		        // Static methods
		        greet("Chatu");                                       // void
		        int sum = add(7, 3);                                  // returns value
		        System.out.println("Sum: " + sum);

		        // Instance method
		        Ex1 obj = new Ex1();
		        obj.showInstance();

		        // Overloaded methods
		        print(42);
		        print("ChatGPT");

		        // Recursive method
		        System.out.println("Factorial of 5: " + factorial(5));
		    }
		
	}
