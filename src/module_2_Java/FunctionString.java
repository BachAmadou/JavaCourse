package module_2_Java;

public class FunctionString {

	public static void main(String[] args) {

		String a = "Selenium testing";
		int size = a.length();
		System.out.println(size);
		
		String uppername = a.toUpperCase();
		System.out.println(uppername);
		
		String b = "Java coding";
		String lowercase = b.toLowerCase();
		System.out.println(lowercase);
		
		boolean b1 = b.equals("java coding");
		System.out.println(b1);
		
		boolean b2 = b.equalsIgnoreCase("java coding");
		System.out.println(b2);
		
		
	}

}
