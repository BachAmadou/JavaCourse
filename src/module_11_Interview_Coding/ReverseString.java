
package module_11_Interview_Coding;

public class ReverseString {

	public static void main(String[] args) {
		
		String input = "auto";
		String output = "";
		
		// Bad method
		char c1 = input.charAt(3);
		char c2 = input.charAt(2);
		char c3 = input.charAt(1);
		char c4 = input.charAt(0);
		
		System.out.print(c1);
		System.out.print(c2);
		System.out.print(c3);
		System.out.print(c4);
		
		// Good method
		for (int i = input.length() - 1; i >= 0; i--) {
			char c5 = input.charAt(i);
			output = output + c5;
		}
		System.out.println("This is my input " + input);
		System.out.println("This is my output " + output);
	}

	/*
	 * 
	 * Line-by-Line Explanation
It loops through the string S1 from the last character to the first, 
and builds a new string S2 by appending each character in reverse order.

for(int i = s1.length() - 1; i >= 0; i--)
• 	Initializes  to the last index of the string ()
• 	Continues looping while  is greater than or equal to 0
• 	Decrements  by 1 in each iteration (moving backward through the string)

char s3 = s1.charAt(i);
• 	Retrieves the character at position  from the string 
• 	Stores it in the variable 

s2 = s2 + s3;
• 	Appends the character  to the end of the string 
• 	This builds the reversed string one character at a time

*/
}
