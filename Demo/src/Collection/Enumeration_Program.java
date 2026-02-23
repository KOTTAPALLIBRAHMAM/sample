package Collection;

import java.util.Enumeration;
import java.util.Vector;

public class Enumeration_Program {
	
	public static void main(String[] args) {
		Vector v = new Vector();
		v.add(45);
		v.add(18);
		v.add(39);
		v.add(93);
		v.add(63);
		v.add(33);
		
		Enumeration e = v.elements();
		while(e.hasMoreElements()) {
		Integer i= (Integer)e.nextElement();
		System.out.println(i);
		}
	}

}
