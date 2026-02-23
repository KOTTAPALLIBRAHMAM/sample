package Multi_Word_Stirngs;

import java.util.Scanner;

public class Smallest_String_In_to_Given_String {
	
	public static String small(String s) {
		String str[]  = s.split(" ");
		String sl = str[0];
		for(int i=1;i<=str.length-1;i++) {
			if(str[i].length()<sl.length()) {
				sl=str[i];
			}
		}
		return sl;
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter String");
		String s1 = s.nextLine();
		String s2 = small(s1);
		System.out.println(s2);
	}

}
