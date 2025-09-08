package module_3_Java;


class SensitiveClass {
	private String emailId = "bach@email.com";
	
	public String getemailId() {
		return emailId;
	}
	
	public void setEmailId(String emailID) {
		this.emailId = emailId;
	}
}

public class Encapsulation {
	
	public static void main(String[] args) {
		
		SensitiveClass s1 = new SensitiveClass();
		s1.setEmailId("no@email.com");
		System.out.println(s1);
	}

}
