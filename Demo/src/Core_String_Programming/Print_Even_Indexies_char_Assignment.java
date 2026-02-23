package Core_String_Programming;

public class Print_Even_Indexies_char_Assignment {
	
	public static char[] toCharArray(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static void evenin(String s) {
		char [] c = toCharArray(s);
		for(int i=0;i<=s.length()-1;i++) {
			if(i%2==0 && i!=0) {
				System.out.println(c[i]);
			}
		}
	}
	public static void main(String[] args) {
		String s = "brahmam";
		evenin(s);
	}

}
