package module_11_Interview_Coding;

public class FindCommonNumbersInArrays {

	public static void main(String[] args) {
	
		int []rollno1 = new int[4];
		rollno1[0] = 25;
		rollno1[1] = 85;
		rollno1[2] = 57;
		rollno1[3] = 37;
		
		int []rollno2 = new int[4];
		rollno2[0] = 25;
		rollno2[1] = 29;
		rollno2[2] = 37;
		rollno2[3] = 29;
		
		for(int i = 0; i < rollno1.length; i++) {
			
			for(int j = 0; j < rollno2.length; j++) {
				
				if(rollno1[i] == rollno2[i]) {
					System.out.println("The common value is: " + rollno1[i]);
				}
			}
		}
	}
}
