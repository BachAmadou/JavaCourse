package module_2_Java;

import java.util.Scanner;

public class Circle_Circumference {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out Circumference of Circle using scanner class Circle
		circle_circumference();

	}
	
	static void circle_circumference() {
		// 2*pi*r
		
		System.out.println("Enter the value of C");
		
		double r = scanner.nextDouble();
		double circumference = Math.PI*2*r;
		
		System.out.println("The area of this circumference is: " + circumference);
		
	}
}
