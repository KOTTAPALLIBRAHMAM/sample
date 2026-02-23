package Multi_Word_Stirngs;

public class Longest_String_In_Given_String {
	
	public static String longest (String s) {
		String st []=s.split(" ");
		String l = st[0];
		for(int i=1;i<=st.length-1;i++) {
			if(st[i].length()>l.length()) {
				l=st[i];
			}
		}
		return l;
		
	}
	public static void main(String[] args) {
		String s  = "brahmam is good boy";
		String s1  = longest(s);
		System.out.println(s1);
	}

}
