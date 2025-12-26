package String;

import java.util.Scanner;

public class SplitString {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String str=sc.nextLine();
		String[]parts=str.split(" ");
		System.out.println("After splitting the string is:");
		for(String word:parts) {
			System.out.println(word);
		}

	}

}
