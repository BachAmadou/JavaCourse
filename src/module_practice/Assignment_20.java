package module_practice;

// WAP on "this" calling statement

public class Assignment_20 {
	
	Assignment_20() {
		this(20);
		System.out.println("num 1");
	}
	
	Assignment_20(int num) {
		System.out.println("num 2");
	}

	public static void main(String[] args) {
		
		new Assignment_20();
	}
}
