package conditionalStatements;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		/*
		 	Syntax of if statements:
		 	if(boolean expression T or F){
		 	// body 
		 	}
		 	else{
		 	 // do this 
		 	}
		 	 
		 */
		
		int salary = 25000;
//		if(salary>10000) {
//			salary+=1000;
//		}
//		else {
//			salary+=1500;
//		}
		
		// multiple if-else
		
		if(salary==10000) {
			salary+=2000;
		}else if(salary>20000){
			salary+=2000;
		}else {
			salary+=2500;
		}
		
		System.out.println(salary);
		 

	}

}
