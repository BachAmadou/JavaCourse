package module_2_Java;

// Multi level Inheritance

class University {
	
	University(){
		System.out.println("Higher education");
	}
}

class Education2 extends University {
	
	Education2(String a) {
		System.out.println("Education is important");
	}
}

public class Inheritance2 extends Education2 {
	
	Inheritance2() {
		super("Bach");
		System.out.println("What do you think about selenium?");
	}
	
	public static void main(String[] args) {
		new Inheritance2();
	}
}
