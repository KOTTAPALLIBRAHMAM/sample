package Core_String_Programming;

public class Print_Frequence_Odd_Indexies_Assignment {
	public static char[] toCharArray(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static void oddfre(String s) {
		char [] c= toCharArray(s);
		boolean [] b = new boolean[s.length()];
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
			if(i%2!=0 && i!=0) {
				System.out.println(c[i]+"     "+count);
			}
		}
	}
	
	public static void main(String[] args) {
		String s = "brahmam";
		oddfre(s);
	}

}
