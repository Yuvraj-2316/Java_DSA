package conditionalStatements.problems;

import java.util.Scanner;

public class InputBased {

	public static void main(String[] args) {
//		Take integer inputs till the user enters 0 and print the sum of all numbers (HINT: while loop)
		
		
		Scanner sc = new Scanner(System.in);
//
//        int sum = 0;
//        int number;
//
//        System.out.println("Enter numbers (Enter 0 to stop):");
//
//        while (true) {
//
//            number = sc.nextInt();
//
//            if (number == 0) {
//                break;
//            }
//
//            sum += number;
//        }
//
//        System.out.println("Sum = " + sum);
        
        
        //Take integer inputs till the user enters 0 and print the largest number from all
		System.out.println("Enter numbers (Enter 0 to stop):");

        int number = sc.nextInt();

        // Edge Case: User enters 0 first
        if (number == 0) {
            System.out.println("No numbers entered.");
            sc.close();
            return;
        }

        int largest = number;

        while (true) {

            number = sc.nextInt();

            if (number == 0) {
                break;
            }

            if (number > largest) {
                largest = number;
            }
        }

        System.out.println("Largest Number = " + largest);
		

	}

}
