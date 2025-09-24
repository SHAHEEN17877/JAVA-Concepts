package encapsulation;
//validation setter

class Demo{
	private int age=20;
	public void Demo(int age) {
		this.age=age;
	}
	public void GetAge() {
		if(age>18) {
			System.out.println("you are eligible for vote");
		}else {
			System.out.println("you are not eligible");
		}
		
		
	}
	
}
public class Ex5 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Demo d=new Demo();
		d.GetAge();

	}

}
