package module_2_Java;

import java.util.Scanner;

public class Square_Area {
	
	static Scanner scanner = new Scanner(System.in);

	public static void main(String[] args) {
		// WAP to find out area of square using scanner class
		square_area();
	}
	
	static void square_area() {
		// a*a
		
		System.out.println("Enter the side of the square");
		double side = scanner.nextDouble();
		
		double area = side * side;
		
		System.out.println("The area of this square is: " + area);
	}

}
