package com.cdac.acts.menu;

import java.util.Scanner;

public class MenuOperations
{
	public static void add(int a, int b)
	{
		int res = a + b;
		System.out.println(a + " + " + b + " = " + res);
	}
	public static void subtract(int a, int b)
	{
		int res = a - b;
		System.out.println(a + " - " + b + " = " + res);
	}
	public static void multiply(int a, int b)
	{
		float res = a * b;
		System.out.println(a + " x " + b + " = " + res);
	}
	public static void divide(int a, int b)
	{
		float res = a / b;
		System.out.println(a + " / " + b + " = " + res);
	}
	
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		String ch = "";
		int choice = 0, num1 = 0, num2 = 0;
		System.out.println("Enter two numbers to operate :-");
		num1 = scan.nextInt();
		num2 = scan.nextInt();
		do
		{
			System.out.println("--------------------------------- Menu ----------------------------------");
			System.out.println("1. Add");
			System.out.println("2. Subtract");
			System.out.println("3. Multiply");
			System.out.println("4. Divide");
			System.out.println("-------------------------------------------------------------------------");
			System.out.print("Enter your choice: ");
			choice = scan.nextInt();
			
			switch(choice)
			{
				case 1:
				{
					add(num1, num2);
					break;
				}
				case 2:
				{
					subtract(num1, num2);
					break;
				}
				case 3:
				{
					multiply(num1, num2);
					break;
				}
				case 4:
				{
					divide(num1, num2);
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