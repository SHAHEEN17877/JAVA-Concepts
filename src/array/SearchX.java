package array;

import java.util.Scanner;

public class SearchX {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
	   int	size=sc.nextInt();
	   int numbers[]=new int[size];
	   //input
	   for(int i=0;i<size;i++) {
		   numbers[i]=sc.nextInt();
	   }
	   int x=sc.nextInt();
			   for(int i=0;i<numbers.length;i++) {
				   if(numbers[i] ==x ) {
					   System.out.println("element found at index:"+i);
				   }
				   else {
					   System.out.println("element not found");
				   }
			   }

	}

}
