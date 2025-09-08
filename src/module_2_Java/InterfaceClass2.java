package module_2_Java;

// Relationship between 2 interfaces and 1 class

interface Three {
	
	void add(); //abstract method
	void subtract(); //abstract method
}

interface Two extends Three {
	
	void mul(); //abstract method
	void div(); //abstract method
}


public class InterfaceClass2 implements Two {
	
	static void mod() {
		System.out.println("Concrete Methods");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub

	}

	@Override
	public void add() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void subtract() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void mul() {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void div() {
		// TODO Auto-generated method stub
		
	}

		
	}

