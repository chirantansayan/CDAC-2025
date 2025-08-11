package com.cdac.acts.list;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class list 
{
	public static void main(String...args)
	{
		Scanner scanner = new Scanner(System.in);
		List <Double> numbers = new ArrayList<>();
		int count = 0;
		System.out.println("Enter numbers: ");
		
		do {
			double numbers1 = scanner.nextDouble();
			numbers.add(numbers1);
			count = count +1;
		}while( count < 10);
		
		double sum = 0;
		for(double num : numbers )
		{
			sum = sum+num;
		}
		System.out.println("Sum of Array List: "+sum);
	
		 Double d=54.00;
		 double p = numbers.indexOf(d);
		 System.out.println("\nElement 54.00 is at index: " + p);
           
		 p= numbers.lastIndexOf(d);
		 System.out.println("\nElement 54.00 last occurance index: " + p);
		 
			scanner.close();
	}
}	