package String;

import java.util.Scanner;

public class StringDelimiter {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String text=sc.next();
		System.out.print("Enter the delimiter:");
		String delimiter=sc.next();
		if(text.contains(delimiter)) {
			String[]parts=text.split(delimiter);
			System.out.println("String split into parts:");
			for(String p:parts) {
				System.out.println(p);
			}}
			else {
				System.out.println("Delimiter not found in the string");
			}
		}
		

	}


