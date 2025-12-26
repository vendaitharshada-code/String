package String;

public class Split {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String sentence="How can we split a string in java";
		String[]words=sentence.split(" ");
		System.out.println("Original sentence:"+sentence);
		System.out.println("Words in the sentence:");
		for(String word:words) {
			System.out.println(word);
		}

	}

}
