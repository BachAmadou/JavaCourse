package module_3_Java;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionProgram2 {

	public static void main(String[] args) {
		
		ArrayList<Integer> a1 = new ArrayList<Integer>();

		a1.add(20); // in "add" the parameter is an object
		a1.add(12);
		a1.add(57);
		a1.add(6);
		a1.add(45);
		a1.add(1, 42); // this means add 42 at the index 1, and the previous value is move to index 2
		
		boolean b1 = a1.isEmpty();
		System.out.println(b1);
		
		a1.clear();
		System.out.println(a1);
		
		
		ArrayList<Integer> a2 = new ArrayList<Integer>();
		a2.add(20);
		a2.add(57);
		a2.add(12);
		a2.add(64);
		a2.add(26);
		a2.addAll(0, a2);
		a2.addAll(a2); // in "addAll" the parameter is a collection
		System.out.println(a2);
		
		boolean b2 = a2.contains(100);
		System.out.println(b2);
		boolean b3 = a2.containsAll(a1);
		System.out.println(b3);

	}

}














































