package CustomerizedException;

import java.util.Scanner;

public class Sample {
	public static void main(String[] args) {
		Scanner s = new Scanner(System.in);
		System.out.println("enter the number");
		int num = s.nextInt();
		if(num>10) {
			System.out.println("ok");
		}
		else {
			try{
			numberExceotion  n = new numberExceotion ();
			throw n;
			}
			catch(Exception e) {
				System.out.println("handled");
			}
			
			
		}
		
	}
	

}
