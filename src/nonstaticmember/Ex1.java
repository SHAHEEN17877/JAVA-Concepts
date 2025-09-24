package nonstaticmember;
//Non Static Members
//Non-static members (also called instance members) are associated with objects of a class rather than the class itself. These include:
public class Ex1 {

	    int age = 25; // Non-static variable

	    public static void main(String[] args) {
	        Ex1 p1 = new  Ex1();
	        Ex1 p2 = new Ex1();
	        p2.age = 30;

	        System.out.println(p1.age); // 25
	        System.out.println(p2.age); // 30
	    }
	}


