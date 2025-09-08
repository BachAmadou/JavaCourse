package module_11_Interview_Coding;

import java.util.Arrays;

public class CountNumberOfOccurenceInArray {

	public static void main(String[] args) {

		int []rollno1 = new int[5];
		
		rollno1[0] = 25;
		rollno1[1] = 37;
		rollno1[2] = 57;
		rollno1[3] = 37;
		rollno1[4] = 77;
		
		Arrays.sort(rollno1);
		
		int count = 1;
		
		System.out.println(Arrays.toString(rollno1));

		for(int i = 1; i < rollno1.length; i++) {
			
			if(rollno1[i] == rollno1[i - 1]) {
				count++;
			}
			else {
				System.out.println("The element at index " + (i - 1) + " has occured " + count + " time");
				count = 1;
				}
			}
		System.out.println("The element at index " + (rollno1.length - 1) + " has occured " + count + " time");
		}
	}

