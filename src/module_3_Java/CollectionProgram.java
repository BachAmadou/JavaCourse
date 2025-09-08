package module_3_Java;

import java.util.ArrayList;
import java.util.Collections;

public class CollectionProgram {

	public static void main(String[] args) {
		
		ArrayList a1 = new ArrayList();
		ArrayList a2 = new ArrayList();

		a1.add(20);
		a1.add("Bach");
		a1.add(true);
		a1.add('M');
		a1.add(1234567890l);
		System.out.println(a1);
		
		a2.add(20);
		a2.add(57);
		a2.add(12);
		a2.add(64);
		a2.add(10l);
		Collections.sort(a2);
		System.out.println(a2);
		
	}
}
