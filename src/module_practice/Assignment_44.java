package module_practice;

import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Assignment_44 {
	
	// WAP to print date from Jun1st to Jun 30 in MMMDDYYYY format

	public static void main(String[] args) {
		 // Define the date format
        SimpleDateFormat dateFormat = new SimpleDateFormat("MMMddyyyy");

        // Create a Calendar instance and set it to June 1st
        Calendar calendar = Calendar.getInstance();
        calendar.set(Calendar.MONTH, Calendar.JUNE);
        calendar.set(Calendar.DAY_OF_MONTH, 1);
        calendar.set(Calendar.YEAR, 2025); // You can change the year if needed

        // Loop through June 1st to June 30th
        for (int i = 1; i <= 30; i++) {
            System.out.println(dateFormat.format(calendar.getTime())); // Print formatted date
            calendar.add(Calendar.DAY_OF_MONTH, 1); // Move to the next day
        }
	}
}
