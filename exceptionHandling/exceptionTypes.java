package exceptionHandling;

public class exceptionTypes {

	public static void main(String[] args) {
		int nums[] = {10, 20, 30, 40};
		String name="Java";
		String str=null;   //null is a very sensitive exception software development,we should handle null pointer exception
		String value = "abc";
		try {
		int rollno = Integer.parseInt (value);
		System.out.println(rollno);
		}
		catch(Exception e){
			System.out.println(e.getMessage());
		}
		
		
		//try {
		//System.out.println(str.substring(4));
		//}
		//catch(Exception e)
		//{
		//System.out.println(e.getMessage());
		//}
		
		
		//try {
		//System.out.println(name.charAt (10));
		//}
		//catch(Exception e)
		//{
		//System.out.println(e.getMessage());
		//}
		
		
		//try {
		//System.out.println(nums[8]);
		//}
		
        //catch(Exception e)
		//{
        //System.out.println(e.getMessage());
		//}
		System. out.println("Rest of the code ... ");

	}

}
