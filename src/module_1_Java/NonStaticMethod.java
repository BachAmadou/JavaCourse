package module_1_Java;

public class NonStaticMethod {
	
	// LESSON 9

	public static void main(String[] args) {
		
		// We access non static method by creating an object
		// Syntax:
		// ClassName variable = new ClassName();
		// variable.nonstaticmethod();
		
		CallMethods a1 = new CallMethods();
		a1.login();
		a1.logout();
	}
	
	public static class CallMethods {
		
		void login() {
			System.out.println("Login to amazon");	
		}
		
		void logout() {
			System.out.println("Logout form amazon");
		}
	}

}
