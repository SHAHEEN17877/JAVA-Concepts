package encapsulation;
//we should create variable as private and we can access then if needed from the methods is Encapsulation
//by creating methods within same class we can access them
class Human{
	private String name= "shaheen";
	private int age= 24;
	
	public int getAge() {
		return age;
	}
	public String getName() {
	   return name;
	}
}
public class Ex1 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Human h=new Human();
		//System.out.println(getAge);
		System.out.println(h. getAge()  +"   "+  h . getName());

	}

}
