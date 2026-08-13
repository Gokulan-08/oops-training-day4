package Bank_App;

public class InsufficentBalanceException extends Exception{
	public InsufficentBalanceException(String msg)
	{
		super(msg);
	}
}
