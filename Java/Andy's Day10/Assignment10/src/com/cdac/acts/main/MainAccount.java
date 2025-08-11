package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.classes.Account;
import com.cdac.acts.classes.exceptions.MinBalException;
import com.cdac.acts.classes.exceptions.QueueEmptyException;

public class MainAccount
{
	public static void main(String args[])
	{
		Account account = new Account();
		String name, accNo;
		double balance;
		try(Scanner scan = new Scanner(System.in))
		{
			int size = 0;
			System.out.print("Enter how many Accounts to insert: ");
			size = scan.nextInt();
			scan.nextLine();
			
			System.out.println("Enter Accounts datas below :-");
			for(int i=0; i<size; i++)
			{
				System.out.print("\nName: ");
				name = scan.nextLine();
				System.out.print("Balance: $");
				balance = scan.nextDouble();
				scan.nextLine();
				account.addQueue(name, balance);
			}
			
			account.printQueue();
			System.out.print("\nEnter account number to withdraw: ");
			accNo = scan.nextLine();
			try
			{
				account.withdraw(accNo, scan);
			}
			catch(MinBalException e)
			{
				e.printStackTrace();
			}
			finally
			{
				System.out.println("Checked for Minimum Balance Exception.");
			}
			
			account.printQueue();
			System.out.print("\nHow many accounts to remove?: ");
			size = scan.nextInt();
			for(int i=0; i<size; i++)
			{
				try
				{
					account.removeQueue();
				}
				catch(QueueEmptyException e)
				{
					e.printStackTrace();
				}
			}
			account.printQueue();
		}
	}
}
