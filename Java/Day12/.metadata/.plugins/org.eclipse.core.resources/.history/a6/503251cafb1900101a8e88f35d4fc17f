package com.cdac.acts.accounts;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Account 
{
	protected String accNo;
	protected String accName;
	protected LocalDate dateOfOpening;
	protected double balance;

	public Account() 
	{
		super();
	}
	public Account(String accNo, String accName, LocalDate dateOfOpening, double balance)
	{
		super();
		this.accNo = accNo;
		this.accName = accName;
		this.dateOfOpening = dateOfOpening;
		this.balance = balance;
	}

	@Override
	public String toString() {
		return "\nAccount Number = " + accNo 
				+ "\nAccount Name = " + accName 
				+ "\nDate of Opening = " + dateOfOpening
				+ "\nBalance = " + balance + "\n";

	}
	
	public static void main(String[] args)
	{
		try (Scanner scanner = new Scanner(System.in))
		{
			List <Account> accountList = new ArrayList<>();

			char ch;
			int choice;
			do
			{
				System.out.print("1. Add account\r\n"
						+ "2. Print all accounts\r\n"
						+ "3. Create unmodifiable from existing list\r\n"
						+ "4. Use Upper bound\r\n"
						+ "5. Use lower bound\r\n"
						+ "7. exit"
						+ "\nEnter your choice: ");
				choice = scanner.nextInt();
				switch(choice)
				{
				case 1:
				{
					System.out.println("\nEnter Details of accounts :");
					String accno = scanner.next();
					String accName = scanner.next();
					String date1 = scanner.next();
					LocalDate date = LocalDate.parse(date1);
					double balance = scanner.nextDouble();
					if(balance > 1000)
					{
						Account acc = new Account(accno,accName,date,balance);
						accountList.add(acc);
					}
					else
					{
						System.out.println("Balance too Low!");
					}
					break;
				}
				case 2:
				{
					System.out.println(accountList);
					break;
				}
				case 3:
				{
					List<Account> unmod = Collections.unmodifiableList(accountList);
					System.out.println(unmod);
				}
				case 4:
				{
					List<? extends Account> listUpperBound = new ArrayList<>();
					System.out.println(listUpperBound);
					break;
				}
				case 5:
				{
					List<? super Account> listLowerBound = new ArrayList<>();
					System.out.println(listLowerBound);
					break;
				}
				case 7:
				{
					System.out.println("Program Terminated.");
					System.exit(0);
				}
				default :
				{
					System.out.println("Wrong choice!");
				}
				}
				
				System.out.print("Do you want to continue(y/n): ");
				ch = scanner.next().charAt(0);
			}while(ch != 'n');
		}
	}	
}
