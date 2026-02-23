package StringSorting;

public class Desending_order {
	
	public static char[] toCharArray(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static char[] desend(String s) {
		char [] c = toCharArray(s);
		for(int i=0;i<=c.length-1;i++) {
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]<c[j]) {
					char temp=c[i];
					c[i]=c[j];
					c[j]=temp;
				}
			}
		}
		return c;
	}
	
	public static String toString(char[] c) {
		String s="";
		for(int i=0;i<=c.length-1;i++) {
			s=s+c[i];
		}
		return s;
	}
	
	
	public static void main(String[] args) {
		String s = "EFNGPOFZa";
		char [] c = toCharArray(s);
		char [] c1=desend(s);
		String s1 = toString(c1);
		System.out.println(s1);
	}

}
