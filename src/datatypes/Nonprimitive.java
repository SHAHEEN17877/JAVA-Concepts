package datatypes;
//Non-primitive data types, also known as reference types,
//are data types that refer to objects and not the actual value stored in memory.
public class Nonprimitive {

	public static void main(String[] args) {
		// TODO Auto-generated method stu

		        // 🔹 String (sequence of characters)
		        String name = "Shaheen";
		        System.out.println("String: " + name);
		        System.out.println("String length: " + name.length());

		        // 🔹 Array (collection of elements of same type)
		        int[] marks = {90, 85, 78};
		        System.out.print("Array elements: ");
		        for (int mark : marks) {
		            System.out.print(mark + " ");
		        }
		        System.out.println();

		        // 🔹 Object of a Class (user-defined type)
		        Person person = new Person("Ali", 23);
		        person.displayInfo();

		        // 🔹 Wrapper class (Integer instead of int)
		        Integer number = 100; // Object representation of int
		        System.out.println("Wrapper Integer value: " + number);
		    }
		}

		// 🔹 User-defined class (Non-primitive type)
		class Person {
		    String name;
		    int age;

		    Person(String n, int a) {
		        name = n;
		        age = a;
		    }

		    void displayInfo() {
		        System.out.println("Person Name: " + name);
		        System.out.println("Person Age: " + age);
		    }
		}
		
		//To Store Complex Data (Beyond Numbers and Characters)
