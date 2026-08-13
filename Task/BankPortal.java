package Bank_App;

import java.util.Scanner;

public class BankPortal {

	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		BankService bank=new BankService();
		System.out.println("1.search account\n2.withdraw\n3.login");
		System.out.println("Enter choice:");
		int choice=sc.nextInt();
		
		switch(choice)
		{
		case 1:
			System.out.println("Enter Account Number:");
			int AccNo=sc.nextInt();
			try {
				bank.searchAccount(AccNo);
			} catch (AccountNotFoundException e) {
				System.out.println(e);
			}
			break;
		case 2:
			System.out.println("Enter the amount:");
			int Amount=sc.nextInt();
			try {
				bank.withdrawal(Amount);
			} catch (InsufficentBalanceException | InvalidAmountException e) {
				System.out.println(e);
			}
			break;
		case 3:
			System.out.println("Enter card number:");
			int CardNo=sc.nextInt();
			System.out.println("Enter pin number:");
			int Pin=sc.nextInt();
			try {
				bank.login(CardNo, Pin);
			} catch (InvalidPinException e) {
				System.out.println(e);
			}
			break;
		default:
			System.out.println("Invalid Choice..");
			}
		sc.close();
		
	}

}
