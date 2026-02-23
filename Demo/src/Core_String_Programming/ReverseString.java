package Core_String_Programming;

import java.util.Scanner;

public class ReverseString {
	
	public static String  reverse(String s) {
		String s1 = "";
		for(int i=s.length()-1;i>=0;i--) {
			char c = s.charAt(i);
			s1 = s1+c;
		}
		return s1;
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter string");
		String st = s.next();
		String str = reverse(st);
		System.out.println("reverse string is"+str);
	}

}
