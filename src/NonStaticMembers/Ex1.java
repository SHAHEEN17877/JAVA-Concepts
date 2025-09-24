package NonStaticMembers;
//Non Static Members

//1.Non-static Variables (Instance Variables)
//2.Non-static Methods (Instance Methods)

public class Ex1 {

		    int num = 10;  // non-static variable

		    void show() {  // non-static method
		        System.out.println("Number: " + num);
		    }

		    public static void main(String[] args) {
		        Ex1 obj1 = new Ex1();
		        Ex1 obj2 = new Ex1();

		        obj1.num = 100;  // Changes only for obj1
		        obj2.num = 200;  // Changes only for obj2

		        obj1.show();  // Output: Number: 100
		        obj2.show();  // Output: Number: 200
		    
		    }

}
//Used for object-specific data and behavior.

//Unlike static, they are not shared, making them ideal for individual properties like bank balance, student name, etc.