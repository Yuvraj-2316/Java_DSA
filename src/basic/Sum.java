package basic;

import java.util.Scanner;
public class Sum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter first Digit:");
		int num1= sc.nextInt();
		System.out.println("Enter second Digit:");
		int num2= sc.nextInt();
	
		int sum = num1 + num2 ;
		System.out.println("The sum of both the numbers :"+sum);

	}

}
