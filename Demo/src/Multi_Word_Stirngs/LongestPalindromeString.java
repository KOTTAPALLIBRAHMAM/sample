package Multi_Word_Stirngs;

public class LongestPalindromeString {
	
	public static String reverse(String s) {
		String s1 = "";
		for(int i=s.length()-1;i>=0;i--) {
			s1= s1+s.charAt(i);
		}
		return s1;
	}
	
	public static String tolower(String s) {
		String s1 = "";
		for(int i=0;i<=s.length()-1;i++) {
			if(s.charAt(i)>='a' && s.charAt(i)<='z') {
				s1 = s1+s.charAt(i);
			}
			else {
				s1 = s1+(char)(s.charAt(i)+32);
			}
		}
		return s1;
	}
	
	public static boolean equal(String s1,String s2) {
		String s3 = tolower(s1);
		String s4 = tolower(s2);
		if(s3.length()!=s4.length()) {
			return false;
		}
		else {
			for(int i=0;i<=s3.length()-1;i++) {
				if(s3.charAt(i)!=s4.charAt(i)) {
					return false;
				}
			}
		}
		return true;
	}
	
	public static boolean check(String s) {
		if(equal(s,reverse(s))) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static String printlongestpali(String s) {
		String sa []=s.split(" ");
		String l  = "";
		for(int i=0;i<=sa.length-1;i++) {
			if(check(sa[i])) {
				if(sa[i].length()>l.length()) {
					l=sa[i];
				}
			}
		}
		return l;
	}
	
	public static void main(String[] args) {
		String s = "madam know malayalam";
		String s1 =printlongestpali(s);
		if(s1.length()>0) {
			System.out.println(s1);
		}
		else {
			System.out.println("no palindrome present");
		}
	}

}
