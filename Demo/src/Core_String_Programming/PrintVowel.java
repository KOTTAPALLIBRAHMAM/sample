package Core_String_Programming;

import java.util.Scanner;

public class PrintVowel {
	
	public static boolean isVowel(char ch) {
		
		return ch=='a'||ch=='e'||ch=='i'||ch=='o'||ch=='u'||ch=='A'||ch=='E'||ch=='I'||ch=='O'||ch=='U';
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the string");
		String str =s.next();
		for(int i=0;i<=str.length()-1;i++) {
			char c = str.charAt(i);
			if(isVowel(c)) {
				System.out.println(c);
			}
		}
	}

}
