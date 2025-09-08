package module_practice;

import java.util.Arrays;

public class Assignment_52 {
	
	// WAP to copy one array to another array in reverse order

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
int []rollno = new int[4];
		
		rollno[0] = 51;
		rollno[1] = 64;
		rollno[2] = 78;
		rollno[3] = 17;

		int []rollno2 = new int[rollno.length];
		
		for (int i = 0, j = rollno.length - 1; i < rollno.length; i++, j--) {
			rollno2[j] = rollno[i];
		}
		
		System.out.println(Arrays.toString(rollno));
		System.out.println(Arrays.toString(rollno2));
	}
}
