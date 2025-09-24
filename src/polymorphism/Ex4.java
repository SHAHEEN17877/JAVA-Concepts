package polymorphism;
//static method overloading
public class Ex4 {
	static int Demo(int a) {
		System.out.println("int:"+a);
		return a;
	}
    
	static String Demo(String b) {
		System.out.println("String:"+b);
		return b;
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex4 e=new Ex4();
		e.Demo("Shaheen");
		e.Demo(22);

	}

}
