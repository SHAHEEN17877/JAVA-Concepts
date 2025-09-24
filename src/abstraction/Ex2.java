package abstraction;
//hiding interests of banks from outsiders
abstract class bank{
abstract double getInterest();
}
class SBI extends bank{
	double getInterest(){
		return 5.5;
		
	}
}
class HDFC extends bank{
		double getInterest() {
			return 9;
		}
		
	}

public class Ex2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		bank b=new SBI();
		bank c=new HDFC();
		System.out.println("interst of SBI is:"+b.getInterest());
		System.out.println("interst of HDFC is:"+c.getInterest());
		
		

	}

}
