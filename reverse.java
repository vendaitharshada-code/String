package String;

public class reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String original="Hello World";
		String reversed=" ";
		char c;
		for(int i=original.length()-1;i>=0;i--) {
			c=original.charAt(i);
			reversed+=c;
		}
		System.out.println(reversed);

	}

}
