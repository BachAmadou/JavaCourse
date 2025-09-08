package module_1_Java;

public class FinalVariable {
	
	// LESSON 10
	
	final static double pivalue = Math.PI;

	public static void main(String[] args) {
		
		area_of_circle();
		int a = 400;

	}
	
	static void area_of_circle() {
		int r = 10;
		r = 1; // reassign r to 1.
		double area = pivalue * r * r;
		System.out.println(area);
	}

}
