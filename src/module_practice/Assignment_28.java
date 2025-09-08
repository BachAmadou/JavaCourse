package module_practice;

//  WAP to access non-static method of different class

class AnotherClass{
	
	void NoStatic() {
		System.out.println("Calling this method in the main method");
	}
}

public class Assignment_28 {

	public static void main(String[] args) {
 
		AnotherClass getCalled = new AnotherClass();
		getCalled.NoStatic();
	}
}
