package Bank_App;

public class BankService {
	double currentBalance=350000;
	long nums[]= {10029,10002,1004,2030};
	
	void searchAccount (long accNo)throws AccountNotFoundException
	{
		boolean flag=false;
		for(long  num:nums)
		{
			if(num==accNo)
			{
				System.out.println("Account found");
				flag=true;
				break;
			}
		}
		if(!flag)
		{
			throw new AccountNotFoundException("Account Not Fount");
		}
	}
	
	void withdrawal(float amount) throws InsufficentBalanceException, InvalidAmountException
	{
		if(amount<=0)
		{
			throw new InvalidAmountException("Invalid Amount");
		}
		if(amount > currentBalance)
		{
			throw new InsufficentBalanceException("Insufficent Balance");
		}
		currentBalance=currentBalance-amount;
		System.out.println("Amount withdrawed...current balance:"+currentBalance);
	}
	
	void login(int cardNo,int pin) throws InvalidPinException
	{
		if(cardNo==12345678)
		{
		    if(pin==2020)
		    {
		    	System.out.println("Logged in Successfully...");
		    }
		    else
		    {
		    	throw new InvalidPinException("Incorrect Pin Number...");
		    }
		}
		else
		{
			System.out.println("Card is Expired...");
		}
	}
}
