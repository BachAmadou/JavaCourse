package module_2_Java;

abstract class Google_auth {
	abstract void login(); // abstract method
	abstract void logout(); // abstract method
}
public class Abstract_Google_Auth  extends Google_auth{

	public static void main(String[] args) {		
		Abstract_Google_Auth ans = new Abstract_Google_Auth();
		
		ans.login();
		ans.logout();
	}
	@Override
	void login() {
		System.out.println("login");	
	}
	@Override
	void logout() {
		System.out.println("logout");	
	}
  }