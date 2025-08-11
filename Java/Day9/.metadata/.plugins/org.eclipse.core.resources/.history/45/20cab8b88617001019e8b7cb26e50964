package com.cdac.acts.classes;

import java.util.Date;

public abstract class Account 
{
	protected int accountNumber;
	protected static int genAccNo = 129000;
	protected String accountName;
	protected Date dateOfOpening;
	protected double balance;
	
	protected  Account() 
	{
		//ctor for child classes
	}
	
	protected abstract double applyInterest();
	
	@Override
	public String toString() {
		return "\nNumber = " + accountNumber 
				+ "\nName = " + accountName 
				+ "\nDate of Opening = "+ dateOfOpening 
				+ "\nBalance = $" + balance;
	}
	
}


