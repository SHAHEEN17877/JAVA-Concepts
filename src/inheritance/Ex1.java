package inheritance;
class Ex{
	String name="sami";
	int rollno=33;
	public void Getrecord() {
		System.out.println("i am sami with roll no 33");
	}
}
public class Ex1 extends Ex {
	String name="shaheen";
	int rollno=12;
	public void Getrecord() {
		System.out.println("HA hA HA Ha..");
		System.out.println("here child over rides the features of parent");
	}
	

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex1 e=new Ex1();
		e.Getrecord();

	}

}

//JVM allocates memory for both Parent and Child members in the same object.
//Constructor chaining occurs → Parent constructor runs first, then Child.
//Heap Memory: Objects (variables, methods accessible through reference).
//Stack Memory: Reference variables (c) are stored here.
//Method Area: Class definitions (code) are loaded here.

//Stack Memory
//
//Stores local variables and method calls.
//
//Memory is created when method is invoked and cleared after method ends.
//
//Temporary (not permanent).
//
//Heap Memory
//
//Stores all objects and instance variables.
//
//Memory is freed only when Garbage Collector (GC) runs.
//
//Not permanent, but lasts as long as object reference exists.
//
//Method Area (MetaSpace in newer Java versions)
//
//Stores class definitions (bytecode), static variables, method information.
//
//Loaded once per class by ClassLoader.
//
//More permanent than Heap, but still cleared when JVM shuts down.
//
//PC Register & Native Method Stack
//
//Used for thread execution and native (non-Java) methods.


//Stack → very temporary (method-level).
//
//Heap → semi-permanent (object-level, until GC).
//
//Method Area → most permanent (class-level, lasts until JVM ends).