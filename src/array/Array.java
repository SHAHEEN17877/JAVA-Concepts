package array;

import java.util.Scanner;

public class Array {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		int n=3;
//int [] age= {89,90,40};
//for(int i=0;i<n;i++) {
//System.out.println(age[i]);
//	}
//
//}}
		
		
		

//int [] marks=new int[3];
//marks[0]=70;
//marks[1]=90;
//marks[2]=95;
//
////System.out.println(marks[0]);
////System.out.println(marks[1]);
////System.out.println(marks[2]);
//
//for(int i=0;i<3;i++) {
//	System.out.println(marks[i]);
//}
		
		
Scanner sc=new Scanner(System.in);
int size=sc.nextInt();
int numbers[]=new int[size];
//input
for(int i=0;i<size;i++) {
	numbers[i]=sc.nextInt();
	
}
//output
for(int i=0;i<size;i++) {
	System.out.println(numbers[i]);
}

}
}