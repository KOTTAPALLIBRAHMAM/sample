package Practice_Core;

public class Core {
	//keywords
	
	//identifiers
	
	//datatypes
	
	
	// variables
	
	int var = 10;
	
	//primitive datatypes and non-primitive datatypes
	
	//Methods
	
	/*public static void staticMethod() {
		System.out.println("hello");
	}
	public static void nonStaticMethod() {
		System.out.println("hello non");
	}
	
	public static void main(String[] args) {
		staticMethod(); 
		Core.staticMethod();
		
		Core c = new Core();
		c.nonStaticMethod();
	}*/
	
	// Arguments and Return stmt
	
	/*public void Arguments(int a,int b) {
		System.out.println(a+b);
	}
	
	public String Return() {
		return "brahmam";
	}
	
	public static void main(String[] args) {
		Core c = new Core();
		c.Arguments(45,18);
		System.out.println(c.Return());
	}*/
	
	//class and object
	
	//variables and methods
	
	//data members
	/*
	 * if value of variable remains same for all object ,to store this value we need single copy of variable 
	 * in order to get single copy of variable we must use static keyword
	 * static variables is also known as class variable
	 * static variables is not belong to any object area rather it belong class
	 * if any changes made entite class will be effected
	 * */
	
	
	//level one access
	
	//level two access
	
	
	//static variable and local variable
	
	/*static int var1 = 10;
	
	public static void method() {
		int var1 = 20;
		System.out.println(var1);
		System.out.println(Core.var1);
	}
	public static void main(String[] args) {
		method();
	}*/
	
	
	//non static variable and local variable
	
	/*String name = "brahmam";
	
	public void method() {
		String name = "chinnu";
		System.out.println(name);
		System.out.println(this.name);
	}
	public static void main(String[] args) {
		Core c = new Core();
		c.method();
	}*/
	
	//local variables
	
	//Global variables
	
	//encapsulation
	
	/*it is a process of protecting the data members and providing the accessablility to member function
	 * Steps to achieve encapsulation:-
	 * declare the all data member as private
	 * provide acess thought member functions
	 * Each and every member function which accepts input from outside it must be valid ,if data is valid then only access to variable
	 * advantages:-
	 * ............etc 
	 * 
	
	private int sno;
	private String name;
	private String fan;
	private long phno;
	
	public Core(int sno,String name,String fan,long phno) {
		
		if(sno>1) {
			this.sno=sno;
		}
		else {
			System.err.println("invalid");
		}
		this.name=name;
		this.fan=fan;
		this.phno=phno;
		
	}
	
	public void dispaly() {
		System.out.println(sno);
	}
	public static void main(String[] args) {
		
		Core c =new  Core(9,"brahmam","rohit",9703270542l);
		c.dispaly();
	
	}*/
	
	// operations
	
	//methods
	
	//constructor
	
	/*private int num;
	private String name;
	public Core(int num,String name) {
		this.num=num;
		this.name=name;
	}
	
	
	@Override
	public String toString() {
		return "Core [num=" + num + ", name=" + name + "]";
	}
	public static void main(String[] args) {
		Core c = new Core(9,"brahmam");
		System.out.println(c.toString());
	}*/
	
	//constructor chaining
	
	
	/*class Supe{
		private String winner;
		
		public Super(String winner) {
			this.winner=winner;
		}
		
		
	}
	class Sub extends Supe{
		private int num;
		private String name;
		private String kabaddi;
		private long phno;
		private double weight;
		
		public Sub(int num,String name,String kabaddi,long phno,double weight,String winner) {
//			super(winner);
			this(num,name,kabaddi);
			this.phno=phno;
			this.weight=weight;
		}
		
		public Sub(int num,String name,String kabaddi) {
			this(num, name);
			this.kabaddi=kabaddi;
		}
		public Sub(int num,String name) {
			
			this.num=num;
			this.name=name;
		}
		
		}*/
	
//	Object Casting 
	
	/*
	 * casting means converting
	 * */
	

		
	/*public void method() {
		System.out.println("hello");
	}
	
	public static void main(String[] args) {
		Core c=new SubClass();
		c.method();
		
		SubClass s = (SubClass)c;
		s.method();
		s.subMethod();
	}*/
	
	
	
	
	
	
	

	
}

/*
 * casting means converting
 * */
/*class SubClass extends Core{
	
	public void subMethod() {
		System.out.println("chinni");
	}
}*/
