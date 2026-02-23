package Combination_program_Core;

import java.util.Scanner;

public class RemoveDupulicate_Sort {
	
	public static char[] toCharArray(String s) {
		char [] c= new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] dupli(String s) {
		char [] c= toCharArray(s);
		
		char v = ' ';
		for(int i=0;i<=c.length-1;i++) {
			if(c[i]!=v) {
				for(int j=i+1;j<=c.length-1;j++) {
					if(c[i]==c[j] && c[j]!=v) {
						c[j]=v;
					}
				}
			}
		}
		return c;
	}
	
	public static String toString(char [] c) {
		String s="";
		for(int i=0;i<=c.length-1;i++) {
			if(c[i]!=' ') {
				s=s+c[i];
			}
		}
		return s;
	}
	
	public static char[] sort(char [] c) {
		for(int i=0;i<=c.length-1;i++) {
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]>c[j]) {
					char temp = c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
		}
		
		return c;
		
	}
	
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the String");
		String str = s.next();
		char [] c = toCharArray(str);
		char [] c1 = dupli(str);
		String s1 = toString(c1);
		System.out.println("after remove dupli  "+s1);
		
		char [] c2 = toCharArray(s1);
		char [] c3 = sort(c2);
		String s2 = toString(c3);
		System.out.println("after sorting   "+s2);
	}

}
