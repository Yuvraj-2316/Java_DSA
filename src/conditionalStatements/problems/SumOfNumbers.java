package conditionalStatements.problems;

import java.util.Scanner;

public class SumOfNumbers {

	public static void main(String[] args) {

	        Scanner sc = new Scanner(System.in);

	        int negativeSum = 0;
	        int positiveEvenSum = 0;
	        int positiveOddSum = 0;

	        while (true) {

	            System.out.print("Enter a number (0 to stop): ");
	            int number = sc.nextInt();

	            if (number == 0) {
	                break;
	            } else if (number < 0) {
	                negativeSum += number;
	            } else if (number % 2 == 0) {
	                positiveEvenSum += number;
	            } else {
	                positiveOddSum += number;
	            }
	        }

	        System.out.println();
	        System.out.println("Sum of Negative Numbers = " + negativeSum);
	        System.out.println("Sum of Positive Even Numbers = " + positiveEvenSum);
	        System.out.println("Sum of Positive Odd Numbers = " + positiveOddSum);

	        sc.close();

	}

}
