package Core_String_Programming;

import java.util.Arrays;
import java.util.Scanner;

public class StringToCharArray {
	
	public static char[] charArray(String sa) {
		
		char [] c = new char[sa.length()];
		for(int i=0;i<=sa.length()-1;i++) {
			c[i]=sa.charAt(i);
		}
		return c;
	}
	
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String str =s.next();
		char c[] =charArray(str);
		System.out.println(Arrays.toString(c));
	}

}
