package collections.listinterface;
import java.util.*;
public class Stacks {

	    public static void main(String[] args) {
	        Stack<String> stack = new Stack<>();

	        // Push elements
	        stack.push("Book1");
	        stack.push("Book2");
	        stack.push("Book3");

	        System.out.println("Stack: " + stack);

	        // Peek (see top element)
	        System.out.println("Top element: " + stack.peek());

	        // Pop (remove top)
	        System.out.println("Popped: " + stack.pop());

	        System.out.println("After pop: " + stack);
	    }
	}
//
//stack
//
//Extends Vector.
//
//LIFO (Last In First Out) order.
//
//Methods: push(), pop(), peek(), search().
//
//Thread-safe (since Vector is synchronized).
//
//Preferred when working with stack-based logic (undo/redo, backtracking, expression evaluation).




//| Feature       | ArrayList | LinkedList | Vector  | Stack   |
//| ------------- | --------- | ---------- | ------- | ------- |
//| Order         | Yes       | Yes        | Yes     | Yes     |
//| Duplicates    | Allowed   | Allowed    | Allowed | Allowed |
//| Access Speed  | Fast      | Slow       | Fast    | Fast    |
//| Insert/Delete | Slow      | Fast       | Slow    | LIFO    |
//| Thread-Safe   | No        | No         | Yes     | Yes     |


