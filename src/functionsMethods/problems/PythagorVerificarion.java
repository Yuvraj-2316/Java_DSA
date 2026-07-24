package functionsMethods.problems;

import java.util.Scanner;

public class PythagorVerificarion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc= new Scanner(System.in);
		System.out.println("Take the first Number: ");
		int a=sc.nextInt();
		System.out.println("Take the Second Number: ");
		int b=sc.nextInt();
		System.out.println("Take the third Number: ");
		int c=sc.nextInt();
		boolean check=checkPytha(a,b,c);
		if(check) {
			System.out.println("Pyhtagores theorem is valid");
		}else {
			System.out.println("theorem is not valid");
		}
		
		
	}
	static boolean checkPytha(int a, int b, int c) {
		if (a <= 0 || b <= 0 || c <= 0) {
		    return false;
		}
		if (a >= b && a >= c) {
		    return b * b + c * c == a * a;
		}
		else if(b>=c && b>=a) {
			return a*a +c*c==b*b;
		}else {
			return a * a + b * b == c * c;
		}
		
	}

}
