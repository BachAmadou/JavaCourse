package module_practice;

// WAP on Super Keyword

class SuperKeyword{
	
	void login() { // this method is overridden by the method in the child class
		System.out.println("Login with mobile num");
	}
}

public class Assignment_22 extends SuperKeyword {
	
	void login() {
		super.login(); // super keyword, to call the parent method, to avoid the override
		System.out.println("login with email");
		
	}
	public static void main(String[] args) {
		
		Assignment_22 result = new Assignment_22();
		result.login();
		result.login();
	}
}
