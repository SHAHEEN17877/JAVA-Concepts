package polymorphism;
//compile time polymorphism(method overloading)
public class Ex1 {
	int add(int a,int b) {
		return a+b;
	}
	double add(double a,double b) {
		return a+b;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Ex1 e=new Ex1();
		System.out.println(e.add(15, 15));
		System.out.println(e.add(12.5, 36.9));

	}

}
//When the method call is resolved at compile time by the compiler, it is called Compile Time Polymorphism.
//
//👉 Achieved By:
//
//Method Overloading
//
//Operator Overloading
//one name many forms