package Advance_Programes;

public class Isomorphic_Strings {
	
	public static char[] tochar(String s) {
		char [] c= new char[s.length()];
		for(int i=0;i<=s.length()-1;i++) {
			c[i]=s.charAt(i);
		}
		return c;
	}
	
	public static int[] fre(String s) {
		char [] c = tochar(s);
		int [] frequ = new int [s.length()];
		int index=0;
		
		for(int i=0;i<=c.length-1;i++) {
			//int count=1;
			int sum=i;
			for(int j=0;j<=c.length-1;j++) {
				if(c[i]==c[j]) {
					sum = sum+j;//count++;
				}
			}
			frequ[index++]=sum;//count;
		}
		return frequ;
	}
	
	public static boolean equal(String s1,String s2) {
		int [] f1 =fre(s1);
		int [] f2= fre(s2);
		if(f1.length!=f2.length) {
			return false;
		}
		else {
			for(int i=0;i<=f1.length-1;i++) {
				if(f1[i]!=f2[i]) {
					return false;
				}
			}
		}
		return true;
	}
	
	public static boolean isomor(String s1,String s2) {
		if(equal(s1,s2)) {
			return true;
		}
		else {
			return false;
		}
		
	}
	
	
	public static void main(String[] args) {
		String s1 ="abbc";//aabc
		String s2 = "xxyz";//xxyz
		if(isomor(s1,s2)) {
			System.out.println("iso");
		}
		else {
			System.out.println("not iso");
		}
	}

}
