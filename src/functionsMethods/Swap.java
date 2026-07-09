package functionsMethods;

public class Swap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int  b=20;
		// swap number code 
//		
//		int temp=a;
//		a=b;
//		b=temp;
		
		swap(a,b);
		System.out.println(a+" "+b);
		
//		now with functions
		
		String name="Yuvraj";
		changeName(name);
		System.out.println(name);
		

	}
	static void changeName(String name) {
		// TODO Auto-generated method stub
		name="Rahul";//  creating a new object
		
	}
	static void swap(int a ,int b) {
		int temp =a;
		a=b;
		b=temp; //this change will  only be valid in this function scope only
		 
	}
 
}
