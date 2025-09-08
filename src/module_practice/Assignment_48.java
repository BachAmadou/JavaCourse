package module_practice;

import java.util.Scanner;

public class Assignment_48 {
// WAP in java to get the String as "Welcome To Java"  from the string "welcome to java
	public static void main(String[] args) {
		// Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for input
        System.out.print("Enter a string: ");
        String input = scanner.nextLine(); // Read user input

        // Split the string into words
        String[] words = input.split(" ");
        StringBuilder result = new StringBuilder();

        // Loop through each word and capitalize the first letter
        for (String word : words) {
            if (!word.isEmpty()) {
                result.append(Character.toUpperCase(word.charAt(0))) // Capitalize first letter
                      .append(word.substring(1)) // Append the rest of the word
                      .append(" "); // Add space between words
            }
        }
        // Print the formatted string after trimming extra spaces
        System.out.println("Formatted String: " + result.toString().trim());

        // Close the scanner
        scanner.close();
	}
}
