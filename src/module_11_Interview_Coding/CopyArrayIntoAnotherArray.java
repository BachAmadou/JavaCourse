package module_11_Interview_Coding;

import java.util.Arrays;

public class CopyArrayIntoAnotherArray {

	public static void main(String[] args) {
		int []rollno = new int[4];
		
		rollno[0] = 51;
		rollno[1] = 64;
		rollno[2] = 78;
		rollno[3] = 13;
		
		
//		int []rollno2 = new int[3];
//		rollno[0] = rollno2[0];
//		rollno[1] = rollno2[1];
//		rollno[2] = rollno2[2];
//		rollno[3] = rollno2[3];
		
		
		// Method 2
		int []rollno2 = new int[rollno.length];
		
		for (int i = 0; i < rollno.length; i++) {
			rollno2[i] = rollno[i];
		}
		
		System.out.println(Arrays.toString(rollno));
		System.out.println(Arrays.toString(rollno2));
	}
}
