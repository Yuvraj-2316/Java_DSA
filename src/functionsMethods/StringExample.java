package functionsMethods;

import java.util.Scanner;

public class StringExample {

	public static void main(String[] args) {
//		// TODO Auto-generated method 
		
//		String message=greet();
//		System.out.println(message);
		Scanner sc = new Scanner(System.in);
		System.out.print("enter your name: ");
		String name= sc.next();
		String personalised=myGreet("Yuvraj");
		System.out.println(personalised);
	}
	static String myGreet(String name) {
		String message = "hello "+ name;
		return message;
		
		// TODO Auto-generated method stub
	}
	static String greet() {
		String greeting="how are you";
		return greeting;
		
	}

}
