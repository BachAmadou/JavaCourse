package module_2_Java;

public class TypeCasting {

	public static void main(String[] args) {
		
		// Convert int into long
		int a = 100;
		long converted_value = a; // widening, implicit syntax
		System.out.println(converted_value);
		
		long converted_value2 = (long)a; // explicit syntax
		System.out.println(converted_value2);
		
		// Convert byte into double
		byte b = 45;
		double converted_value3 = b; // widening
		System.out.println(converted_value3);
		
		// Convert double into int
		double wt = 57.6;
		int converted_wt = (int)wt; // this is narrowing and must be explicit
		System.out.println(converted_wt);
		
		// Convert int into byte
		int num = 51;
		byte converted_num = (byte)num;
		System.out.println(converted_num);
	}

}
