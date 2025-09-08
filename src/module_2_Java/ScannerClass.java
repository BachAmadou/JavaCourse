package module_2_Java;

import java.util.Scanner;

public class ScannerClass {
	
	// LESSON 3

	public static void main(String[] args) {
	
		Scanner s1 = new Scanner(System.in);
		
		// you are invoking constructor of scanner class which always a parametrized type
		
		String name = s1.next();
		int age = s1.nextInt();
		boolean answer = s1.hasNextBoolean();
		byte s2 = s1.nextByte();
		short s3 = s1.nextShort();
		long s4 = s1.nextLong();
		float s5 = s1.nextFloat();
		double d1 = s1.nextDouble();
		
		s1.close();
	}

}
