package functionsMethods;

import java.util.Arrays;

public class VarArgs {

	public static void main(String[] args) {
		// TODO Auto-generated method 
//		demo(2,3,4,56,35);
//		demo("kunal","yuvraj","aditya");
//		multiple(2,4,"kunal");
		fun(456,325,456);
	}
	static void demo(int ... v) {
		System.out.println(Arrays.toString(v));
	}
	static void demo(String ... v) {
		System.out.println(Arrays.toString(v));
	}
	static void multiple(int a, int b,String ...v) {
		
	}
	
	static void fun(int ...v) {
		System.out.println(Arrays.toString(v));
		
	}

}
