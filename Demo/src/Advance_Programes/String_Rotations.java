package Advance_Programes;

public class String_Rotations {
	/*imp*/
	
	public static char [] tochar(String s) {
		char [] c = new char [s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] sort(String s) {
		char [] c= tochar(s);
		for(int i=0;i<=c.length-1;i++) {
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]>c[j]) {
					char temp = c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
		}
		return c;
	}
	
	
	public static char[] left(String s) {
		char c [] = tochar(s);
		char temp=c[0];
		for(int i=0;i<=c.length-2;i++) {
				c[i]=c[i+1];
		}
		c[c.length-1]=temp;
		return c;
	}
	
	
	
	public static boolean equal(String s1,String s2) {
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
	
	public static String toString(char [] c) {
		String s = "";
		for(int i=0;i<=c.length-1;i++) {
			s=s+c[i];
		}
		return s;
	}
	
	
	public static boolean srotate(String s1,String  s2) {
		char [] c = left(s1);
		String s3 = toString(c);
		char []c1 =sort(s1);
		char [] c2 = sort(s3);
		String s4 =toString(c1);
		String s5 = toString(c2);
		if(s1.length()==s2.length()) {
			if(equal(s4,s5)) {
				return true;
			}
			else {
				return false;
			}
		}
		return false;
	}
	
	public static void main(String[] args) {
		String s1 = "java";
		String s2 = "avaj";
		if(srotate(s1,s2)) {
			System.out.println("same");
		}
		else {
			System.out.println("not");
		}
	}

}
