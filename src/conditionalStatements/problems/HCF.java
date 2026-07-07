package conditionalStatements.problems;

import java.util.Scanner;

public class HCF {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Take the first number: ");
		int a=sc.nextInt();
		System.out.print("Take the second number: ");
		int b = sc.nextInt();
//		for(int i=Math.min(a,b);i>=1;i--) {
//			if(a%i==0 && b%i==0) {
//				System.out.print("HCF is "+ i);
//				break;
//			}
//			
//	
//		}
		while (b != 0) {

		    int temp = b;   // old b save

		    b = a % b;      // remainder calculate

		    a = temp;       // old b becomes new a

		}
		System.out.println("HCF: "+ a);

	}

}
