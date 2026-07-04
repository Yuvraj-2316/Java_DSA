package basic.problems;
import java.util.Scanner;

public class Armstrong {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        System.out.print("Enter the starting number: ");
        int start = sc.nextInt();

        System.out.print("Enter the ending number: ");
        int end = sc.nextInt();

        System.out.println("Armstrong numbers between " + start + " and " + end + " are:");
        
        for (int i= start;i<=end;i++) {
        	int original =i;
        	int number=i;
        	int sum=0;
        	while(number>0) {
        		int digit=number%10;
        		sum=sum+(digit*digit*digit);
        		number=number/10;
        	}
        	if(sum==original) {
        		System.out.println(original);
        	}
        }
		

	}

}
