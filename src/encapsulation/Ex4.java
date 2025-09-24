package encapsulation;


class Students {
	private int rollNo;

	public Students(int rollNo) {
		this.rollNo = rollNo;
	}

	public int getRollNo() {
		return rollNo;
	}

}
public class Ex4 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Students s = new Students(89);
		System.out.println(s.getRollNo());

	}

}

