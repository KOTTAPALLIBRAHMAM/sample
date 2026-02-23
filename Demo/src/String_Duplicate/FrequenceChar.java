package String_Duplicate;

public class FrequenceChar {
	
	public static char[] toCharArray(String s) {
		char [] c = new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static void frequence(String s) {
		char [] c = toCharArray(s);//a b c a b c
		boolean [] b = new boolean[s.length()];
		for(int i=0;i<=c.length-1;i++) {
			if(b[i]) {
				continue;
			}
			int count=1;
			for(int j=i+1;j<=c.length-1;j++) {
				if(c[i]==c[j]) {
					count++;
					b[j]=true;
				}
				
			}
			System.out.println(c[i]+"   "+count);
		}
		
	}
	
	public static void main(String[] args) {
		String s = "brahmam";
		frequence(s);
	}

}
