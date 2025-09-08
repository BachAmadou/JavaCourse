package module_1_Java;

public class Constructor {
	
	// LESSON 11

	public static void main(String[] args) {
		
		//Constructor c1 = new Constructor(123456789); // Method 1 : creating an object
		//Constructor c2 = new Constructor("bach@gmail.com");
		
		new Constructor(123456789); // Method 2 : creating an object
		new Constructor("bach@gmail.com");
	}
	
	// this is the constructor
	Constructor(long mobilno) {
		System.out.println("Login using mobile no");
	}
	
	Constructor(String emailid) {
		System.out.println("Login using email");
	}

}
