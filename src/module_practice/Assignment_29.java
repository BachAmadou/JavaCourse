package module_practice;
// WAP to implement math class(add, sub, multi, min)
class MathOperations{
	void add(int a, int b) {
		System.out.println("add:" + (a + b));
	}
	void sub(int a, int b) {
		System.out.println("sub:" + (a - b));
	}
	void mul(int a, int b) {
		System.out.println("add:" + (a * b));
	}
	void min(int a, int b) {
		if(a > b)
		System.out.println("min:" + (b));
	}
}
public class Assignment_29 {
	public static void main(String[] args) {
		MathOperations op = new MathOperations();
		op.add(4, 2);
		op.sub(5, 3);
		op.mul(5, 4);
		op.min(7, 1);
	}
}
