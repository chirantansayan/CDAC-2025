package com.cdac.acts.banking;

public class Account 
{
	private String name;
	private long accountNo;
	private double balance;
	public Account() 
	{
		this.name = "";
		this.accountNo=0;
		this.balance = 0.0;
	}
	public Account(String name, long accountNo, double balance)
	{	
		this.name = name;
		this.accountNo = accountNo;
		this.balance = balance;
	}
	
	public static void Display(Account accounts[], long accountNoFind)
	{
		int ctr = 0;
		for(int i=0;i<accounts.length;i++)
		{
			if(accounts[i].accountNo == accountNoFind)
			{
				ctr = 1;
				System.out.println("Account details are, Name = " + accounts[i].name+"\nAccount Number = "+
							+accounts[i].accountNo+"\nBalance = "+
							+accounts[i].balance+"\n");
				break;
			}
		}
		if(ctr == 0)
		{
			System.out.println("No Account Found!");
		}
	}
	public static void withdraw(Account accounts[], long accountNoFind, double amt)
	{
		int ctr = 0;
		double temp = 0;
		for(int i=0; i<accounts.length; i++)
		{
			if(accounts[i].accountNo == accountNoFind)
			{
				ctr = 1;
				temp = accounts[i].balance - amt;
				if(temp < 500)
				{
					System.out.println("Balance too Low! Cannot withdraw.");
				}
				else
				{
					accounts[i].balance = accounts[i].balance - amt;
					System.out.println("Withdrawl of ₹" + amt + " successful.");
				}
				break;
			}
		}
		if(ctr == 0)
		{
			System.out.println("No Account Found!");
		}
	}
	public static void transfer(Account[] accounts, long accNo1, long accNo2, double amt)
	{
		int ctr1 = 0, ctr2 = 0, ind1 = 0, ind2 = 0;
		double temp1 = 0, temp2 = 0;
		for(int i = 0; i<accounts.length;i++)
		{
			if(accounts[i].accountNo == accNo1)
			{
				ctr1 = 1;
				temp1 = accounts[i].balance - amt;
				ind1 = i;
			}
			else if (accounts[i].accountNo == accNo2)
			{
				ctr2 = 1;
				temp2 = accounts[i].balance + amt;
				ind2 = i;
			}
		}
		if(ctr1 == 1 && ctr2 == 1)
		{
			if(temp1 < 500)
			{
				System.out.println("Balance Too low! Cannot transfer.");
			}
			else
			{
				accounts[ind1].balance = temp1;
				accounts[ind2].balance = temp2;
				System.out.println("Money Transferred successfully! call Display method.");
			}
		}
		else
		{
			System.out.println("Either or Both accounts not found!");
		}
	}
}
