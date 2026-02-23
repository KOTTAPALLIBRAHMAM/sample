package Encapsulation_Program;

public class Runner_Program_Encap_validate {
	
	public boolean namevalidate(String s) {
		if(s.length()!=0) {
			if(s.charAt(0)=='B') {
				return true;
			}
		}
		return false;
	}
	
	public boolean agevalidate(int age) {
		if(age>18) {
			return true;
		}
		else {
			return false;
		}
	}
	
	public boolean distvalidate(int dist)
	{
		if(dist>30 && dist<50) {
			return true;
		}
		else {
			return false;
		}
	}
}
