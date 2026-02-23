package Practice_Core;

public class CoreSuperCasting {
	
	public void bmw() {
		System.out.println("price :-"+4);
	}
	
	public static void main(String[] args) {
//		CoreSuperCasting casting=(CoreSuperCasting)new sub();
		CoreSuperCasting casting= new sub();
		casting.bmw();
		
		sub s = (sub)casting;
		s.audi();
	}

}

class sub extends CoreSuperCasting{
	public void audi() {
		System.out.println("price :-"+3);
	}
}
