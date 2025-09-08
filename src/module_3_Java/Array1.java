package module_3_Java;

import java.util.Arrays;

public class Array1 {

	public static void main(String[] args) {
		
		int []rollno = new int[3];
		rollno[0] = 74;
		rollno[1] = 25;
		rollno[2] = 27;
		
		String []name = new String[3];
		name[0] = "Jave";
		name[1] = "Python";
		name[2] = "Ruby";
		
		
		for (int i = 0; i <= 2; i++) {
			
			System.out.println(rollno[i]);
			System.out.println(name[i]);
			
			System.out.println(Arrays.toString(rollno));
			System.out.println(Arrays.toString(name));
		}
	}
}
