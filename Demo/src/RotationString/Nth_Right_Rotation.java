package RotationString;

import java.util.Scanner;

public class Nth_Right_Rotation {
	
	
	
	
		
		public static char[] toChararray(String s) {
			char c[] = new char[s.length()];
			for(int i=0;i<=s.length()-1;i++) {
				c[i]=s.charAt(i);
			}
			return c;
		}
		
		public static char[] right(String s,int n) {
			char [] c=toChararray(s);
			while(n>0) {
				char temp=c[c.length-1];
				for(int i=c.length-1;i>=1;i--) {
					c[i]=c[i-1];
				}
				c[0]=temp;
				n--;
			}
			return c;
		}
		
		public static String tostring(char []c) {
			String s = "";
			for(int i=0;i<=c.length-1;i++) {
				s=s+c[i];
			}
			return s;
		}
		
		public static void main(String[] args) {
			Scanner s = new Scanner(System.in);
			System.out.println("enter string");
			String s1 = s.next();
			System.out.println("enter num");
			int num = s.nextInt();
			char [] c=right(s1,num);
			String s2=tostring(c);
			System.out.println(s2);
			
		}
		

	}



