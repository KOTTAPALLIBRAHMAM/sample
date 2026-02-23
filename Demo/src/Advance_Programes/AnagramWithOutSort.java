package Advance_Programes;

public class AnagramWithOutSort {
	
	public static char[] tochar(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static boolean anagram(String s1,String s2) {
		if(s1.length()==s2.length()) {
			char[]c1 = tochar(s1);
			char [] c2 = tochar(s2);
			int count=0;
			for(int i=0;i<=c1.length-1;i++) {
				
				for(int j=0;j<=c1.length-1;j++) {
					if(c1[i]==c2[j])
					{
						count++;
						c2[j]=' ';
						break;
					}
				}
			}
			if(count==s1.length()) {
				return true;
			}
			else {
				return false;
			}
		}
		return false;
	}
	
	
	public static void main(String[] args) {
		String s1="god";
		String s2 ="dog";
		if(anagram(s1,s2)) {
			System.out.println("anagram");
		}
		else {
			System.out.println("not anagram");
		}
	}

}
