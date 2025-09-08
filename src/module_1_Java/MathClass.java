package module_1_Java;

public class MathClass {
	
	// LESSON 9

	public static void main(String[] args) {
		
		System.out.println(Math.addExact(34, 46));
		System.out.println(Math.subtractExact(50, 39));
		System.out.println(Math.multiplyExact(20, 39));
		System.out.println(Math.min(20, 39));
		System.out.println(Math.max(20, 42));
		System.out.println(Math.abs(45)); // return positive number all the time
		System.out.println(Math.random());// return double numbers from 0 - 1
		double pi_value = Math.PI; // PI is a global variable
		System.out.println(pi_value);
	}

}
