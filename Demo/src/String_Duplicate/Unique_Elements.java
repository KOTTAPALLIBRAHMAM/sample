package String_Duplicate;

public class Unique_Elements {
	public static char[]tochar(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	
	public static void unique(String s) {
		char [] c = tochar(s);
		boolean b []=new boolean[s.length()];
		for(int i=0;i<=c.length-1;i++) {
			if(b[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]==c[j]) {
					b[j]=true;
					count++;
				}
			}
			if(count==1) {
				System.out.println(c[i]);
				
			}
		}
	}
	public static void main(String[] args) {
		String s="brahmam";
		unique(s);
	}

}
