package module_practice;

// WAP on super calling statement using parameterized super calling statement

class JavaClass{
	JavaClass(String language){
		System.out.println("Good programming language");
	}
}

public class Assignment_19 extends JavaClass {
	
	Assignment_19() {
		super("Java");
		System.out.println("Learn it");
	}

	public static void main(String[] args) {
		
		new Assignment_19();
	}
}
