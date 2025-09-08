package module_practice;

import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class Assignment_46 {
	// WAP to calculate age of a person if he enters his DOB

	public static void main(String[] args) {
		 // Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for DOB input
        System.out.print("Enter your Date of Birth (YYYY-MM-DD): ");
        String dobInput = scanner.nextLine(); // Read user input

        // Convert input string to LocalDate
        LocalDate dob = LocalDate.parse(dobInput);

        // Get the current date
        LocalDate currentDate = LocalDate.now();

        // Calculate age using Period.between()
        Period age = Period.between(dob, currentDate);

        // Display the calculated age
        System.out.println("Your age is: " + age.getYears() + " years, " + age.getMonths() + " months, and " + age.getDays() + " days.");

        //Close the scanner
        scanner.close();
	}
}
