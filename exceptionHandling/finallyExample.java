package exceptionHandling;
import java.util.*;
public class finallyExample {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a:");
		int a=sc.nextInt();
		System.out.println("Enter b:");
		int b=sc.nextInt();
		try {
			int result=a/b;
			System.out.println(result);
		}
		catch(Exception e)
		{
			System.out.println(e.getMessage());
		}
		finally
		{
			System.out.println("---Executed---");
			sc.close();    //we should close the DB connectivity here
		}
	}

}
