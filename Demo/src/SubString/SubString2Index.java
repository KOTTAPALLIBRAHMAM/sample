package SubString;

public class SubString2Index {
	
	public static String sub(int sindex,int eindex,String s) {
		if(sindex>=0 && eindex<=s.length() && eindex>sindex) {
			String s1="";
			for(int i=sindex;i<=eindex-1;i++) {
				s1=s1+s.charAt(i);
			}
			return s1;
		}
		return "no index found";
	}
	
	public static void main(String[] args) {
		String s = "brahmam";
		int sind =2;
		int eind = 5;
		System.out.println(sub(2,5,s));
	}

}
