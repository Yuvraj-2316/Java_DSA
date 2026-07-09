package conditionalStatements.problems;

import java.util.Scanner;

public class LCM {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Take the first number: ");
		int a=sc.nextInt();
		System.out.print("Take the second number: ");
		int b = sc.nextInt();
		int x = a;
		int y = b;
		while (b != 0) {

		    int temp = b;   // old b save

		    b = a % b;      // remainder calculate

		    a = temp;       // old b becomes new a

		}
		int hcf=a;
		int lcm=(x*y)/hcf;
		System.out.println("LCM is "+ lcm);

	}

}
