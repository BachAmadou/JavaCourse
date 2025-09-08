package module_2_Java;

abstract class Google_auth3 { // abstract class
	
	abstract void login(); // abstract method
	abstract void logout(); // abstract method
	static void two_way_auth() {
		System.out.println("Exposing logic");
	}
	
	void resetPassword() {
		System.out.println("Exposing logic");
	}
}


public class Concrete_TypeClass2 extends Google_auth3 {

	public static void main(String[] args) {
		

	}
	
	void login() {
		System.out.println("Exposing logic");
	}
	void logout() {
		System.out.println("Exposing logic");
	}

}





































