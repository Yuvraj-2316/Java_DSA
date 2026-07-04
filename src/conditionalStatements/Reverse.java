package conditionalStatements;

import java.util.Scanner;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter the number: ");
		int number= sc.nextInt();
		int rev=0;
		while(number >0) {
			int rem=number%10;
			rev=rev*10+rem;
			number=number/10;
		}
		System.out.println("Reversed Number is "+ rev);
		

	}

}
