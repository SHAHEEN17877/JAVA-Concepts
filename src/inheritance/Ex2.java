package inheritance;
//single inheritance
class Mango{
	String color="yellow";
	String shape="circle";
	public void Demo1() {
		System.out.println("i love mangoesss");
	}
}
public class Ex2 extends Mango {
	String a="Apple";
	public void Demo1(){
		System.out.println("its amazing:"+a);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex2 e=new Ex2();
		e.Demo1();

	}

}
