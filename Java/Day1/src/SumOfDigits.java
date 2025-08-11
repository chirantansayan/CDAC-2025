package com.cdac.acts.digit;

import java.util.Scanner;

public class SumOfDigits
{
	public static int sumByLoops(int num)
	{
		int sum = 0;
		while(num != 0)
		{
			sum = sum + (num % 10);
			num = num / 10;
		}
		return sum;
	}
	public static int sumByRecursion(int num)
	{
		int sum = 0;
		if(num != 0)
		{
			sum = sum + (num % 10) + sumByRecursion(num / 10);
		}
		return sum;
	}
	
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		
		int number = 0;
		System.out.print("Enter a four digit number: ");
		number = scan.nextInt();
		
		int ctr = 0, temp = number;
		while(temp != 0)
		{
			ctr = ctr + 1;
			temp = temp / 10;
		}
		if(ctr != 4)
		{
			System.out.println("Pedha khake yeda mat bana! Enter 4 DIGIT Num!");
		}
		else
		{
			System.out.println("The sum by Loops = " + sumByLoops(number));
			System.out.println("The sum by Recursion = " + sumByRecursion(number));
		}
	}
}