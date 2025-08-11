package com.cdac.acts.school;

import java.util.Scanner;
public class Grade
{
	public static void main (String... args)
	{
		int percentage;
		System.out.println("Enter Percentage of Student ");
		Scanner sc = new Scanner(System.in);
		percentage = sc.nextInt();
		if(percentage<30)
		{
			System.out.println("Bhai padh le tera beda gark hai");
		}
		else if(percentage>=30 && percentage< 50)
		{
			System.out.println("Pass masti kar!");
		}
		else if(percentage>50 && percentage<=60)
		{
			System.out.println("Second class padhai kar!");
		}
		else if(percentage>60 && percentage<=75)
		{
			System.out.println("First Class Tu aage jayga!");
		}
		else if(percentage>75 && percentage<=100)
		{
			System.out.println("Distinction Teacher ki kam chat!");
		}
		else
		{
			System.out.println("Tujhse jo pucha utna daal na");
		}
	}
}
		