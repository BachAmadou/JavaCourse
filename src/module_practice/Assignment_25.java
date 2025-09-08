package module_practice;

// WAP to call 3 non static methods in the main method

class Auth_login {
	
	void GoogleLogin() {
		System.out.println("login 1");
	}
	void FacebookLogin() {
		System.out.println("login 2");
	}
	void OutlookLogin() {
		System.out.println("login 3");
	}
}

public class Assignment_25 {

	public static void main(String[] args) {	
		Auth_login logs = new Auth_login();
		logs.GoogleLogin();
		logs.FacebookLogin();
		logs.OutlookLogin();
	}
}
