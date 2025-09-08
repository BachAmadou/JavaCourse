package module_practice;
import java.util.Random;
//  WAP to implement math class(max, abs, random, PI)
class OtherMathOperations {
	void max(int a, int b) {
		System.out.println("Max: " + Math.max(a, b));
	}
	void abs(int a) {
		System.out.println("Abs: " + Math.abs(a));
	}
	void random() {
		Random rand = new Random();
		System.out.println("Random: " + rand.nextInt(5));
	}
	void pi() {
		System.out.println("PI: " + Math.PI);
	}
}
public class Assignment_30 {
	public static void main(String[] args) {
		OtherMathOperations ops = new OtherMathOperations();
		ops.max(7, 5);
		ops.abs(5);
		ops.random();
		ops.pi();
	}
}
