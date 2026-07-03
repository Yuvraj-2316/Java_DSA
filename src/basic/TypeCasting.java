package basic;
import java.util.Scanner;

public class TypeCasting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		float num = sc.nextFloat();
		
//		int num=sc.nextInt();
//		System.out.println(num); // now to  convert  int to float we use type casting(type conversions)
		
		//  both the types should be compatible 
		// destined type should be greater than the othe type 
		
		//type casting 
		
//		int num = (int)(67.56f);
//		System.out.println(num);
//		
		// automatic type promotion in expressions
		
//		int a = 257;
//		byte b =(byte)(a);
//		System.out.println(b); // in this case maximum value we can put is 256 but to push  257 it not possible so it simply take the remainder by dividing 257%256
		
		byte a=40;
		byte b =50;
		byte c=100;
		int d =(a*b)/c;
		System.out.println(d);
		

	}

}
