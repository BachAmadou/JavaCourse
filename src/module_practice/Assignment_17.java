package module_practice;

// WAP on Hierarchical Level Inheritance

class ChildClass1 extends Assignment_17  {
	ChildClass1 () {
		System.out.println("this is child class 1");
	}
}

class ChildClass2 extends Assignment_17  {
	ChildClass2 () {
		System.out.println("this is child class 2");
	}
}

public class Assignment_17 {

	public static void main(String[] args) {
		new ChildClass1();
		new ChildClass2();
	}
}
