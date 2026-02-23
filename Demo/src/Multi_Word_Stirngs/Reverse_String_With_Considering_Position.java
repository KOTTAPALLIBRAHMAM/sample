package Multi_Word_Stirngs;

public class Reverse_String_With_Considering_Position {
	
	public static String reverse(String s) {
		String s1  = "";
		for(int i=s.length()-1;i>=0;i--) {
			s1 = s1+s.charAt(i);
		}
		return s1;
	}
	
	public static void main(String[] args) {
		String s = "brahmam is good boy";
		String s1 = reverse(s);
		System.out.println(s1);
	}

}
