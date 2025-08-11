package com.cdac.acts.factorials;

import java.util.Scanner;
public class Factorial
{
	public static void Fact(int a)
	{
		long fact=1;
		for(int i=1;i<=a;i++)
		{
			fact = fact *i;
		}
		System.out.println("Factorial of "+a+" = "+fact);
	}
	public static long FactRecursion(int a)
	{
		long fact = 1;
		if(a == 0)
			return 1;
		else
			return a*FactRecursion(a-1);
	}
	public static void main(String args[])
	{
		int number=0,choice=0;
		String ch;
		Scanner sc = new Scanner(System.in);
		do
		{
			System.out.println("Enter number to calculate its factorial");
			number = sc.nextInt();
			System.out.println("------------------------Menu-----------------------");
			System.out.println("Enter your choice to calculate factorial:");
			System.out.println("1.Loop 2.Recursion");
			System.out.println("---------------------------------------------------");
			choice = sc.nextInt();
			
			switch(choice)
			{
				case 1:
						Fact(number);
						break;
				case 2:
						System.out.println("Factorial = "+FactRecursion(number));
						break;
				default:
						System.out.println("Sidhe Sidhe jo bola wo daal!");
			}
			System.out.println("Do you want to continue (Y/N)");
			ch = sc.next();
		}while(!ch.equalsIgnoreCase("n"));
	}
}