package module_practice;

public class Assignment_45 {

	// WAP to reverse the user input string
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String input = "auto";
		String output = "";
		
		for (int i = input.length() - 1; i >= 0; i--) {
			char c1 = input.charAt(i);
			output = output + c1;
		}
		System.out.println("This is my input " + input);
		System.out.println("This is my output " + output);

	}
}
