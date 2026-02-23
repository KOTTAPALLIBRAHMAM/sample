package Practice_Core;

public class CoreInheritiesSub1Class extends CoreInheritiesSuperClass{
	/*single level inheritiance*/
	public void subClassMethod() {
		System.out.println("subclass");
	}
	
	public static void main(String[] args) {
		CoreInheritiesSub1Class coreInheritiesSub1Class = new CoreInheritiesSub1Class();
		coreInheritiesSub1Class.superMethod();
		coreInheritiesSub1Class.subClassMethod();
		
		SubClass2 sub = new SubClass2();
		sub.subClassMenthod1();
		
		SubClass4 sub1 = new SubClass4();
		sub1.subClassMethod();
		
		
	}
	

}

class SubClass1 extends CoreInheritiesSub1Class{
	/*Multi-level inheritiance*/
	public void subClassMenthod1() {
		System.out.println("brahmam");
	}
	
}
class SubClass2 extends SubClass1{
	
}



class SubClass3 extends CoreInheritiesSub1Class{
	/*hierarchy inheritiance*/
	public void subClassMenthod1() {
		System.out.println("brahmam");
	}
	
}
class SubClass4 extends CoreInheritiesSub1Class{
	
}


/*multiple inheritiance 
 * it is no possible with class
 * supported by interface
 * */




















