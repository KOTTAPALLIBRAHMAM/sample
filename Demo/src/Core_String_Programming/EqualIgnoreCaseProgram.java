package Core_String_Programming;

import java.util.Scanner;

public class EqualIgnoreCaseProgram {
	
	public static String toLower(String s) {
		String s1="";
		for(int i=0;i<=s.length()-1;i++) {
			char c = s.charAt(i);
			if(c>='A' && c<='Z') {
				c=(char)(c+32);
			}
			s1 = s1+c;
		}
		return s1;
	}
	
	public static boolean equalIgnore(String s1,String s2) {
		s1=toLower(s1);
		s2=toLower(s2);
		for(int i=0;i<=s1.length()-1;i++) {
			char c1 = s1.charAt(i);
			char c2 = s2.charAt(i);
			if(c1==c2) {
				return true;
			}
			else {
				return false;
			}
		}
		return false;
	}
	
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter string");
		String s1 =s.next();
		System.out.println("enter string");
		String s2 = s.next();
		
		if(equalIgnore(s1,s2)) {
			System.out.println("equal");
		}
	}

}
