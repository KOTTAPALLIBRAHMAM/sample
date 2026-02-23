package Core_String_Programming;

public class Even_Odd_String_Assignment {
	public static char[] toCharArray(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static int ecount(String s) {
		char [] c= toCharArray(s);
		int ec=0;
		for(int i=0;i<=c.length-1;i++) {
			if(i%2==0) {
				ec++;
			}
		}
		return ec;
	}
	public static int ocount(String s) {
		char [] c= toCharArray(s);
		int ec=0;
		for(int i=0;i<=c.length-1;i++) {
			if(i%2!=0) {
				ec++;
			}
		}
		return ec;
	}
	
	public static char[] eindex(String s) {
		int l=ecount(s);
		char c[] = new char[l];
		int index=0;
		for(int i=0;i<=s.length()-1;i++) {
			if(i%2==0 && i!=0) {
				c[index++]=s.charAt(i);
			}
		}
		return c;
	}
	public static char[] oindex(String s) {
		int l=ocount(s);
		char c[] = new char[l];
		int index=0;
		for(int i=0;i<=s.length()-1;i++) {
			if(i%2!=0 && i!=0) {
				c[index++]=s.charAt(i);
			}
		}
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
		char [] c=eindex(s);
		String s1 = carrayString(c);
		System.out.println(s1);
		char [] c1=oindex(s);
		String s2 = carrayString(c1);
		System.out.println(s2);
	}


}
