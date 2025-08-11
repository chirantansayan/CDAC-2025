package com.cdac.acts.accounts;

import java.time.LocalDate;

public class ChildAccount extends Account
{
	public ChildAccount()
	{
		
	}
	public ChildAccount(String accNo, String accName, LocalDate dateOfOpening, double balance)
	{
		this.accNo = accNo;
		this.accName = accName;
		this.dateOfOpening = dateOfOpening;
		this.balance = balance;
	}
}
