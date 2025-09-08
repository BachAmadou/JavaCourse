package module_3_Java;

import java.util.Arrays;
import java.util.Scanner;

public class Array4 {

	public static void main(String[] args) {
	
		Scanner s1 = new Scanner(System.in);
		System.out.println("Enter the value of the array at run time");
		int []rollno = new int[s1.nextInt()]; // taking the value at run time
		
		// Note: Don't hard code the condition in an array, use the "arrayName.length" as below
		for (int i = 0; i < rollno.length; i++) {
			System.out.println("Enter the value at index position: " + i);
			rollno[i] = s1.nextInt();
		}		
		System.out.println("The output is: " + Arrays.toString(rollno));
	}
}