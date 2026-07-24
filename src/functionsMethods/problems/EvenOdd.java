package functionsMethods.problems;

import java.util.Scanner;

public class EvenOdd {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
//		Define a program to find out whether a given number is even or odd.
		
		Scanner sc =new Scanner(System.in);
		int num=sc.nextInt();
		evenOdd(num);
	
		
		
	}
	static void evenOdd(int num) {
	    if (num % 2 == 0) {
	        System.out.println("Even");
	    } else {
	        System.out.println("Odd");
	    }
	}

}
