package basic.problems;
import java.util.Scanner;

public class Operations {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
//		Take in two numbers and an operator (+, -, *, /) and calculate the value.
		Scanner sc =  new Scanner(System.in);
		System.out.print("Take first number: ");
		float n1=sc.nextFloat();
		System.out.print("Take second number: ");
		float n2=sc.nextFloat();
		// operations 
		System.out.print("Enter operator (+, -, *, /): ");
		char operator = sc.next().charAt(0);
		
		if (operator == '+') {
		    System.out.println(n1 + n2);
		}
		else if (operator == '-') {
		    System.out.println(n1 - n2);
		}
		else if (operator == '*') {
		    System.out.println(n1 * n2);
		}
		else if (operator == '/') {
			if (n2 != 0) {
		        System.out.println(n1 / n2);
		    } else {
		        System.out.println("Cannot divide by zero.");
		    }
		}
		else {
		    System.out.println("Invalid Operator");
		}
	    
		
	
		
		

	}

}
