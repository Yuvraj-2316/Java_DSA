package basic.problems;
import java.util.Scanner;

public class PalindromeString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		String palin=sc.nextLine();
		palin=palin.toLowerCase();
		boolean isPalindrome = true;
		for(int i=0;i<palin.length()/2;i++) {
			if(palin.charAt(i)!=palin.charAt(palin.length()-1-i)) {
				isPalindrome=false;
				break;
			}
		}
			if(isPalindrome) {
				System.out.println("They are a plaindrome.");
			}else {
				System.out.println("They are not a palindrome.");
			
		}

	}

}
