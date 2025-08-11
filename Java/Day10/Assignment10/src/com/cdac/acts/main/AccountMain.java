package com.cdac.acts.main;

import Account.Account;
import Account.SavingAccount;

public class AccountMain {

	public static void main(String[] args) {
		int choice;
		System.out.println("1. Addaccount \n2. Savings Account \n3. Savings account \n4. deposit account(fd)");
		switch(choice)
		case 1:
			SavingAccount acc = new SavingAccount();
			acc.addAccount();
		    System.out.println(acc.toString());
		    break;
		case 2:
			
          
		default:
			break;
		}
	

	}

}
