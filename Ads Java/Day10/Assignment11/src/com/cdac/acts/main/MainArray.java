package com.cdac.acts.main;

import java.util.Arrays;
import java.util.Scanner;

import com.cdac.acts.pojos.MyArray;
import com.cdac.acts.sorts.MergeSort;

public class MainArray
{
	public static void main(String args[])
	{
		try(Scanner scan = new Scanner(System.in))
		{
			System.out.print("Enter the size of array: ");
			int size = scan.nextInt();
			System.out.println("Enter the array :-");
			MyArray myArray = new MyArray(size);
			myArray.add(scan);
			
			System.out.println("\nArray before Merge sorting = " + Arrays.toString(myArray.getArray()));
			MergeSort mergeSort = new MergeSort();
			
			long start = System.nanoTime();
			mergeSort.sort(myArray.getArray(), 0, myArray.getSize()-1);
			long end = System.nanoTime();
			long time = end - start;
			System.out.println("Merge Sort execution time = " + time + " ns");
			
			System.out.println("Array after Merge sorting = " + Arrays.toString(myArray.getArray()));
		}
	}
}
