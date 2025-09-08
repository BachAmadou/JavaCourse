package module_2_Java;

public class FunctionString2 {

	public static void main(String[] args) {
		
		String a = "Selenium testing";
		boolean a1 = a.contains("testing");
		System.out.println(a1);
		
		String full = a.concat(" is an automation");
		System.out.println(full);
		
		String b = "word";
		char b1 = b.charAt(0);
		System.out.println(b1);
		
		int c = b.indexOf('W');
		System.out.println(c);

	}

}
