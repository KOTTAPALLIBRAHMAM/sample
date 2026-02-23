package Construct_Chaining;

public class Demo {
	
	int a;
	int b;
	int c;
	
	public Demo(int a, int b) {
		this.a=a;
		this.b=b;
	}
	
	public int add(int a,int b) {
		int sum = a+b;
		return sum;
	}
	
	public Demo(int a,int b,int c) {
		this(a, b);
		this.c=c;
	}
	
	public void sub(int a,int b,int c) {
		int n = add(a,b)-c;
		System.out.println(c);
	}
	
	public static void main(String[] args) {
		Demo d = new Demo(1,2,3);
		d.sub(1, 2, 3);
		
	}

}
