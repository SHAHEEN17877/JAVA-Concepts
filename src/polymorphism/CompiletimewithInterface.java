package polymorphism;
//1. Compile Time Polymorphism with Interfaces
interface Give{
	int add(int a ,int b);
	int add(int a,int b,int c);
}
class Demo1 implements Give{

	@Override
	public int add(int a, int b) {
		// TODO Auto-generated method stub
		return a+b;
		
	}

	@Override
	public int add(int a, int b, int c) {
		// TODO Auto-generated method stub
		return a+b+c;
		
	}
	
}
public class CompiletimewithInterface {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo1 d=new Demo1();
		System.out.println(d.add(45, 7));
		System.out.println(d.add(12, 12, 12));
	}

}
