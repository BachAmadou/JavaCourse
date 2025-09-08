package module_practice;

public class Assignment_9 {

	public static void main(String[] args) {
		// Assignment 9 requirement
		// WAP on logical operators with AND, OR, AND-NOT and Or-not
		
		int age = 20;
		String gender = "female";
		
		if(age >= 20 && gender == "female") {
			System.out.println("You can get in for free");
		}
		
		if (age <= 15 || gender == "female") {
			System.out.println("You are eligible");
		}
		
		if (age == 20 && !(gender == "male")) {
			System.out.println("Get a woman");
		}
		
		if (age == 10 || !(gender == "male")) {
			System.out.println("Not the right age");
		}
	}
}
