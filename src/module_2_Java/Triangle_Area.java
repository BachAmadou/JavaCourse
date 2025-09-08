package module_2_Java;

import java.util.Scanner;

public class Triangle_Area {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out area of triangle using scanner class
		triangle_area();
	}
	
	static void triangle_area() {
		//  0.5*b*h
		
		System.out.println("Enter the base of the triangle");
		double base = scanner.nextDouble();
		
		System.out.println("Enter the height of the triangle");
		double height = scanner.nextDouble();
		
		double area = 0.5 * base * height;
		
		System.out.println("The area of this triangle is: " + area);	
	}
}
