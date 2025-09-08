package module_2_Java;

import java.util.Scanner;

public class Circle_Area {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out Area of Circle using scanner class Circle
		circle_area();

	}
	
	static void circle_area() {
		// pi*r*r
		
		System.out.println("Enter the value of R");
		
		double r = scanner.nextDouble();
		double area = Math.PI*r*r;
		
		System.out.println("The area of this circle is: " + area);
		
		scanner.close();
		
	}
}
