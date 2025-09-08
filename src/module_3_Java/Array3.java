package module_3_Java;

import java.util.Arrays;
import java.util.Scanner;

public class Array3 {

	public static void main(String[] args) {

		Scanner s1 = new Scanner(System.in);
		int []rollno = new int[4];
		
		rollno[0] = s1.nextInt();
		rollno[1] = s1.nextInt();
		rollno[2] = s1.nextInt();
		rollno[3] = s1.nextInt();
		
		
		// NOTE: dont use the concept of for loop to print array
//		for (int i = 0; i < 4; i++) {
//			System.out.println(rollno[i]);
//		}
		
		// Use this method instead
		System.out.println(Arrays.toString(rollno));
		s1.close();
	}

}
