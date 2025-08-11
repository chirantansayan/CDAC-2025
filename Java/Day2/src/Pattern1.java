package com.cdac.acts.patterns;

import java.util.Scanner;

public class Pattern1
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		int row = 0, col = 0;
		System.out.print("Enter number of rows: ");
		row = scan.nextInt();
		System.out.print("Enter number of columns: ");
		col = scan.nextInt();
		
		for(int i=0; i<row; i++)
		{
			for(int j=i; j<col; j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
	}
}