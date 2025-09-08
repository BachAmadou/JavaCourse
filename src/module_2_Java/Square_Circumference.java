package module_2_Java;

import java.util.Scanner;

public class Square_Circumference {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out Circumference of square using scanner class
		square_circumference();
	}
	
	static void square_circumference() {
		// 4*a
		
		System.out.println("Enter the side of the square");
		double side = scanner.nextDouble();
		
		double circumference = 4 * side;
		
		System.out.println("The circumference of this square is: " + circumference);
	}
}
