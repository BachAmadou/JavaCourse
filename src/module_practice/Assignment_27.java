package module_practice;
// WAP with combination of 4 non static parameterized methods and try calling all of them
public class Assignment_27 {
	void method1(int num) {
		System.out.println("this the method 1 calling");
	}
	void method2( String name) {
		System.out.println("this the method 2 calling");
	}
	void method3( double weigh) {
		System.out.println("this the method 3 calling");
	}
	void method4( float num2) {
		System.out.println("this the method 4 calling");
	}

	public static void main(String[] args) {
		Assignment_27 methodCalling = new Assignment_27();
		methodCalling.method1(15);
		methodCalling.method2("Coding");
		methodCalling.method3(25.45);
		methodCalling.method4(23.98f);
	}
}
