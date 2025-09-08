package module_practice;

// Call Non-static method inside main method

class NonStaticClass {
	void NonStatic() {
		System.out.println("this the non static method");
	}
}

public class Assignment_23 {

	public static void main(String[] args) {
		
		NonStaticClass res = new NonStaticClass();
		res.NonStatic();
	}
}
