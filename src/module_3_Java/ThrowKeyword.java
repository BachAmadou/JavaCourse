package module_3_Java;

public class ThrowKeyword {

	public static void main(String[] args) throws NullPointerException, StringIndexOutOfBoundsException
	{
		
//		throw new NullPointerException("String is empty");
		
		// how to accommodate exceptions
		if(1 == 1) {
			throw new NullPointerException("Empty string");
		} else {
			throw new StringIndexOutOfBoundsException("Out of bound");
		}

	}

}


































