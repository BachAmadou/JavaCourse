package module_2_Java;

public class MethodOverloading {
	
	// LESSON 1

	public static void main(String[] args) {
		add(20, 30.34);
		add(10.234, 46);
		MethodOverloading m1 = new MethodOverloading();
		m1.add(23, 13, 24.38);

	}
	
	static void add(int a, double b) {
		double sum = a + b;
		System.out.println(sum);
		
	}
	
	static void add(double a, int b) {
		double sum = a + b;
		System.out.println(sum);
	}
	
	
	static void add(int a, int b) {
		double sum = a + b;
		System.out.println(sum);
	}
	
	void add(int a, int b, double c) {
		double sum = a + b + c;
		System.out.println(sum);
	}
}
