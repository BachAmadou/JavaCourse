package module_practice;
// WAP with combination of static and non static methods and try calling both of them

public class Assignment_26 {
	
	static void staticMethod() {
		System.out.println("this is the class 1");
	}
	
	void nonStaticMethod() {
		System.out.println("this is the class 2");
	}

	public static void main(String[] args) {
		
		staticMethod();
		
		Assignment_26 classes = new Assignment_26();
		classes.nonStaticMethod();	
	}
}
