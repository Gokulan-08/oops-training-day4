package exceptionHandling;

public class exceptionHandlingExample {

	public static void main(String[] args) {
		try {
			//int nums[] = {10, 20, 30, 40};
			//System.out.println (nums[8]);

			//String name="Java";
			//System.out.println(name.charAt (10));
			System.out.println(10/0);
			}
		catch(IndexOutOfBoundsException e){
			System.out.println(e);
		}
		catch(ArithmeticException e) {
			System.out.println(e);
		}
	}

}
