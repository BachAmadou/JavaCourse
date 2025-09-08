package module_1_Java;

public class StaticMethods {
	
	// LESSON 3

	public static void main(String[] args) {
		// Calling the below static methods in the main method, by their names.
		// they can be called by the order we want, and call all of them or the ones we want 
		add();
		sub();
		mul();
		div();
		mod();		
	}
	
	static void add() {
		int a = 20;
		int b = 40;
		int c = a + b;
		System.out.println(c);
	}
	
	static void sub() {
		int a1 = 20;
		int b1 = 40;
		int c1 = a1 - b1;
		System.out.println(c1);
	}
	
	static void mul() {
		int a2 = 20;
		int b2 = 40;
		int c2 = a2 * b2;
		System.out.println(c2);
	}
	
	static void div() {
		int a3 = 20;
		int b3 = 40;
		int c3 = a3 / b3;
		System.out.println(c3);
	}
	
	static void mod() {
		int a4 = 20;
		int b4 = 40;
		int c4 = a4 % b4;
		System.out.println(c4);
	}

}
