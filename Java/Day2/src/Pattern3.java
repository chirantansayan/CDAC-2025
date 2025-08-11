package com.cdac.acts.patterns;

import java.util.Scanner;

public class Pattern3
{
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		int row = 0, col = 0;
		System.out.println("Enter the rows and columns :-");
		row = scan.nextInt();
		col = scan.nextInt();
		
		for(int i=1; i<=row; i++)
		{
			for(int j = col; j>=i;j--)
			    System.out.print("*");
		    for(int j  = 2;j<=i;j++)
				System.out.print(" ");
			for(int j = 2;j<=i;j++)
				System.out.print(" ");
			for(int j = col;j>=i;j--)
				System.out.print("*");
			System.out.println();
		}
			
	}
}

