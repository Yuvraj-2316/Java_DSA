package switchStatements;

import java.util.Scanner;

public class Switch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
//		String fruit = sc.next();
//		if(fruit.equals("mango")) {
//			System.out.println("King of fruit");
//		}
//		if(fruit.equals("apple")) {
//			System.out.println("a sweet red fruit ");
//		}
		
		 // by switch conditions 
		
//		switch(fruit) {
//		case "Mango":
//			System.out.println("King of fruit");
//			break;
//		case "Apple":
//			System.out.println("red sweet fruit");
//			break;
//		case "Grapes":
//			System.out.println("small fruits");
//			break;
//		default:
//			System.out.println("please enter a valid fruit");
//		}

		int day = sc.nextInt();
		
//		switch (day) {
//		case 1 -> System.out.println("Monday");
//		case 2 -> System.out.println("Tuesday");
//		case 3 -> System.out.println("Wednesday");
//		case 4 -> System.out.println("Thursday");
//		case 5-> System.out.println("Friday");
//		case 6 -> System.out.println("Saturday");
//		case 7 -> System.out.println("Sunday");
//	}
		
		
		switch (day) {
		case 1:
		case 2:
		case 3:
		case 4:
		case 5:
		System.out.println("Weekday");
		break;
		case 6:
		case 7:
		System.out.println("Weekend");
		break;
	}
	}
}
