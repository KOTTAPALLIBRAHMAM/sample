package Advance_Programes;

import java.security.DomainCombiner;

public class AnagramString {
	
	public static char[] tochar(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	
	public static char[] sort(String s) {
		char [] c = tochar(s);
		for(int i=0;i<=c.length-1;i++) {
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]>c[j]) {
					char temp=c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
		}
		return c;
	}
	
	public static String tostring(char [] c) {
		String s = "";
		for(int i=0;i<=c.length-1;i++) {
			s=s+c[i];
		}
		return s;
	}
	
	public static boolean equal(String s1,String s2) {
		if(s1.length()!=s2.length()) {
			return false;
		}
		else {
			for(int i=0;i<=s1.length()-1;i++) {
				if(s1.charAt(i)!=s2.charAt(i)) {
					return false;
				}
				else {
					return true;
				}
			}
		}
		return true;
	}
	
	
	public static boolean anagram(String s1,String s2) {
		char [] c = tochar(s1);
		char [] cs = sort(s1);
		String css = tostring(cs);
		
		char[] c1 = tochar(s2);
		char [] c1s = sort(s2);
		String c1ss = tostring(c1s);
		
		if(css.length()==c1ss.length()) {
			if(equal(css,c1ss)) {
				return true;
			}
			else {
				return false;
			}
		}
		else {
			return false;
		}
		
		
	}
	
	public static void main(String[] args) {
		String s = "god";
		String s1 = "dog";
		if(anagram(s,s1)) {
			System.out.println("anagram");
		}
		else {
			System.out.println("not anagram");
		}
			
	}
		
		
		
		
		
	

}
