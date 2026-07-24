package functionsMethods;

import java.util.Scanner;

public class Question {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc =new Scanner(System.in);
//		for(int i =100;i<1000;i++) {
//			if(isArmstrong(i)) {
//				System.out.println(i+ " ");
//			}
//		}
		int n = sc.nextInt();
		boolean ans = isPrime(n);
        System.out.println(ans);
		

	}
//	// print all the 3 digits armstrong number
//	static boolean isArmstrong(int n) {
//		int original=n;
//		int sum=0;
//		while(n>0) {
//			int rem=n%10;
//			sum= sum+(rem*rem*rem);
//			n=n/10;
//		}
//		return sum==original;
//		
//	}
//	
	// check if it is prime or not 
	static boolean isPrime(int n) {
		if(n<=1) {
			return false;
		}  
		int c=2;
		while(c*c<=n) {
			if(n%c==0) {
				return false;
			}
			c++;
		}
		return c*c>n;
	}

}
