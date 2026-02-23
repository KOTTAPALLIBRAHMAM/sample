package Core_String_Programming;

public class StringEquals {
	
	public static boolean equals(String s1,String s2) {
		if(s1.length()!=s2.length()) {
			return false;
		}
		else {
			for(int i=0;i<=s1.length()-1;i++) {
				if(s1.charAt(i)!=s2.charAt(i)) {
					return false;
				}
			}
		}
		return true;
	}
	
	public static void main(String[] args) {
		String s1 = "java";
		String s2 = "java";
		if(equals(s1,s2)) {
			System.out.println("true");
		}
		else {
			System.out.println("false");
		}
	}

}
