package module_practice;

// WAP on super calling statement using non-parameterized super calling statement

class SeleniumTesting {
	SeleniumTesting() {
		System.out.println("Testing");
	}
}

public class Assignment_18 extends SeleniumTesting {
	
	Assignment_18() {
		super();
		System.out.println("this is calling the parent class constructor");
	}
	
	public static void main(String[] args) {
		new Assignment_18();
	}
}
