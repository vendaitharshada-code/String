package String;

import java.util.Scanner;

public class RemoveCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String str=sc.nextLine();
		System.out.println("Enter character to remove:");
		char ch=sc.next().charAt(0);
		String result=str.replace(String.valueOf(ch), " ");
		System.out.println("String after removing character"+result);

	}

}
