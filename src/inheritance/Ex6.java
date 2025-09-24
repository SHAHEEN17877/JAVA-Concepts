package inheritance;
//hybrid inheritance

//Interface 1
interface Printable {
 void print();
}

//Interface 2
interface Scannable {
 void scan();
}

//Base Class
class Machine {
 void start() {
     System.out.println("Machine Started");
 }
}

//Derived Class 1
class Printer extends Machine {
 void printDoc() {
     System.out.println("Printing document...");
 }
}

//Derived Class 2 using Multiple Inheritance from interfaces
class SmartPrinter extends Printer implements Printable, Scannable {
 public void print() {
     System.out.println("SmartPrinter printing via Printable interface");
 }

 public void scan() {
     System.out.println("SmartPrinter scanning via Scannable interface");
 }
}
public class Ex6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		SmartPrinter s=new SmartPrinter();
		s.scan();
		s.print();

	}

}

