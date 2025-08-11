package com.cdac.acts.main;

import java.util.Scanner;

import com.cdac.acts.classes.Numbers;

public class MainNumbers
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		double number = 0;
		Numbers numbers = new Numbers();
		
		System.out.println("Enter 10 numbers :-");
		int index = 0;
		do
		{
			number = scan.nextDouble();
			numbers.addList(number);
			index++;
		}while(index < 10);
		
		System.out.print("Enter number whose index to find: ");
		number = scan.nextDouble();
		numbers.printList(number);
		numbers.sumOfList();
		scan.close();
	}
}
