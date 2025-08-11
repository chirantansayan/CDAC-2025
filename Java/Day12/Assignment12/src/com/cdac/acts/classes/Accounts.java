package com.cdac.acts.classes;

import java.time.LocalDate;

public class Accounts {
	protected String accNo;
	protected String accName;
	protected LocalDate dateOfOpening;
	protected Double balance;

	public Accounts() {
		super();
	}

	public Accounts(String accNo, String accName, LocalDate dateOfOpening, Double balance) {
		super();
		this.accNo = accNo;
		this.accName = accName;
		this.dateOfOpening = dateOfOpening;
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "\nAccount Number = " + accNo + "\nAccount Name = " + accName + "\nDate of Opening = " + dateOfOpening
				+ "\nBalance = " + balance + "\n";

	}

	public String getAccNo() {
		return accNo;
	}

	public String getAccName() {
		return accName;
	}

	public LocalDate getDateOfOpening() {
		return dateOfOpening;
	}

	public Double getBalance() {
		return balance;
	}
}
