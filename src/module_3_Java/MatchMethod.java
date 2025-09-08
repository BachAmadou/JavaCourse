package module_3_Java;

public class MatchMethod {

	public static void main(String[] args) {
		
		// check if the given string has exact 5 letters in it
		String a = "world";
		
		boolean b = a.matches("....."); // a dot (.) represents single character
		System.out.println(b);
		
		// check if a given string is starting with "w" or not
		boolean b2 = a.matches("w(.*)"); //(.*) this represents multi characters
		System.out.println(b2);

		// check if a given string ends with "d" or not
		boolean b3 = a.matches("(.*)d");
		System.out.println(b3);
		
		// check if a given string has "man" in it
		String c = "spiderman";
		boolean b4 = c.matches("(.*)man(.*)");
		System.out.println(b4);
	}

}
























