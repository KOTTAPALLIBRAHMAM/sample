package Core_String_Programming;

public class LowerToUpper {
	
	public static String toUpper(String s) {
		String s1="";
		for(int i=0;i<=s.length()-1;i++) {
			char c = s.charAt(i);
			if(c>='a'&&c<='z') {
				c=(char)(c-32);
			}
			s1=s1+c;
		}
		return s1;
	}
	
	public static void main(String[] args) {
		String s="brAHMAm";
		String d = toUpper(s);
		System.out.println(d);
	}

}
