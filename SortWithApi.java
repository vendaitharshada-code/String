package String;

import java.util.Arrays;
import java.util.Scanner;

public class SortWithApi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String str=sc.next();
		char[]arr=str.toCharArray();
		Arrays.sort(arr);
		String sortedString=new String(arr);
		System.out.println("Sorted string:"+sortedString);

	}

}
