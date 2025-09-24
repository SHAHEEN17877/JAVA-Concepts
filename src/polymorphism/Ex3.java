package polymorphism;
//polymorphism with lamda expression
public class Ex3 {

		// TODO Auto-generated method stub
		interface Calculator {
		    int operation(int a, int b);
		}


		    public static void main(String[] args) {
		        Calculator add = (a, b) -> a + b;
		        Calculator multiply = (a, b) -> a * b;

		        System.out.println("Addition: " + add.operation(4, 5));     // 9
		        System.out.println("Multiplication: " + multiply.operation(4, 5)); // 20
		    


	}

}
