package Combination_program_Core;

public class PalindromeString {
	
	public static String toLower(String s) {
		String s1 = "";
		for(int i=0;i<=s.length()-1;i++) {
			char c = s.charAt(i);
			if(c>='A'&& c<='Z') {
				c = (char)(c+32);
			}
			s1 = s1+c;
		}
		return s1;
	}
	
	
	
	
	public static boolean equalIgnore(String s1,String s2) {
		s1 = toLower(s1);
		s2 = toLower(s2);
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
	
	public static String reverse(String s) {
		String s1 = "";
		for(int i=s.length()-1;i>=0;i--) {
			char c = s.charAt(i);
			s1 = s1+c;
		}
		return s1;
	}
	
	
	public static void checkPalindrome(String s) {
		String rev = reverse(s);
		if(equalIgnore(rev,s)){
			System.out.println("palindrome");
			
		}
		else {
			System.out.println("not palindrome");
		}
	}
	
	
	public static void main(String[] args) {
		String s1 ="Madam";
		checkPalindrome(s1);
	}

}
