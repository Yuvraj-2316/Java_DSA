package conditionalStatements.problems;

import java.util.Scanner;

public class PalindromeNo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Take the number: ");
		int n =sc.nextInt();
		int orig=n;
		int rev=0;
		while(n!=0) {
			int digit=n%10;
			rev=rev*10+digit;
			n=n/10;
		}
		if(rev==orig) {
			System.out.println("No. is palindrome");
		}else {
			System.out.println("No. is not palindrome");
		}
	}

}
