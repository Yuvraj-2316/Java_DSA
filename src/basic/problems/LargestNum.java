package basic.problems;
import java.util.Scanner;

public class LargestNum {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Take 2 numbers as input and print the largest number.
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter First Number: ");
		float n1 = sc.nextFloat();
		System.out.print("Enter Second Number: ");
		float n2 = sc.nextFloat();
		if(n1>n2) {
			System.out.println("The largest number is "+ n1);
		}
		else {
			System.out.println("The largest number is "+ n2);
		}

	}

}
