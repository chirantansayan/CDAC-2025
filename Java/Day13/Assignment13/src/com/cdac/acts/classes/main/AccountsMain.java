package com.cdac.acts.classes.main;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;
import java.util.concurrent.CopyOnWriteArrayList;

import com.cdac.acts.classes.Account;
import com.cdac.acts.classes.comparators.AccDateComparator;
import com.cdac.acts.classes.comparators.AccNoComparator;
import com.cdac.acts.classes.exceptions.CreateAccountNotFoundException;
import com.cdac.acts.classes.exceptions.MinBalException;

public class AccountsMain {
	public static void main(String[] args) {
		List<Account> accountsList = new CopyOnWriteArrayList<>();
		try (Scanner sc = new Scanner(System.in)) {
			char ch;
			int choice;
			do {
				System.out.println("1. Add account\r\n" + "2. Print all accounts\r\n" + "3. Print account by no\r\n"
						+ "4. Transfer funds\r\n" + "5. Remove account by no\r\n" + "6. Apply interest\r\n"
						+ "7. Sort by accNo ascending\r\n"
						+ "8. Sort by Date of opening\r\n");
				System.out.println("Please enter your choice");
				choice = sc.nextInt();
				sc.nextLine();

				switch (choice) {
				case 1: {
					System.out.println("Please enter Account Number");
					String accNo = sc.next();
					System.out.println("Please enter name");
					String accName = sc.next();
					System.out.println("Please enter dob in yyyy-mm-dd format");
					String dob = sc.next();
					LocalDate localDate = LocalDate.parse(dob);
					System.out.println("Please enter balance");
					Double balance = sc.nextDouble();
					accountsList.add(new Account(accNo, accName, localDate, balance));
					break;
				}
				case 2:
				{
					for (Object obj : accountsList)
					{
						System.out.println(obj);
					}
					break;
				}
				case 3:
				{
					System.out.print("Enter account number to display: ");
					String accNo = sc.nextLine();
					try
					{
						int ctr = 0;
						for(int i=0; i<accountsList.size(); i++)
						{
							if(accountsList.get(i).getAccNo().equalsIgnoreCase(accNo))
							{
								ctr = 1;
								System.out.println(accountsList.get(i));
								break;
							}
						}
						if(ctr == 0)
						{
							throw new CreateAccountNotFoundException("Error: Account not Found!");
						}
					}
					catch(CreateAccountNotFoundException e)
					{
						e.printStackTrace();
					}
					break;
				}
				case 4:
				{
					String accNoFrom, accNoTo;
					int ctr1 = -1, ctr2 = -1;
					System.out.print("Enter account no to transfer from: ");
					accNoFrom = sc.nextLine();
					System.out.print("Enter account no to transfer to: ");
					accNoTo = sc.nextLine();
					
					for(int i=0; i<accountsList.size(); i++)
					{
						if(accountsList.get(i).getAccNo().equalsIgnoreCase(accNoFrom))
						{
							ctr1 = i;
						}
						else if(accountsList.get(i).getAccNo().equalsIgnoreCase(accNoTo))
						{
							ctr2 = i;
						}
					}
					
					try
					{
						if(ctr1 != -1 && ctr2 != -1)
						{
							System.out.print("Enter amount to transfer: ");
							double amount = sc.nextDouble();
							double temp1 = accountsList.get(ctr1).getBalance();
							double temp2 = accountsList.get(ctr2).getBalance();
							
							if(accountsList.get(ctr1).getBalance() - amount < 1000)
							{
								throw new MinBalException("Cannot transfer, Balance too Low!");
							}
							else
							{
								accountsList.get(ctr1).setBalance(temp1 - amount);
								accountsList.get(ctr2).setBalance(temp2 + amount);
								System.out.println("Funds transfered successfully.");
							}
						}
						else
						{
							throw new CreateAccountNotFoundException("One or both Accounts Not Found!");
						}
					}
					catch(MinBalException m)
					{
						m.printStackTrace();
					}
					catch(CreateAccountNotFoundException e)
					{
						e.printStackTrace();
					}
					break;
				}
				case 5:
				{
					System.out.print("Enter account number to remove: ");
					String accNo = sc.nextLine();
					for(int i=0; i<accountsList.size(); i++)
					{
						if(accountsList.get(i).getAccNo().equalsIgnoreCase(accNo))
						{
							accountsList.remove(i);
							System.out.println("Account removed.");
							break;
						}
					}
					break;
				}
				case 6:
				{
					double rate,interest=0;
					rate = sc.nextDouble();
					for (int i = 0;i<accountsList.size(); i++)
					{
						interest = (accountsList.get(i).getBalance()) * rate/100;
						System.out.println("Interest on: "+accountsList.get(i).getAccName()+" = " +interest);
					}
					break;
				}
				case 7:
				{
					Collections.sort(accountsList, new AccNoComparator());
					break;
				}
				case 8:
				{
					Collections.sort(accountsList, new AccDateComparator());
					break;
				}
				default :
				{
					System.out.println("Wrong choice!");
				}
				}
				System.out.print("\nDo you want to continue(y/n): ");
				ch = sc.next().charAt(0);
			} while (ch != 'n');
		}
	}
}
