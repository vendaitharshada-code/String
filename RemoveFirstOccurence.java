package String;

import java.util.Scanner;

public class RemoveFirstOccurence {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter string:");
		String s=sc.nextLine();
		System.out.println("Enter charecter to replace:");
		char oldChar=sc.nextLine().charAt(0);
		System.out.println("Enter new character:");
		char newChar=sc.nextLine().charAt(0);
		String result=s.replaceFirst(String.valueOf(oldChar), String.valueOf(newChar));
		System.out.println("After replace:"+result);

	}

}
