package basic;
import java.util.Scanner;

public class Temperature {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.print("Please enter temp in C:");
		// to convert celsius to fahreinheight temperatuere
		float tempC= sc.nextFloat();
		float tempF=(tempC * 9/5 ) + 32;
		 System.out.println(tempF);
		
		
		

	}

}
