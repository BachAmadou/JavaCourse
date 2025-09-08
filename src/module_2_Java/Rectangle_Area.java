package module_2_Java;

import java.util.Scanner;

public class Rectangle_Area {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out area of rectangle using scanner class
		rectangle_area();
	}
	
	static void  rectangle_area() {
		// a*b
		
		System.out.println("Enter the value of a");
		double a = scanner.nextDouble();
		
		System.out.println("Enter the value of b");
		double b = scanner.nextDouble();
		
		double area = a * b;
		
		System.out.println("The area of this rectangle is: " + area);

	}
}
