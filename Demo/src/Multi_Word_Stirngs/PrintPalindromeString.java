package Multi_Word_Stirngs;

public class PrintPalindromeString {
	
	public static String reverse(String s) {
		String s1 = "";
		for(int i=s.length()-1;i>=0;i--) {
			s1 = s1+s.charAt(i);
		}
		return s1;
	}
	
	public static String tolower(String s) {
		String s1="";
		
		for(int i=0;i<=s.length()-1;i++) {
			if(s.charAt(i)>='a' && s.charAt(i)<='z') {
				s1 = s1+s.charAt(i);
			}
			else {
				char c = (char)(s.charAt(i)+32);
				s1 = s1+c;
			}
		}
		return s1;
	}
	
	public static boolean equalIgnoreCase(String s1,String s2) {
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
		//System.out.println(reverse(s));
		if(equalIgnoreCase(s,reverse(s))) {
			return true;
		}
		else {
			return false;
		}
	}
	
	
	public static void printpali(String s1) {
		String [] s = s1.split(" ");
		for(int i=0;i<=s.length-1;i++) {
			if(check(s[i])) {
				System.out.println(s[i]);
			}
		}
	}
	
	public static void main(String[] args) {
		String s = "madam speaks malayalam ";
		printpali(s);
	}

}
