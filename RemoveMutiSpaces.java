package String;

import java.util.Scanner;

public class RemoveMutiSpaces {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String str=sc.nextLine();
		String result=str.replaceAll("\\s+"," ");
		System.out.println("original string:"+str);
		System.out.println("After removing extra spaces:"+result);

	}

}
