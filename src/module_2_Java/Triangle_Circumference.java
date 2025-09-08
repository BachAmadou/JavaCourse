package module_2_Java;

import java.util.Scanner;

public class Triangle_Circumference {
	
	static Scanner scanner = new Scanner(System.in);
	public static void main(String[] args) {
		// WAP to find out Circumference of triangle using scanner class
		triangle_circumference();
	}	
	static void triangle_circumference() {
		//  a+b+c	
		System.out.println("Enter the length 1 of the triangle");
		double length_1 = scanner.nextDouble();
		
		System.out.println("Enter the balength 2 of the triangle");
		double length_2 = scanner.nextDouble();
		
		System.out.println("Enter the balength 3 of the triangle");
		double length_3 = scanner.nextDouble();
		
		double circumference = length_1 + length_2 +length_3;
		
		System.out.println("The circumference of this triangle is: " + circumference);
	}
}
