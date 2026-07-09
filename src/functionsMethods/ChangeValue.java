package functionsMethods;

import java.util.Arrays;

public class ChangeValue {

	public static void main(String[] args) {
		// TODO Auto-generated method stu
		int[] arr= {1,2,3,45,6};
		change(arr);
		System.out.println(Arrays.toString(arr));
		
	}
	static void change(int[] nums) {
		nums[0]=99;
	}

}
