package Encapsulation_Program;

public class Runner_Program_Encap {
	
	private String name;
	private int age;
	private int dist;
	
	public Runner_Program_Encap(String name,int age,int dist) {
		Runner_Program_Encap_validate r = new Runner_Program_Encap_validate();
		if(r.namevalidate(name)) {
			this.name=name;
		}
		else {
			System.err.println("invalide");
		}
		if(r.agevalidate(age)) {
			this.age=age;
		}
		else {
			System.err.println("invalide age");
		}
		if(r.distvalidate(dist)) {
			this.dist=dist;
		}
		else {
			System.err.println("invalide dist");
		}
	}
	
	public void display() {
		System.out.println(name);
		System.out.println(age);
		System.out.println(dist);
	}

}
