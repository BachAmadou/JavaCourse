package module_2_Java;

import java.util.Scanner;

public class ScannerClassPractice {
	
	// WAP to find out Area and Circumference of below using scanner class
	// Circle, Rectangle, Square, Triangle
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		circle_area();
		circle_circumference();
		rectangle_area();
		rectangle_circumference();
		square_area();
		square_circumference();
		triangle_area();
		triangle_circumference();
	}
	
	static void circle_area() {
		// pi*r*r
//		
//		System.out.println("Enter the value of R");
//		
//		double r = scanner.nextDouble();
//		double area = Math.PI*r*r;
//		
//		System.out.println("The area of this circle is: " + area);
//		
//		System.out.println("*********************");
		
	}
	
	static void circle_circumference() {
		// 2*pi*r
//		
//		System.out.println("Enter the value of C");
//		
//		double r = scanner.nextDouble();
//		double circumference = Math.PI*2*r;
//		
//		System.out.println("The area of this circumference is: " + circumference);
//		
//		System.out.println("*********************");
	}
	
	static void  rectangle_area() {
		// a*b
		
//		System.out.println("Enter the value of a");
//		System.out.println("Enter the value of b");
//		
//		double a = scanner.nextDouble();
//		double b = scanner.nextDouble();
//		double area = a * b;
//		
//		System.out.println("The area of this rectangle is: " + area);
//		
//		System.out.println("*********************");
	}
	
	static void rectangle_circumference() {
		// 2(a+b)
		
//		System.out.println("Enter the length of the rectangle");
//		double length = scanner.nextDouble();
//		
//		System.out.println("Enter the width of the rectangle");
//		double width = scanner.nextDouble();
//		
//		double circumference = 2 * (length + width);
//		
//		System.out.println("The circumference of this rectangle is: " + circumference);
//		
//		System.out.println("*********************");
	}

	static void square_area() {
		// a*a
		
//		System.out.println("Enter the side of the square");
//		double side = scanner.nextDouble();
//		
//		double area = side * side;
//		
//		System.out.println("The circumference of this rectangle is: " + area);
//		
//		System.out.println("*********************");
	}
	
	static void square_circumference() {
		// 4*a
		
//		System.out.println("Enter the side of the square");
//		double side = scanner.nextDouble();
//		
//		double circumference = 4 * side;
//		
//		System.out.println("The circumference of this square is: " + circumference);
//		
//		System.out.println("*********************");
	}
	
	static void triangle_area() {
		//  0.5*b*h
		
//		System.out.println("Enter the base of the triangle");
//		double base = scanner.nextDouble();
//		
//		System.out.println("Enter the height of the triangle");
//		double height = scanner.nextDouble();
//		
//		double area = 0.5 * base * height;
//		
//		System.out.println("The area of this triangle is: " + area);
//		
//		System.out.println("*********************");
		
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
		
		System.out.println("*********************");
	}

}
