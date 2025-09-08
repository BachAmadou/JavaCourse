package module_11_Interview_Coding;

public class ReplaceCharStringNumeric {
	
//	- replace all the smaller letter with nothing
//	- replace all the capital letters with nothing
//	- replace all the numerics

	public static void main(String[] args) {
		
		String ans = "Automation Testing Is Nice";
		String output1 = ans.replaceAll("[(a-z)]", "");
		
		String ans2 = "Automation Testing Is Nice";
		String output2 = ans.replaceAll("[(A-Z)]", "");
		
		String ans3 = "Automation Testing Is Nice";
		String output3 = ans.replaceAll("[(a)]", "");
		
		System.out.println(output1);
		System.out.println(output2);
		System.out.println(output3);
	}

}
