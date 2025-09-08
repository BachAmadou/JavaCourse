package module_11_Interview_Coding;

public class FindNumericInArray {

	public static void main(String[] args) {
		
		String input  = "B a 5 c h 2 o i r";
		
		int countOfAlpha = 0;
		int countOfNumeric = 0;
		int countOfSpace = 0;
		
		char [] c1 = input.toCharArray();
		
		System.out.println(c1);
		
		for(int i = 0; i < c1.length; i++) {
			
			boolean isAlpha =  Character.isAlphabetic(c1[i]);
			boolean isNum = Character.isDigit(c1[i]);
			boolean isSpace = Character.isWhitespace(c1[i]);
			
			if(isAlpha == true) {
				countOfAlpha++;
			}
			if(isNum == true) {
				countOfNumeric++;	
			}
			if(isSpace == true) {
				countOfSpace++;
			}
		}
		 int countOfSpecialCharacters = input.length() - (countOfAlpha + countOfNumeric + countOfSpace);
			System.out.println("Count of special char..." + countOfSpecialCharacters);
		 	System.out.println("Count of alpha..." + countOfAlpha);
			System.out.println("Count of numeric..." + countOfNumeric);
			System.out.println("Count of space..." + countOfSpace);
	}
}


















