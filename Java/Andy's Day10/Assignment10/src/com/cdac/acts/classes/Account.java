package com.cdac.acts.classes;

import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

import com.cdac.acts.classes.exceptions.MinBalException;
import com.cdac.acts.classes.exceptions.QueueEmptyException;

public class Account
{
	private StringBuilder accountNo = new StringBuilder();
	private static int num = 10;
	private String name;
	private double balance;
	private Queue<Account> linkedList = new LinkedList<>();
	
	public Account()
	{
		name = "NULL";
		balance = 0;
	}
	public Account(String name, double balance)
	{
		accountNo.append("00002485BN98SBI00");
		accountNo.replace(15, 17, "" + num++);
		this.name = name;
		this.balance = balance;
	}
	
	@Override
	public String toString()
	{
		return "\nAccount Number is " + this.accountNo
				+ "\nAccount Name is " + this.name
				+ "\nAccount balance is $" + this.balance + "\n";
	}
	public void addQueue(String name, double balance)
	{
		linkedList.add(new Account(name, balance));
	}
	public void removeQueue()
	{
		if(linkedList.isEmpty())
		{
			throw new QueueEmptyException("Account queue is Empty!");
		}
		else
		{
			linkedList.remove();
		}
	}
	public void printQueue()
	{
		System.out.println("\n" + linkedList);
	}
	public void withdraw(String accNo, Scanner scan)
	{
		double amount;
		Iterator<Account> itr = linkedList.iterator();
		while(itr.hasNext())
		{
			Account acc = itr.next();
			String temp = acc.accountNo.toString();
			if(accNo.equals(temp))
			{
				System.out.print("Enter amount to withdraw: $");
				amount = scan.nextDouble();
				if(acc.balance - amount < 500)
				{
					throw new MinBalException("Cannot withdraw, balance is too Low!");
				}
				else
				{
					acc.balance = acc.balance - amount;
					System.out.println("Withdrawl successfull.");
				}
				break;
			}
		}
	}
}
