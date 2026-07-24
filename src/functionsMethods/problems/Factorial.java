package functionsMethods.problems;

import java.util.Scanner;

public class Factorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        if (num < 0) {
            System.out.println("Factorial is not defined for negative numbers.");
        } else {
            System.out.println("Factorial = " + factorial(num));
        }

        sc.close();
    }

    static int factorial(int num) {

        int fact = 1;

        while (num > 0) {
            fact *= num;
            num--;
        }

        return fact;
    }
}