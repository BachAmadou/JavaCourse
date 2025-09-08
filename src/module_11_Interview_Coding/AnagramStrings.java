package module_11_Interview_Coding;

import java.util.Arrays;

public class AnagramStrings {

	public static void main(String[] args) {
		
		String a1 = "heart";
		String a2 = "earth";
		
		// String s1 = "listen";
		// String s2 = "silent";
		
		if(a1.length() != a2.length()) {
			System.out.println("they are not anagram");
		}
		else {
			
			// String method does not have "sort" method, so we need to convert the String into 
			// array and sort it and get them in characters
			// heart = sort will be [a,e,h,r,t]
			//earth = sort will be [a,e,h,r,t]
			char []c1 = a1.toCharArray();
			char []c2 = a2.toCharArray();
		
			Arrays.sort(c1);
			Arrays.sort(c2);
			
			System.out.println(Arrays.toString(c1));
			System.out.println(Arrays.toString(c2));
			
			if(Arrays.equals(c1, c2) == true) {
				System.out.println("They are Anagram");
			}
			else {
				System.out.println("They are not Anagram");
			}
		}
	}
}
