package com.cdac.acts.main;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

import com.cdac.acts.classes.Accounts;
import com.cdac.acts.comparators.AccNameComparator;
import com.cdac.acts.comparators.AccNoComparator;
import com.cdac.acts.comparators.AccBalanceComparator;
import com.cdac.acts.comparators.AccDateComparator;

public class AccountsMain {
	public static void main(String[] args) {
		List<Accounts> accountsList = new ArrayList<>();
		try (Scanner sc = new Scanner(System.in)) {
			char ch;
			int choice;
			do {
				System.out.println("1. Add account\r\n" + "2. Print all accounts\r\n" + "3. Sort by account no desc\r\n"
						+ "4. Sort by accName\r\n" + "5. Sort by Date of opening\r\n" + "6. Sort by balance desc\r\n"
						+ "7. exit");
				System.out.println("Please enter your choice");
				choice = sc.nextInt();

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
					accountsList.add(new Accounts(accNo, accName, localDate, balance));
					break;
				}
				case 2: {
					for (Accounts acc : accountsList) {
						System.out.println(acc);
					}
					break;
				}
				case 3: {
					Collections.sort(accountsList, new AccNoComparator());
					break;
				}
				case 4: {
					Collections.sort(accountsList, new AccNameComparator());
					break;
				}
				case 5:
				{
					//Sort By Date
					Collections.sort(accountsList, new AccDateComparator());
					break;
				}
				case 6:
				{
					//Sort By Balance
					Collections.sort(accountsList, new AccBalanceComparator());
					break;
				}
				case 7:
				{
					System.out.println("Program terminated.");
					System.exit(0);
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
