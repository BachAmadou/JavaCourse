package module_2_Java;

import java.util.Scanner;

public class Rectangle_Circumference {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out Circumference of rectangle using scanner class
		rectangle_circumference();
	}
	
	static void rectangle_circumference() {
		// 2(a+b)
		
		System.out.println("Enter the length of the rectangle");
		double length = scanner.nextDouble();
		
		System.out.println("Enter the width of the rectangle");
		double width = scanner.nextDouble();
		
		double circumference = 2 * (length + width);
		
		System.out.println("The circumference of this rectangle is: " + circumference);
	}
}
