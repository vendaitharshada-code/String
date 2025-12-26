package String;

import java.util.Scanner;

public class SortWithoutApi {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a string:");
		String str=sc.next();
		char[]arr=new char[str.length()];
		for(int i=0;i<str.length();i++) {
			arr[i]=str.charAt(i);
		}
		for(int i=0;i<arr.length-1;i++) {
			for(int j=0;j<arr.length-1-j;j++) {
				if(arr[j]>arr[j+1]) {
					char temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
		}
		System.out.println("Sorted string:");
		for(char c:arr) {
			System.out.println(c);
		}

	}

}
