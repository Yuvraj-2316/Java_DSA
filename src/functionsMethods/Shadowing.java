package functionsMethods;

public class Shadowing {
	static int x=90;

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println(x);
		int x=40;
		System.out.println(x);
		fun();
	}
	static void fun() {
		System.out.println(x);
	}

}
