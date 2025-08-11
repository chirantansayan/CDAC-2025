package com.acts.cdac.interfaces;

import java.util.Scanner;

public class ArrayOperations implements Stack
{
	public void push(int[] arr, int n, Scanner scan)
	{
		for(int i = 0; i<n; i++)
		{
			arr[i] = scan.nextInt();
		}
	}
	public int pop() 
	{
		return 0;
		
	}
	public void peek()
	{
		
	}
	public boolean isFull()
	{
		return false;
		
	}
	public boolean isEmpty()
	{
		return false;
		
	}
	public void addArray()
	{
		
	}

	public static void main(String[] args) 
	{
		
	}

}
