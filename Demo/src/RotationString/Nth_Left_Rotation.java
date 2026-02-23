package RotationString;

import java.util.Scanner;

public class Nth_Left_Rotation {
	
	public static char[] toChar(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] nleft(String s,int n) {
		char c [] = toChar(s);
		while(n>0) {
			char temp=c[0];
			for(int i=0;i<=c.length-2;i++) {
				c[i]=c[i+1];
			}
			c[c.length-1]=temp;
			n--;
		}
		return c;
		
	}
	
	public static String toString(char[] c) {
		String s="";
		for(int i=0;i<=c.length-1;i++) {
			s=s+c[i];
		}
		return s;
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String s1 = "brahmam";
		System.out.println("enter n");
		int n =s.nextInt();
		char [] c=nleft(s1,n);
		String s2 = toString(c);
		System.out.println(s2);
	}

}
