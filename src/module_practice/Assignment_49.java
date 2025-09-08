package module_practice;

import java.util.Scanner;

public class Assignment_49 {	
	// WAP on switch case with switch parameter as user input String
	public static void main(String[] args) {
		// Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);
        // Prompt the user for input
        System.out.print("Enter a command (start, stop, restart, exit): ");
        String userInput = scanner.nextLine().toLowerCase(); // Convert input to lowercase for case-insensitive matching

        // Switch case with string parameter
        switch (userInput) {
            case "start":
                System.out.println("System is starting...");
                break;
            case "stop":
                System.out.println("System is stopping...");
                break;
            case "restart":
                System.out.println("System is restarting...");
                break;
            case "exit":
                System.out.println("Exiting the program...");
                break;
            default:
                System.out.println("Invalid command! Please enter start, stop, restart, or exit.");
        }
        // Close the scanner
        scanner.close();
    }
}



