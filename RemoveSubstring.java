package String;

import java.util.Scanner;

public class RemoveSubstring {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter the main string:");
		String mainstring=sc.nextLine();
		System.out.println("Enter the substring to remove:");
		String substring=sc.nextLine();
		String result=mainstring.replace(substring,"");
		System.out.println("String after removing occurence:"+result);

	}

}
