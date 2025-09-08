package module_11_Interview_Coding;

import java.util.Arrays;

public class MergeArrays {

	public static void main(String[] args) {


		int []rollno1 = new int[4];
		
		rollno1[0] = 25;
		rollno1[1] = 85;
		rollno1[2] = 57;
		rollno1[3] = 37;
		
		int []rollno2 = new int[4];
		
		rollno2[0] = 64;
		rollno2[1] = 29;
		rollno2[2] = 39;
		rollno2[3] = 29;
		
		int []merArrays = new int[rollno1.length + rollno2.length];
		
		for(int i = 0; i < rollno1.length; i++) {
		  merArrays[i] = rollno1[i];
		}

		for(int j = 0; j < rollno1.length; j++) {
			  merArrays[rollno1.length + j] = rollno2[j];
			}
		
		System.out.println(Arrays.toString(merArrays));
	}

}
























