package functionsMethods.problems;

import java.util.Scanner;

public class LargestSmallestNumber {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Take the first num: ");
		int num1=sc.nextInt();
		System.out.println("Take the second num: ");
		int num2=sc.nextInt();
		System.out.println("Take the third num: ");
		int num3=sc.nextInt();
		int largest=largest(num1,num2,num3);
		int smallest=smallest(num1,num2,num3);
		System.out.println("The largest among the number take is "+ largest);
		System.out.println("The smallest among the number take is "+ smallest);
	
	}
	static int largest(int num1, int num2, int num3) {
		int largest=num1;
		if(num2>largest) {
			largest=num2;
		}
		if(num3>largest) {
			largest=num3;
		}
		return largest;
	}
	static int smallest(int num1 , int num2 , int num3 ) {
		int smallest=num1;
		if(num2<smallest) {
			smallest=num2;
		}
		if(num3<smallest) {
			smallest=num3;
		}
		return smallest;
	}
	

}
