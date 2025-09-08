package module_practice;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class Assignment_47 {

	public static void main(String[] args) {
		// WAP to print Date in MMMDDYYYY format exactly after 1 month from current date
		 // Get the current date
        LocalDate currentDate = LocalDate.now();

        // Add one month to the current date
        LocalDate futureDate = currentDate.plusMonths(1);

        // Define the date format (MMMDDYYYY)
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MMMddyyyy");

        // Format and print the future date
        System.out.println("Date exactly one month from today: " + futureDate.format(formatter));
    }
}
