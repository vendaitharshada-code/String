package String;

import java.util.Scanner;

public class ReplaceCharacter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String str=sc.nextLine();
		System.out.println("Enter old  character to replace:");
		char oldchar=sc.next().charAt(0);
		System.out.println("Enter new character to replace:");
		char newchar=sc.next().charAt(0);
		String result=str.replace(oldchar,newchar);
		System.out.println("String after removing character:"+result);


	}

}
