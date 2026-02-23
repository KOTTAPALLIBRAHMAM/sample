package RotationString;

public class LeftRotation {
	
	public static char[] toChar(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] left(String s) {
		char [] c = toChar(s);
		char temp = c[0];
		for(int i=0;i<=c.length-2;i++) {
			c[i]=c[i+1];
		}
		c[c.length-1]=temp;
		
		return c;
	}
	
	public static String carrayString(char [] c) {
		String s = "";
		for(int i=0;i<=c.length-1;i++) {
			s=s+c[i];
		}
		return s;
	}
	
	public static void main(String[] args) {
		String s = "brahmam";
		char[] d=left(s);
		String og = carrayString(d);
		System.out.println(og);
	}

}
