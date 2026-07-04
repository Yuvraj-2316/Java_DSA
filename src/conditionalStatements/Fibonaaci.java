package conditionalStatements;

import java.util.Scanner;

public class Fibonaaci {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// to find the specific fibonaaci number 
		
		Scanner sc = new Scanner(System.in);
		System.out.println("Take a number to find the element: ");
		int number =sc.nextInt();
		
		if(number ==0) {
			
		}else if(number==1) {
			System.out.println(0);
		}
		else {
			int first = 0;
			int second=1;
			
			for(int i=2;i<=number;i++){
				int next = first + second;
				first = second ;
				second =next;
			}
			System.out.println(second);
		}
		
	}

}
