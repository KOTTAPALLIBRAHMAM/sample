package Core_String_Programming;

public class UpperToLower {
	
	public static String toLower(String s) {
		String s1 = "";
		for(int i=0;i<=s.length()-1;i++) {
			char c = s.charAt(i);
			if(c>='A'&&c<='Z') {
				c=(char)(c+32);
				
			}
			s1=s1+c;
			
		}
		return s1;
	}
	
	public static void main(String[] args) {
		String s = "braHMam";
		String sa = toLower(s);
		System.out.println(sa);
	}

}
