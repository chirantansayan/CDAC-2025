package com.cdac.acts.classes.accounts;

import java.util.Date;

import com.cdac.acts.classes.Account;

public class CurrentAccount extends Account
{	
	public  CurrentAccount() 
	{
		this.accountNumber = 0;
		this.accountName = "";
		this.dateOfOpening = null;
		this.balance = 0;
	}
	public  CurrentAccount(String accountName, Date dateOfOpening, double balance) 
	{
		this.accountNumber = ++genAccNo;
		this.accountName = accountName;
		this.dateOfOpening = dateOfOpening;
		this.balance = balance;
	}
	
	@Override
	public double applyInterest()
	{
		double interest = this.balance * 0.01;
		return interest;
	}
}
