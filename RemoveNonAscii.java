package String;

public class RemoveNonAscii {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String str="Hello W0rld! 1234";
		String result=str.replaceAll("[\\ *00-\\*7F]","");
		System.out.println("Original string:"+str);
		System.out.println("After removing non ascii:"+result);

	}

}
