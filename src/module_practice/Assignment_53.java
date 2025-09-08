package module_practice;

import java.util.Scanner;

public class Assignment_53 {
	// WAP to find out avg of value in the array
	public static void main(String[] args) {
		// Create a Scanner object for user input
        Scanner scanner = new Scanner(System.in);

        // Prompt the user for the number of elements
        System.out.print("Enter the number of elements in the array: ");
        int n = scanner.nextInt();

        // Declare an array
        double[] array = new double[n];

        // Input array values
        System.out.println("Enter " + n + " numbers:");
        double sum = 0;
        for (int i = 0; i < n; i++) {
            array[i] = scanner.nextDouble(); // Read user input
            sum += array[i]; // Add to sum
        }
        // Calculate average
        double average = sum / n;
        // Display the result
        System.out.println("Average of array values: " + average);
        // Close the scanner
        scanner.close();
    }
}

