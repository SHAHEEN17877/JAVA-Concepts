package encapsulation;

//encapsulation with constructor
class Student{
	private String name="kli";
	public void Student(String name) {
		this.name=name;
	}
	public String getName() {
		return name;
	}
	
}
public class Ex3 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s=new Student();
		System.out.println(s.getName());

	}

}



