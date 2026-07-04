package basic.problems;
import java.util.Scanner;

public class EvenOddCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Write a program to print whether a number is even or odd, also take input from the user.
		Scanner sc =  new Scanner(System.in);
		System.out.print("Give a number: ");
		int number=sc.nextInt();
		if (number % 2==0) {
			System.out.println("even number");	
		}
		else {
			System.out.println("odd number");
		}
		
	}

}
