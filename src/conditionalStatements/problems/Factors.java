package conditionalStatements.problems;

import java.util.Scanner;

public class Factors {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Input a number and print all the factors of that number (use loops).
		Scanner sc = new Scanner(System.in);
		System.out.print("Take the number: ");
		int num=sc.nextInt();
		System.out.print("factors of "+ num + " are ");
		for(int i =1;i<=num;i++) {
			if(num%i==0) {
				System.out.print(i+" ");
			}
		}
		
	}

}
