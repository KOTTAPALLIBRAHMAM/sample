package Encapsulation_Program;

public class Automorphic_Number {
	public static void auto(int num) {
		int sqr = num*num;
		boolean b = true;
		while(num>0) {
			int ld = num%10;
			int l = sqr%10;
			while(ld!=l) {
				b=false;
				break;
			}
			num = num/10;
			sqr = sqr/10;
		}
		if(b) {
			System.out.println("auto");
		}
		else {
			System.out.println("not auto");
		}
	}
	
	public static void main(String[] args) {
		auto(35);
		
		
		
	}

}
