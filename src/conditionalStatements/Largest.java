package conditionalStatements;
import java.util.Scanner;

public class Largest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Take a: ");
		int a=sc.nextInt();
		System.out.print("Take b: ");
		int b =sc.nextInt();
		System.out.print("Take c: ");
		int c = sc.nextInt();
		if(a>b && a>c) {
			System.out.println("Maxiumn Number is "+ a);
		}else if(b>a && b>c) {
			System.out.println("Maximum Number is "+ b);
		}else {
			System.out.println("Maximum Number is "+c);
		}

	}

}
