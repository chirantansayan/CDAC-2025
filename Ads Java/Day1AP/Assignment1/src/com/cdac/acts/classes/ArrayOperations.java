package com.cdac.acts.classes;

import java.util.Scanner;

public class ArrayOperations
{
	public static void addArray(int[] arr, int n, Scanner scan)
	{
		System.out.println("Enter array elements :-");
		for(int i=0; i<n; i++)
		{
			arr[i] = scan.nextInt();
		}
	}
	public static int deleteFromPosition(int[] arr, int n, int pos)
	{
		for(int i=pos-1; i<n-1; i++)
		{
			arr[i] = arr[i+1];
		}
		return n-1;
	}
	public static void displayArray(int[] arr, int n)
	{
		System.out.print("Array is: ");
		for(int i=0; i<n; i++)
		{
			System.out.print(arr[i] + " ");
		}
	}
	
	public static void main(String args[])
	{
		Scanner scan = new Scanner(System.in);
		int[] arr = new int[9];
		int lsize, pos;
		
		System.out.print("Enter the number of elements to enter in the array(<10): ");
		lsize = scan.nextInt();
		addArray(arr, lsize, scan);
		
		System.out.print("Enter position to delete element from: ");
		pos = scan.nextInt();
		lsize = deleteFromPosition(arr, lsize, pos);
		displayArray(arr, lsize);
		scan.close();
	}
}
