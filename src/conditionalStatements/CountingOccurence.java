package conditionalStatements;

import java.util.Scanner;

public class CountingOccurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// count the number off occurence of number 3 in 134363
		
		Scanner sc = new Scanner(System.in);
		
		System.out.print("Enter the number: ");
		long number = sc.nextLong();

		System.out.print("Enter the digit to count: ");
		int target = sc.nextInt();
		
		int count=0;
		while(number>0) {
			long remainder=number%10;
			if(remainder==target) {
				count++;
			}
			number=number/10;
		}
		System.out.println(count);
	}

}
