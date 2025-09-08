package module_2_Java;

abstract class linkedin_auth {
	abstract void login();
	abstract void registration();
	static void logout() {
		System.out.println("Exposing the logic");
	}
	static void reset_password() {
		System.out.println("Exposing the logic");
	}
}

abstract class facebook_auth extends linkedin_auth {
	abstract void login_mobile();
	abstract void registration_otp();
}



public class Concrete_ClassType3 extends facebook_auth {

	static void method1() {
		
	}
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	void login_mobile() {
		// TODO Auto-generated method stub
		
	}

	@Override
	void registration_otp() {
		// TODO Auto-generated method stub
		
	}

	@Override
	void login() {
		// TODO Auto-generated method stub
		
	}

	@Override
	void registration() {
		// TODO Auto-generated method stub
		
	}

}












































