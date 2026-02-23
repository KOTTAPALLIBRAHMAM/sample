package SubString;

import java.util.Scanner;

public class Substring {
	
	public static String subString(String s,int index) {
		String s1="";
		if(index>=0 && index<=s.length()-1) {
			
			for(int i=index;i<=s.length()-1;i++) {
				char c = s.charAt(i);
				s1 = s1+c;
			}
			return s1;
		}
		
		return "no index present";
		
	
	}
	
	public static void main(String[] args) {
		Scanner s= new Scanner(System.in);
		String s1 =s.next();
		int index = s.nextInt();
		String s2 =subString(s1,index);
		System.out.println(s2);
	}

}
