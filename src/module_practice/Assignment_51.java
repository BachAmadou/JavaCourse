package module_practice;

import java.util.Arrays;

public class Assignment_51 {
	// WAP to copy one array in to another array

	public static void main(String[] args) {
int []rollno = new int[4];
		
		rollno[0] = 51;
		rollno[1] = 64;
		rollno[2] = 78;
		rollno[3] = 13;
		
		int []rollno2 = new int[rollno.length];
		
		for (int i = 0; i < rollno.length; i++) {
			rollno2[i] = rollno[i];
		}
		
		System.out.println(Arrays.toString(rollno));
		System.out.println(Arrays.toString(rollno2));

	}
}
