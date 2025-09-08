package module_3_Java;

import java.util.HashMap;
import java.util.Map;

public class MapProgram {

	public static void main(String[] args) {
	
		Map<Integer, String> m1 = new HashMap<Integer, String>();
		m1.put(001, "Java");
		m1.put(002, "Python");
		m1.put(003, "Ruby");
		m1.put(004, "PHP");
		m1.put(005, "JavaScript");
		System.out.println(m1);
		
		Map<Integer, String> m2 = new HashMap<Integer, String>();
		m2.put(1001, "Selenium");
		System.out.println(m2);
		
		m2.putAll(m1);
		System.out.println(m2);
		
		boolean b1 = m1.equals(m2);
		System.out.println(b1);
		
		m1.putIfAbsent(1002, "Testing"); // this checks if the key
		
		System.out.println(m1.containsKey(1003));
		System.out.println(m1.containsValue("Testing"));
		m2.remove(004);
		
		System.out.println(m2);
		
	}
}
