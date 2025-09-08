package module_3_Java;

public class StringBufferMethod {

	public static void main(String[] args) {
		// String buffer is mutable in nature, in can be modified
		

		String a1 = new String("Automation "); // we use "concat" for String
		String a2 = a1.concat("Testing");
		
		System.out.println(a1);
		System.out.println(a2);
		
		StringBuffer s1 = new StringBuffer("API"); // we use "append" for StringBuffer
		s1.append(" Testing");
		System.out.println(s1);
		
		
		StringBuffer s2 = new StringBuffer("Im at school");
		s2.append(" College");
		System.out.println(s2);
		
		System.out.println(s2.reverse());
		
		System.out.println(s2.replace(0, 3, "go"));
		
		System.out.println(s2.delete(0, 4));
		
		System.out.println(s2.substring(5));
		
		System.out.println(s2.substring(4, 7));
		
		
		

	}

}
















