package Collection;

import java.util.ArrayList;
import java.util.Iterator;

public class IteratorProgram {
	public static void main(String[] args) {
		ArrayList  a  = new ArrayList();
		a.add("brahmam");
		a.add("chinnu");
		a.add("padma");
		a.add("raja rao");
		a.add("chinni");
		a.add("malli");
		
		Iterator<String> i = a.iterator();
		
		while(i.hasNext()) {
			String s = i.next();
			if(s.length()!=7) {
				i.remove();
			}
			System.out.println(i.next());
		}
	}

}
