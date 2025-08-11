package com.cdac.acts.array;
import java.util.Scanner;

public class ArrayPrinter 
{
	public static void printArray(int[] arr) 
	{
		System.out.println("Printing Integer Array");
		for(int i = 0;i < arr.length; i++)
		{
			System.out.println(arr[i]);
		}
	}
	public static void printArray(String[] arr) 
	{
		System.out.println("\nPrinting String Array");
		for(int i = 0;i < arr.length; i++)
		{
			System.out.println(arr[i]);
		}
	}
	public static void main(String[] args) 
	{
		Scanner sc = new Scanner(System.in);
		int size;
		System.out.println("Enter the size of the arrays ");
		size = sc.nextInt();
		int[] arr = new int[size];
		String[] str = new String[size];
		System.out.println("Enter the elements of integer array :");
		for(int i = 0; i<size; i++)
		{
			arr[i] = sc.nextInt();
		}
		System.out.println("Enter the elements of string array :");
		for(int i = 0; i<size; i++)
		{
			str[i] = sc.next();
		}
		printArray(arr);
		printArray(str);
		
		sc.close();
	}

}
