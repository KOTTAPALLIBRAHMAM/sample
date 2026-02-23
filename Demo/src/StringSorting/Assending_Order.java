package StringSorting;

import java.util.Scanner;

public class Assending_Order {
	
	public static char[] toCharArray(String s) {
		char [] c  = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	
	public static char[] assend(char [] c) {
		for(int i=0;i<=c.length-1;i++) {
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]>c[j]) {
					char temp=c[i];//c[i]=(char)(c[i]+c[j]);
					c[i]=c[j];//c[j]=(char)(c[i]-c[j]);
					c[j]=temp;//c[i]=(char)(c[i]-c[j]);
				}
			}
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
		System.out.println("enter str");
		String sr = s.next();
		char [] c = toCharArray(sr);
		char[] c1=assend(c);
		String s1 = toString(c1);
		System.out.println(s1);
	}

}
