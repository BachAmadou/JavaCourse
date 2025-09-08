package module_practice;
public class Assignment_43 {	
	// WAP using different methods of String class
	public static void main(String[] args) {		
		class StringMethods {
		    public static void main(String[] args) {
		        // Creating a String
		        String str = "  Hello, Java!  ";
		        // 1️ length() - Get the length of the string
		        System.out.println("Length: " + str.length());
		        // 2️ trim() - Remove leading and trailing spaces
		        System.out.println("Trimmed: '" + str.trim() + "'");
		        // 3️ toUpperCase() & toLowerCase() - Convert case
		        System.out.println("Uppercase: " + str.toUpperCase());
		        System.out.println("Lowercase: " + str.toLowerCase());
		        // 4️ charAt(index) - Get character at a specific index
		        System.out.println("Character at index 7: " + str.charAt(7));
		        // 5️ substring(start, end) - Extract substring
		        System.out.println("Substring (7 to 11): " + str.substring(7, 11));
		        // 6️ contains() - Check if a substring exists
		        System.out.println("Contains 'Java': " + str.contains("Java"));
		        // 7️ startsWith() & endsWith() - Check prefix/suffix
		        System.out.println("Starts with '  Hello': " + str.startsWith("  Hello"));
		        System.out.println("Ends with 'Java!  ': " + str.endsWith("Java!  "));
		        // 8️ replace() - Replace characters or substrings
		        System.out.println("Replace 'Java' with 'World': " + str.replace("Java", "World"));
		        // 9️ split() - Split string into an array
		        String[] words = str.split(",");
		        System.out.println("Split result:");
		        for (String word : words) {
		            System.out.println(word.trim());
		        }

		        // 10 equals() & equalsIgnoreCase() - Compare strings
		        String str2 = "hello, java!";
		        System.out.println("Equals (case-sensitive): " + str.equals(str2));
		        System.out.println("Equals (ignore case): " + str.equalsIgnoreCase(str2));

		        // 1️1️ indexOf() - Find position of a substring
		        System.out.println("Index of 'Java': " + str.indexOf("Java"));

		        // 1️2️ concat() - Concatenate strings
		        System.out.println("Concatenation: " + str.concat(" Welcome!"));

		    }
		}	

	}

}
