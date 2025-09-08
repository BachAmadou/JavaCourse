package module_3_Java;

public class ReplaceMethod {

	public static void main(String[] args) {

		String word = "testing";
		String answer = word.replace("t", "T");
		System.out.println(answer);
		
		String sentence = "manual testing";
		String newWord = sentence.replace("manula", "automation");
		System.out.println(newWord);

	}

}
