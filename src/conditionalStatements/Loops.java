package conditionalStatements;
import java.util.Scanner;
public class Loops {

	public static void main(String[] args) {
				// print from number 1 to 5 
		
//		for(int num =1;num<=5;num++) {
//			System.out.println(num);
//		}
		
		//  print numbers from 1 to n 
		Scanner sc = new Scanner(System.in);
		
//		System.out.println("take a num: ");
//		int num=sc.nextInt();
//		for(int i=1;i<=num;i++) {
//			System.out.print(i+" ");
//		}
	
		/*
		 * while loop 
		 * syntax
		 * while(condition){
		 // body
		 */
		
		int num =1;
		while(num<=5) {
			System.out.println(num);
			num+=1;
		}
		
		// do while loop 
		/*
		 do{
		 //body
		 }while(condition);
		 
		 */

	}

}
