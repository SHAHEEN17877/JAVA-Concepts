package staticandnonstatic;
//non static context
//Belongs to a specific object (instance) of the class.
//You must create an object to access it.

public class Ex2 {
	String name="shaheen";
	void demo() {
		System.out.println("Achha u r shaheen");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex2 e=new Ex2();
		e.demo();
		

	}

}
//Useful when you want each object to maintain its own state/data.
