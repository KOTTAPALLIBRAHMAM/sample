package CustomerizedException;

public class vote {
	
	public void votee(int age) {
		
		if(age>=18) {
			System.out.println("able to vote");
		}
		else {
			ageException a  = new ageException();
			throw a;
		}
	}
	
	
	public static void main(String[] args) {
		vote v = new vote();
		try {
			v.votee(9);
		}
		catch(Exception e) {
			System.out.println("handled");
		}
		
	}

}
