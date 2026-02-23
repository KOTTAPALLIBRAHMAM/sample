package Core_String_Programming;

import java.util.Scanner;

public class PrintConsonent {
	
	public static boolean isVowel(char c) {
		return c=='a'||c=='e'||c=='i'||c=='o'||c=='u';
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter string");
		String sd = s.next();
		for(int i=0;i<=sd.length()-1;i++) {
			char c = sd.charAt(i);
			if(!isVowel(c)) {
				System.out.println(c);
			}
		}
	}

}
