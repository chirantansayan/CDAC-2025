package com.cdac.acts.tester;

import java.util.Scanner;
import com.cdac.acts.banking.Account;

public class AccountTester
{
	public static void main(String[] args)
	{
		Scanner sc = new Scanner(System.in);
		int size = 0;
		int choice = 0;
		String ch = "";
		System.out.println("Enter How many accounts to add : ");
		size = sc.nextInt();
		if(size < 1)
		{
			System.out.println("Incorrect size entered!");
			sc.close();
			return ;
		}
		Account accounts []= new Account[size];
		
		do
		{
			System.out.println("*************************Menu**********************");
			System.out.println("Enter Your choice:");
			System.out.print("1. Add Account"
				+ "\n2. Display Balance"
				+ "\n3. Withdraw"
				+ "\n4. Tranfer");
			System.out.println("\n***************************************************");
			choice = sc.nextInt();
			switch(choice)
			{
				case 1:
					System.out.println("Enter account details in order of Name, Account Number and Balance :-");
					String name = "";
					long accountNo = 0;
					double balance = 0;
					for(int i = 0;i<size;i++)
					{
						System.out.println("Account " + (i+1) + ":");
						name  = sc.next();
						accountNo = sc.nextInt();
						balance = sc.nextDouble();
						if(accountNo < 0 || balance < 500)
						{
							System.out.println("Incorrect or Low balance values entered!");
							accounts[i] = new Account();
						}
						else
						{
							accounts[i]=new Account(name, accountNo, balance);
						}
					}
					break;
				case 2:
					long accountNoFind;
					System.out.println("Enter account Number to be Searched :");
					accountNoFind = sc.nextLong();
					Account.Display(accounts, accountNoFind);
					break;
				case 3:
					System.out.println("Enter amount to be withdrawn :");
					double amt = sc.nextDouble();
					System.out.println("Enter accountNO to withdraw :");
					accountNoFind = sc.nextLong();
					Account.withdraw(accounts, accountNoFind, amt);
					break;
				case 4:
					long accNo1,accNo2;
					System.out.println("Enter Account Numbers to Transfer Money: To - From ");
					accNo1 = sc.nextLong();
					accNo2 = sc.nextLong();
					System.out.println("Enter amount to be transferred: ");
					amt = sc.nextDouble();
					Account.transfer(accounts, accNo1, accNo2, amt);
					break;
				default:
					System.out.println("Wrong choice!");
			}
			System.out.print("Do you want to continue(y/n): ");
			ch = sc.next();
		}while(!ch.equalsIgnoreCase("n"));
		sc.close();
	}
}
