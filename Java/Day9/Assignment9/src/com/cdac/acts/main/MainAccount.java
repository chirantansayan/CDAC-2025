package com.cdac.acts.main;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Scanner;

import com.cdac.acts.classes.accounts.*;

public class MainAccount
{
	public static void main(String []args) throws ParseException
	{
		Scanner sc = new Scanner(System.in);
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
		String accountName;
		String date;
		Date dateOfOpening;
		double balance,depot,withd,rate;
		char ch;
		int choice;
		
		do
		{
			System.out.print("------------------- Menu -------------------"
							+ "\n1. Savings Account"
							+ "\n2. Current Account"
							+ "\n3. Deposit Account"
							+ "\n--------------------------------------------"
							+ "\nEnter your choice: ");
			choice = sc.nextInt();
			sc.nextLine();
			
			switch(choice)
			{
			case 1:
			{
				System.out.print("\nSavings Account :-" + "\nName: ");
				accountName = sc.nextLine();
				System.out.print("Opening Date: ");
				date = sc.nextLine();
				dateOfOpening = simpleDateFormat.parse(date);
				System.out.print("Balance: $");
				balance = sc.nextDouble();
				System.out.print("Enter Amount to Withdraw: $");
				withd = sc.nextDouble();
				System.out.print("Enter Amount to Deposit: $");
				depot = sc.nextDouble();
				sc.nextLine();
				
				Account savings = new SavingsAccount(accountName, dateOfOpening, balance);
				SavingsAccount save = (SavingsAccount) savings;
				double saveInterest = save.applyInterest();
				System.out.println("\nSavings Account :-" + savings 
									+ "\nInterest = $" + saveInterest
									+ "\nAfter withdrawl balance = $" + save.withdraw(withd)
									+ "\nAfter deposit balance = $" + save.deposit(depot));
				break;
			}
			case 2:
			{
				System.out.print("\nCurrent Account :-" + "\nName: ");
				accountName = sc.nextLine();
				System.out.print("Opening Date: ");
				date = sc.nextLine();
				dateOfOpening = simpleDateFormat.parse(date);
				System.out.print("Balance: $");
				balance = sc.nextDouble();
				System.out.print("Enter Amount to Withdraw: $");
				withd = sc.nextDouble();
				System.out.print("Enter Amount to Deposit: $");
				depot = sc.nextDouble();
				sc.nextLine();
				
				Account current = new CurrentAccount(accountName, dateOfOpening, balance);
				CurrentAccount curr = (CurrentAccount) current;
				double currInterest = curr.applyInterest();
				System.out.println("\nCurrent Account :-" + current 
									+ "\nInterest = $" + currInterest
									+ "\nAfter withdrawl balance = $" + curr.withdraw(withd)
									+ "\nAfter deposit balance = $" + curr.deposit(depot));
				break;
			}
			case 3:
			{
				System.out.print("\nDeposit Account :-" + "\nName: ");
				accountName = sc.nextLine();
				System.out.print("Opening Date: ");
				date = sc.nextLine();
				dateOfOpening = simpleDateFormat.parse(date);
				System.out.print("Balance: $");
				balance = sc.nextDouble();
				System.out.print("Enter Amount to Deposit: $");
				depot = sc.nextDouble();
				System.out.print("Enter Rate for Maturity: $");
				rate = sc.nextDouble();
				sc.nextLine();
				
				Account deposit = new DepositAccount(accountName, dateOfOpening, balance);
				DepositAccount depo = (DepositAccount) deposit;
				double depoInterest = depo.applyInterest();
				System.out.println("\nDeposit Account :-" + deposit 
									+ "\nInterest = $" + depoInterest
									+ "\nAfter deposit balance = $" + depo.deposit(depot)
									+ "\nAfter maturity balance = $" + depo.calculateMaturityAmount(rate));
				break;
			}
			default:
			{
				System.out.println("\nWrong choice entered!");
			}
			}
			
			System.out.print("\nDo you want to Continue(y/n): ");
			ch = sc.next().charAt(0);
		}while(ch != 'n');
		sc.close();
	}
}
