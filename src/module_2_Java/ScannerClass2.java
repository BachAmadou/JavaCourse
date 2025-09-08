package module_2_Java;

import java.util.Scanner;

public class ScannerClass2 {
	
	// LESSON 4

	public static void main(String[] args) {
		
		area_of_circle();

	}
	
	static void area_of_circle() {
		System.out.println("Enter the value of R");
		Scanner s1 = new Scanner(System.in);
		
		double r = s1.nextDouble();
		System.out.println("Let's find the area");
		
		double area = Math.PI*r*r;
		System.out.println(area);
		System.out.println("The circle of area is: " + area);
		
		
		
	}

}
