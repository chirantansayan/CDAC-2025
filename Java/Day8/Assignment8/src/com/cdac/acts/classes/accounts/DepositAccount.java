package com.cdac.acts.classes.accounts;

import java.util.Date;

import com.cdac.acts.classes.Account;

public class DepositAccount extends Account
{
	public  DepositAccount() 
	{
		this.accountNumber = 0;
		this.accountName = "";
		this.dateOfOpening = null;
		this.balance = 0;
	}
	public  DepositAccount(String accountName, Date dateOfOpening, double balance) 
	{
		this.accountNumber = ++genAccNo;
		this.accountName = accountName;
		this.dateOfOpening = dateOfOpening;
		this.balance = balance;
	}
	
	@Override
	public double applyInterest()
	{
		double interest = this.balance * 0.08;
		return interest;
		
	}
}
