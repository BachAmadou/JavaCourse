package module_2_Java;

// Note: the object created is the non parameterized, so it will invoke the non parameterized
// constructor, which will also invoke parameterized constructor because of "this" calling statement

public class ThisCallingStatement {
	
	ThisCallingStatement(){
		this(10);
		System.out.println("1");
	}
	
	ThisCallingStatement(int a){
		System.out.println("2");
	}

	public static void main(String[] args) {
		
		new ThisCallingStatement();

	}

}















