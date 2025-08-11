package com.cdac.acts.patterns;

import java.util.Scanner;
class Pattern2
{
	public static void main(String... args)
	{
		Scanner scan = new Scanner(System.in);
		int row = 0, col = 0;
		System.out.print("Enter number of rows: ");
		row = scan.nextInt();
		System.out.print("Enter number of columns: ");
		col = scan.nextInt();
		
		for(int i=0; i<row; i++)
		{
			for(int j=0; j<=i; j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}