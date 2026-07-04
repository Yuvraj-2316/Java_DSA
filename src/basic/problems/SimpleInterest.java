package basic.problems;
import java.util.Scanner;

public class SimpleInterest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Write a program to input principal, time, and rate (P, T, R) from the user and find Simple Interest.
		// SI = (P*R*T)/100
		Scanner sc = new Scanner(System.in);
		System.out.print("Take P:");
		float P=sc.nextFloat();
		System.out.print("Take R: ");
		float R=sc.nextFloat();
		System.out.print("Take T: ");
		float T= sc.nextFloat();
		float SI= (P*R*T)/100;
		System.out.println("Simple Interest : "+SI);
		
	}

}
