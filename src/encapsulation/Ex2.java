package encapsulation;
//setAge
class Hi{
	private int age;
	private int number;
	
	public int SetAge(int age) {
		return age;
	}
	public int setNumber(int number) {
		return number;
	}
}


public class Ex2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Hi h=new Hi();
		System.out.println(h.SetAge(67) +" "+h.setNumber(987));

	}

}
