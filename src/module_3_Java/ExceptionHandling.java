package module_3_Java;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ExceptionHandling {

	public static void main(String[] args) {
		
		Scanner s1 = new Scanner(System.in);
		
		try {
			
			System.out.println("Enter the size of your array");
			int array1[] = new int[s1.nextInt()];
			
		} catch(InputMismatchException c1) {
			System.out.println("Handle the exception 1");
			
		} catch(NegativeArraySizeException c2) {
			System.out.println("Handle the exception 2");
		} finally {
			System.out.println("This will always execute wheather try or catch execute or not ");
		}

	}

}

























