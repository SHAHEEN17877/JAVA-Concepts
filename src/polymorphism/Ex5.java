package polymorphism;
//absract class polymorphism
abstract class Demo{
	void run() {
		
	}
}
public class Ex5 extends Demo {
	void  run() {
		System.out.println("baby shut tuu duu tuu");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo e=new Ex5();
		e.run();

	}

}
