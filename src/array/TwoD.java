package array;

import java.util.Scanner;

//collection of rows and columns is called 2D array
public class TwoD {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
  Scanner sc=new Scanner(System.in);
  int rows=sc.nextInt();
  int cols=sc.nextInt();
  int [][] numbers=new int [rows][cols];
  //input
  //rows
  for(int i=0;i<rows;i++) {
	  //cols
	  for(int j=0;j<cols;j++) {
		  numbers[i][j]=sc.nextInt();
		  }
  }
  //output
  for(int i=0;i<rows;i++) {
	  for(int j=0;j<cols;j++) {
		  System.out.print(numbers[i][j]+ " ");
	  }
	  System.out.println();
	  }
  }
  
	}


