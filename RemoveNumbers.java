package String;

import java.util.Scanner;

public class RemoveNumbers {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.print("Enter string:");
		String s=sc.nextLine();
		String result=s.replaceAll("[0-9]"," ");
		System.out.println("After removing numbers:"+result);

	}

}
