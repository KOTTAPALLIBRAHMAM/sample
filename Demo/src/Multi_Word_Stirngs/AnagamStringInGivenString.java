package Multi_Word_Stirngs;

public class AnagamStringInGivenString {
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
			int count=0;//1
			for(int i=0;i<=c1.length-1;i++) {//c  a r e
											//''  ''''''
				
				for(int j=0;j<=c1.length-1;j++) {
					if(c1[i]==c2[j])//c==c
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
	
	public static void printstring(String s) {
		String str []=s.split(" ");
		for(int i=0;i<=str.length-1;i++) {
			for(int j=i+1;j<=str.length-1;j++) {
				if(anagram(str[i],str[j])) {
					System.out.println(str[i]+ " "+str[j]);
				}
			}
		}
	}
	
	public static void main(String[] args) {
		String s = "loop pool stop post is java race care";
		printstring(s);
	}

}
