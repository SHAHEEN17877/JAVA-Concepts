package abstraction;

//his is the power of abstraction — you interact with behavior, not implementation.


interface Demo{
void prints(); 		
	
}
public class Ex1 implements Demo {
	@Override
	public void prints() {
		// TODO Auto-generated method stub
		System.out.println("Hello");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Demo d1=new Ex1();
  d1.prints();
	}

	

}
