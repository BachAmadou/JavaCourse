package module_3_Java;

import java.security.KeyStore.Entry;
import java.util.HashMap;
import java.util.Map;

public class MapProgram2 {

	public static void main(String[] args) {
		
		Map<Integer, String> m1 = new HashMap<Integer, String>();
		m1.put(001, "Java");
		m1.put(002, "Python");
		m1.put(003, "Ruby");
		m1.put(004, "PHP");
		m1.put(005, "JavaScript");
		System.out.println(m1);
		
		m1.replace(005, "Testing");
		System.out.println(m1);
		
		System.out.println(m1.get(002));
		
		for (Integer i1 : m1.keySet()) {
			System.out.println(i1);
		}
		
		for (String s2 : m1.values()) {
			System.out.println(s2);
		}
		
		for(Entry<Integer,String> e2 : m1.entrySet()) {
			System.out.println(e2);
		}

	}

}
