package module_11_Interview_Coding;

import java.util.Arrays;

public class CopyArrayIntoAnotherArrayInReverse {

	public static void main(String[] args) {

		int []rollno = new int[4];
		
		rollno[0] = 51;
		rollno[1] = 64;
		rollno[2] = 78;
		rollno[3] = 17;
		
		
//		int []rollno2 = new int[4];
//		rollno2[3] = rollno[0];
//		rollno2[2] = rollno[1];
//		rollno2[1] = rollno[2];
//		rollno2[0] = rollno[3];
		
		
		// Method 2
		int []rollno2 = new int[rollno.length];
		
		for (int i = 0, j = rollno.length - 1; i < rollno.length; i++, j--) {
			rollno2[j] = rollno[i];
		}
		
		System.out.println(Arrays.toString(rollno));
		System.out.println(Arrays.toString(rollno2));
	}
}
