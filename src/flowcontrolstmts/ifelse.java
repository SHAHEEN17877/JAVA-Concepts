package flowcontrolstmts;

import java.util.Scanner;

//flow control statements are used to decide how the program should execute step by step. Without them,
//a program would just run line by line from top to bottom with no decision-making or repetition.
public class ifelse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("enter the age");
		int a=sc.nextInt();
		if(a<18) {
			System.out.println("not eligible to vote");
		}
		else {
			System.out.println("eligible....!!!!!!!!!!!!");
		}
		

	}

}
