package module_2_Java;


class ParentClass{
	
	void login() { // this method is overridden by the method in the child class
		System.out.println("Login with mobile num");
	}
}

public class MethodOverriding extends ParentClass{
	
	void login() {
		super.login(); // super keyword, to call the parent method, to avoid the override
		System.out.println("login with email");
		
	}

	public static void main(String[] args) {

		MethodOverriding m1 = new MethodOverriding();
		m1.login();

	}

}
