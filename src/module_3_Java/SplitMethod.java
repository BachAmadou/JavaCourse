package module_3_Java;

import java.util.Arrays;

public class SplitMethod {

	public static void main(String[] args) {

		String a = "My name is Bach";
		String [] output = a.split(" ");
		System.out.println(Arrays.toString(output));
		
		String [] output2 = a.split(" ", 3);
		System.out.println(Arrays.toString(output2));
		
		String a2 = new String("Bach");
		System.out.println(a2);

	}

}
