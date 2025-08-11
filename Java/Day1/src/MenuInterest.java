package com.cdac.acts.interest;
import java.util.Scanner;
public class MenuInterest
	{
			public static void simpleInterest(int p,int r,int t)
			{
				double si =0;
				si = (p*r*t)/100;
				System.out.println("Simple Interest = "+si);
			}
			public static void compoundInterest(int p,int r,int t)
			{
				double ci =0;
				ci = p*(1+(r/t))^t;
				System.out.println("Compound Interest = "+ci);
			}
		public static void main(String args[])
		{
		Scanner scan = new Scanner(System.in);
		String ch = "";
		int choice = 0, principal = 0, rate = 0, time = 0;
		System.out.println("Enter principal, rate and time :-");
		principal = scan.nextInt();
		rate = scan.nextInt();
		time = scan.nextInt();
		do
		{
			System.out.println("--------------------------------- Menu ----------------------------------");
			System.out.println("1. Simple Interest");
			System.out.println("2. Compound Interest");
			System.out.println("-------------------------------------------------------------------------");
			System.out.print("Enter your choice: ");
			choice = scan.nextInt();
			
			switch(choice)
			{
				case 1:
				{
					simpleInterest(principal,rate,time);
					break;
				}
				case 2:
				{
					compoundInterest(principal,rate,time);
					break;
				}
				default:
				{
					System.out.println("Wrong Choice!");
				}
			}
			
			System.out.print("Do you want to continue(y/n): ");
			ch = scan.next();
		}while(!ch.equals("n"));
		}
	}
