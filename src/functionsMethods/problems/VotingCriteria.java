package functionsMethods.problems;

import java.util.Scanner;

public class VotingCriteria {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		
//		A person is eligible to vote if his/her age is greater than or equal to 18. Define a method to find out if he/she is eligible to vote.
		Scanner sc= new Scanner(System.in);
		int age=sc.nextInt();
//		CanVote(age);
		boolean ans=CanVote(age);
		if(ans) {
		    System.out.println("Person can vote.");
		} else {
		    System.out.println("Person cannot vote.");
		}
		 

	}
//	static void CanVote(int age) {
//		if(age>=18) {
//			System.out.println("Person can vote ");
//		}else {
//			System.out.println("You are not able to vote");
//		}
//	}
	
	static boolean CanVote(int age) {
		return age>=18;
	}

}
