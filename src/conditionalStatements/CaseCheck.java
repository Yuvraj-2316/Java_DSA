package conditionalStatements;

import java.util.Scanner;

public class CaseCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		char ch = sc.next().trim().charAt(0);
		
		if(ch >='a' && ch<='z') {
			System.out.println("Lowercase");
		}else {
			System.out.println("UpperCase");
		}
		
		
//		System.out.println(ch);
		
		
//		String word = "    hello    ";
//		System.out.println(word.trim());
	}

}
