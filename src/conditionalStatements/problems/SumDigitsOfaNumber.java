package conditionalStatements.problems;

import java.util.Scanner;

public class SumDigitsOfaNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int sum=0;
		System.out.print("Take the number: ");
		int num=sc.nextInt();
		while(num!=0){
			int digit=num%10;
			sum=sum+digit;
			num=num/10;
		}
		System.out.println("Required sum is "+ sum);
		
		
		

	}

}
