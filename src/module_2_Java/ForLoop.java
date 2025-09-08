package module_2_Java;

public class ForLoop {
	
	// LESSON 2

	public static void main(String[] args) {
		
		for (int i = 0; i < 3; i++) {
			System.out.println("Automation");
		}
		
		for (int i = 0; i < 5; i++) {
			System.out.println(i);
		}
		
		for (int i = 0; i < 3; i--) { // infinite loop
			System.out.println(i);	
		}
		
		for (int i = 3; i > 1; i++) { // infinite loop
			System.out.println(i);	
		}
		
		for (int i = -1; i > 1; i++) { // false condition, program will not run
			System.out.println(i);	
		}
		
	}
}
