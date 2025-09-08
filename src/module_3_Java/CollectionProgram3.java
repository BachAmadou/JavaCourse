package module_3_Java;

import java.util.ArrayList;

public class CollectionProgram3 {

	public static void main(String[] args) {

		ArrayList<Integer> a1 = new ArrayList<Integer>();

		a1.add(20); // in "add" the parameter is an object
		a1.add(12);
		a1.add(57);
		a1.add(45);
		//a1.add(1, 42); // this means add 42 at the index 1, and the previous value is move to index 2
		System.out.println(a1);
		

		ArrayList<Character> a2 = new ArrayList<Character>();

		a2.add('A'); // in "add" the parameter is an object
		a2.add('S');
		a2.add('J');
		a2.add('M');
		a2.add('P');
		a2.add('T');
		System.out.println(a2);
		
		a2.remove(0);
		a2.remove('J');
		System.out.println(a2);
	}

}


































