package String_Duplicate;

public class RemoveDuplicate {
	
	public static char[] tochar(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] remove(String s) {
		char[] c=tochar(s);
		char v=' ';
		for(int i=0;i<=c.length-1;i++) {
			if(c[i]!=v) {
				for(int j=i+1;j<=c.length-1;j++) {
					if(c[i]==c[j]&&c[j]!=v) {
						c[j]=v;
					}
				}
			}
		}
		return c;
	}
	
	public static String toString(char[] c) {
		String s="";
		for(int i=0;i<=c.length-1;i++) {
			if(c[i]!=' ') {
				s=s+c[i];
				
			}
		}
		return s;
	}
	
	
	public static void main(String[] args) {
		String s = "brahmam";
		char[]c = tochar(s);
		char[]c1=remove(s);
		String s1 = toString(c1);
		System.out.println(s1);
	}

}
