package basic.problems;

import java.util.Scanner;

public class FibonacciSeries {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter the number of terms: ");
        int number = sc.nextInt();

        if (number == 0) {
            // Print nothing
        } 
        else if (number == 1) {
            System.out.println(0);
        } 
        else {

            int first = 0;
            int second = 1;

            System.out.print(first + " " + second + " ");

            for (int i = 1; i <= number - 2; i++) {

                int next = first + second;

                System.out.print(next + " ");

                first = second;
                second = next;
            }
        }

        sc.close();
    }
}