package module_practice;

// WAP on Multi Level Inheritance

class GrandParentClass {
	GrandParentClass() {
		System.out.println("this is the grand parent");
	}
}
class ParentClass extends GrandParentClass {
	ParentClass(String name) {
		System.out.println("this is the parent");
	}
}
public class Assignment_16 extends ParentClass {

	Assignment_16() {
		super("Bach");
		System.out.println("Get the name");
	}
	public static void main(String[] args) {
		new Assignment_16();
	}
}
