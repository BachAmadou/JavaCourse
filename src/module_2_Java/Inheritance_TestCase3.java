package module_2_Java;

// Note: the object of the child class will invoke the child class constructor(Inheritance_TestCase3)
// and the super() will invoke the parent class constructor(education)
// then the parent class input will show first then the child class later

class Education {
	
	Education(String a) {
		System.out.println("Education is important");
	}
}

public class Inheritance_TestCase3 extends Education {

	Inheritance_TestCase3() {
		super("Bach");
		System.out.println("What do you think about selenium?");		
	}

	public static void main(String[] args) {
		new Inheritance_TestCase3();
	}
}


























