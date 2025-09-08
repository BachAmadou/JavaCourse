package module_practice;

// WAP to establish primitive type casting

public class Assignment_37 {

	public static void main(String[] args) {
		// Widening (Implicit Casting)
        int intVal = 100;
        double doubleVal = intVal; // Automatically converts int to double
        System.out.println("Widening: " + doubleVal);
        
        // Narrowing (Explicit Casting)
        double largeVal = 99.99;
        int smallVal = (int) largeVal; // Manually casts double to int
        System.out.println("Narrowing: " + smallVal);
        
        // Another example with float and byte
        float floatVal = 10.5f;
        byte byteVal = (byte) floatVal; // Explicit casting
        System.out.println("Byte Value: " + byteVal);
	}
}
