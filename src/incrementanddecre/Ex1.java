package incrementanddecre;
//. Increment and Decrement Operators
public class Ex1 {

	    public static void main(String[] args) {
	        int a = 10;

	        System.out.println("Original a: " + a);
	        System.out.println("Post-Increment a++: " + a++);
	       // System.out.println("After Post-Increment a: " + a);
	        System.out.println("Pre-Increment ++a: " + ++a);
	        System.out.println("Post-Decrement a--: " + a--);
	       // System.out.println("After Post-Decrement a: " + a);
	        System.out.println("Pre-Decrement --a: " + --a);
	    }
	}

//Pre-Increment (++x)
//Increments the value first, then uses it.
//int x = 5;
//int y = ++x; // x becomes 6, then y is assigned 6


//Post-Increment (x++)
//Uses the current value first, then increments it.
//int x = 5;
//int y = x++; // y is assigned 5, then x becomes 6

//Pre-Decrement (--x)
//Decreases the value first, then uses it.
//int x = 5;
//int y = --x; // x becomes 4, then y is assigned 4

//Post-Decrement (x--)
//Uses the value first, then decreases it.
//int x = 5;
//int y = x--; // y is assigned 5, then x becomes 4


//Convenience and Readability
//They offer a short and clean way to increase or decrease a value by 1.
//x = x + 1;
//We simply write:
//x++;

//Common in Loops and Iterations