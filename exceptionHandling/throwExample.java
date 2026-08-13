package exceptionHandling;

class VotingSystem{
	static void signup(int age) {
		if (age<18)
			throw new ArithmeticException ("Age is Invalid");
        System. out.println ("You can vote");
    }
	static int divide(int a, int b) throws ArithmeticException{
		if(b == 0)
			throw new ArithmeticException ("Can't Divide by zero ... ");

		return a/b;
		}
}
public class throwExample {

	public static void main(String[] args) {
		try {
		//VotingSystem.signup(13);
		VotingSystem.divide(10,0);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		System.out.println("rest of code..");
	}

}
