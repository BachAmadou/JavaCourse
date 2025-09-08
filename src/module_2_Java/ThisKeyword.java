package module_2_Java;

public class ThisKeyword {
	
	int studentId; // global variable
	double salary; // global variable
	String name; // global variable

	void studentDetails(int studentId, double salary, String name ) { // local variable
		
		this.studentId = studentId;
		this.salary = salary;
		this.name = name;
	}
	
	public static void main(String[] args) {
		
		ThisKeyword thisKey = new ThisKeyword();
		thisKey.studentDetails(01, 5.1, "Bach");
		
		System.out.println(thisKey.studentId);
		System.out.println(thisKey.salary);
		System.out.println(thisKey.name);
	}
}
