package functionsMethods.problems;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.print("take the number: ");
		int num=sc.nextInt();
		boolean palindrome= isPalindrome(num);
		if(palindrome) {
			System.out.println("It is a plaindrome");
		}else {
			System.out.println("it is not a palindrome");
		}

	}
	static boolean isPalindrome(int num) {
		int original = num;
		int rev=0;
		while(num>0) {
			int rem=num%10;
			rev=rev*10+rem;
			num=num/10;
		}
		return rev== original;
		
	}

}
