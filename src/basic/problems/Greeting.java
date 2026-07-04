package basic.problems;
import java.util.Scanner;

public class Greeting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Take name as input and print a greeting message for that particular name.
		Scanner sc = new Scanner(System.in);
		System.out.print("Enter your Name: ");
		String name= sc.nextLine();
		System.out.println("Hello, "+name+ "! Welcome to Chitkara University.");
		sc.close();
		
	}
}
