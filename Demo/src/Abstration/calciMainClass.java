package Abstration;

public class calciMainClass {
	
	public static void main(String[] args) {
		calci c =new calci_impl();
		c.add(3,2);
		c.sub(45, 60);
		c.mul(45,90);
		c.div(3,4);
		c.mod(45, 18);
	}

}
