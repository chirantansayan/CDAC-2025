package com.cdac.acts.arrays;

import java.util.Scanner;

public class ArraySort
{
	public static void Sort(int size,int[] arr)
	{
		int temp;
		for(int i=0; i<size; i++)
		{
			for(int j=i+1; j<size; j++)
			{
				if(arr[i] > arr[j])
				{
					temp = arr[i];
					arr[i] = arr[j];
					arr[j] = temp;
				}
			}
		}
	}
	public static void display(int size,int[] arr)
	{
		for(int i=0; i<size; i++)
		{
			System.out.print(arr[i]+" ");
		}
		System.out.println();
	}

	public static void main(String... args)
	{
		Scanner sc = new Scanner(System.in);
		int size;
		System.out.print("Enter size of the array: ");
		size = sc.nextInt();
		
		int arr[] = new int[size];
		System.out.println("Enter the Elements :-");
		for(int i=0; i<size; i++)
		{
			arr[i] = sc.nextInt();
		}
		
		System.out.print("Unsorted Array :  ");
		display(size,arr);
		Sort(size,arr);
		System.out.print("Sorted Array :  ");
		display(size,arr);
		sc.close();
	}
}
		
		