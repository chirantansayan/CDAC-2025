package com.cdac.acts.classes.accounts;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.cdac.acts.interfaces.accounts.Depositable;
import com.cdac.acts.interfaces.accounts.Maturable;

public class DepositAccount extends Account implements Depositable, Maturable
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
	@Override
	public double deposit(double amount)
	{
		double result = this.balance + amount;
		return result;
	}
	@Override
	public double calculateMaturityAmount(double rate) throws ParseException 
	{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Date currDate = sdf.parse("2025-04-12");
		@SuppressWarnings("deprecation")
		int timePeriod = currDate.getYear() - this.dateOfOpening.getYear();
		double result = this.balance+(this.balance * timePeriod * rate);
		return result;
	}
}
