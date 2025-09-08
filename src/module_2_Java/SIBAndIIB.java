package module_2_Java;

public class SIBAndIIB {

	// SIB acts as a precondition is always runs first before IIB or the main method
	static { //SIB, need this to connect to the server, or a database
		System.out.println("This is SIB");
	}
	
	public static void main(String[] args) {
		
		System.out.println("This is the Main Method");

	}
	
	// IIB
	{ 
		System.out.println("This is IIB");
	}

}
