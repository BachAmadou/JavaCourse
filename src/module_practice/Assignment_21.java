package module_practice;

// WAP on method overriding 

class MethodOverriding {
	
	void logout() {
		System.out.println("logout first");
	}
}

public class Assignment_21 extends MethodOverriding {
	
	void logout() {
		System.out.println("logout second");
	}
	
	public static void main(String[] args) {
		 
		Assignment_21 output = new Assignment_21();
		output.logout();
	}
}
