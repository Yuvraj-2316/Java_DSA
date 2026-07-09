package functionsMethods;

public class Scoping {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a=10;
		int b=20;
		String name="Yuvraj";
//		System.out.println(num);
//		System.out.println(marks);
		
		{
			a =78; // reassign the originaal ref variable to some other value , hence you cannaot initalize again
			// already initialised  outside ther block in the same method 
			int c=99;
			name="kunal";
			System.out.println(a);
			System.out.println(name);
			// valuer intialied in this block , will remain in the block
			
			
			
		}
//		 System.out.println(c); // cannot be resolved
		System.out.println(a);
		System.out.println(name);

	}
	static void random(int marks ) {
		int num=67;
		System.out.println(num);
		// function scope  , if we declare any variable in the function it can be only  access in functions only 
		
		
	}
}
