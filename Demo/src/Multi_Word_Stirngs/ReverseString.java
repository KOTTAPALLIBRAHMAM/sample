package Multi_Word_Stirngs;

import java.util.Scanner;

public class ReverseString {
	
	public static String reverse(String s) {
		String s1 = "";
		for(int i=s.length()-1;i>=0;i--) {
			s1=s1+s.charAt(i);
		}
		return s1;
	}
	
	public static String  reverseEachWord(String st) {
		String [] str = st.split(" ");
		String reverseString ="";
		for(int i=0;i<=str.length-1;i++) {
			String word = reverse(str[i]);
			if(i!=str.length-1) {
				reverseString=reverseString+word+" ";
			}
			else {
				reverseString=reverseString+word;
			}
		}
		return reverseString;
	}
	
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		String s1 = s.nextLine();
		String s2 =reverseEachWord(s1);
		System.out.println(s2);
	}

}
