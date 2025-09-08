package module_practice;

// WAp on this keyword

public class Assignment_32 {
	
	int custId;
	double balance;
	String custName;
	
	void customerDetails(int custId, double balance, String custName) {
		
		this.custId = custId;
		this.balance = balance;
		this.custName = custName;
	}

	public static void main(String[] args) {
		
		Assignment_32 details = new Assignment_32();
		details.customerDetails(0001, 521.45, "Bach");
		System.out.println(details.custId);
		System.out.println(details.balance);
		System.out.println(details.custName);
	}
}
