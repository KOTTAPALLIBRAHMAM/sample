package Combination_program_Core;

public class RemoveDuplicate_Palindrome {
	
	public static char[] toCharArray(String s) {
		char [] c= new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] dupli(String s) {
		char [] c=toCharArray(s);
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
		String s ="";
		for(int i=0;i<=c.length-1;i++) {
			if(c[i]!=' ') {
				s=s+c[i];
			}
		}
		return s;
	}
	
	public static boolean equal(String s1,String s2) {
		return s1.charAt(0)==s2.charAt(s2.length()-1);
	}
	
	public static String reverse(String s) {
		String s1 = "";
		for(int i=s.length()-1;i>=0;i--) {
			s1=s1+s.charAt(i);
		}
		return s1;
	}
	
	public static boolean checkPali(String s) {
		String s1 = reverse(s);
		if(equal(s,s1)) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public static void main(String[] args) {
		String s ="madam";
		char[] c = toCharArray(s);
		char [] c1 = dupli(s);
		String s1=toString(c1);
		System.out.println("after dupli"+s1);
		
		//String s2 = reverse(s1);
		if(checkPali(s1)) {
			System.out.println("palindrome");
		}
		else {
			System.out.println("not palindrome");
		}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
