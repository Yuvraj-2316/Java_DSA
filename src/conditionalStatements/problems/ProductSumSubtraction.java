package conditionalStatements.problems;

import java.util.Scanner;

public class ProductSumSubtraction {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Subtract the Product and sum of Digits of an integer
		Scanner sc =  new Scanner(System.in);
		int sum =0;
		int product=1;
		System.out.print("Take the number: ");
		int num=sc.nextInt();
		while(num>0) {
			int digit=num%10;
			sum=sum+digit;
			product=product*digit;
			num=num/10;
		}
		System.out.println("Subtraction of Product and sum of Digits of an integer: "+ (product-sum));

	}

}
