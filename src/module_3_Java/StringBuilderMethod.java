package module_3_Java;
import java.lang.StringBuilder;

public class StringBuilderMethod {

	public static void main(String[] args) {
		
		// String Builder is mutable, it can be modified
	
		String a1 = new String("Automation ");
		String a2 = a1.concat("Testing");
		
		System.out.println(a1);
		System.out.println(a2);
		
		StringBuilder s2 = new StringBuilder("Manual");
		s2.append(" testing");
		System.out.println(s2);
		

	}

}








