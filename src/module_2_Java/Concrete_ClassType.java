package module_2_Java;

abstract class Gmail_auth{
	abstract void login(); // abstract method
	abstract void logout(); // abstract method
}

public class Concrete_ClassType extends Gmail_auth{

	public static void main(String[] args) {
		// TODO Auto-generated method stub		

	}

	@Override
	void login() {
		System.out.println("Real logic");
		
	}

	@Override
	void logout() {
		System.out.println("Real logic");
		
	}

}
