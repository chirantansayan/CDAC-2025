package Account;

import java.time.LocalDate;
import java.util.Scanner;

public abstract class Account {
	private int accountNumber;
	private String accountName;
	private Double balance;
	LocalDate dateOfOpening;
	
	public Account() {
		accountNumber = 0;
		accountName = "";
		balance =0.00;
		dateOfOpening = LocalDate.now();	
	}


	public Account(int accountNumber, String accountName, Double balance) {
		super();
		this.accountNumber = accountNumber;
		this.accountName = accountName;
		this.balance = balance;
		this.dateOfOpening = LocalDate.now();	
	}

	public void addAccount()
	{   Scanner sc = new Scanner(System.in);
		System.out.println("Enter account details ");
	    accountNumber=sc.nextInt();
	    sc.nextLine();
	    accountName=sc.nextLine();
	    balance=sc.nextDouble();

 	}
    
	 abstract public double applyInterest();

	
	@Override
	public String toString() {
		return "Account [accountNumber=" + accountNumber + ", accountName=" + accountName + ", balance=" + balance
				+ ", dateOfOpening=" + dateOfOpening + "]";
	}


	public Double getBalance() {
		return balance;
	}


	public void setBalance(Double balance) {
		this.balance = balance;
	}


	
	
	

}
