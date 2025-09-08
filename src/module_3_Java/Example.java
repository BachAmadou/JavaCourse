package module_3_Java;

class Encap {
	private String name = "Bach";
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
}

public class Example {

	public static void main(String[] args) {
		Encap ex = new Encap();
		ex.setName("Meth");
		System.out.println(ex.getName());
		
		
		int a = 10;
		long aValue = a;
		System.out.println(aValue);
		
		long aValue2 = (long)a;
		System.out.println(aValue2);
		
		double wt = 4.12;
		int wtValue = (int)wt;
		System.out.println(wtValue);
		
		int [] num = {1, 5, 2};
		System.out.println(num[4]);
	}
}

