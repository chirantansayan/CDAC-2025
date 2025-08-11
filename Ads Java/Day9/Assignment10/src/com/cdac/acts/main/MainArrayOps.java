package com.cdac.acts.main;

import java.util.Arrays;
import java.util.Scanner;

import com.cdac.acts.search.BinarySearch;
import com.cdac.acts.search.LinearSearch;
import com.cdac.acts.sort.BubbleSort;
import com.cdac.acts.sort.InsertionSort;
import com.cdac.acts.sort.SelectionSort;

public class MainArrayOps {
	public static void add(int[] array, Scanner scan) {
		for (int i = 0; i < array.length; i++) {
			array[i] = scan.nextInt();
		}
	}

	public static boolean isArraySorted(int[] array) {
		int elementsToSort = array.length;
		while (elementsToSort > 1) {
			int left = 0;
			while (left < elementsToSort - 1) {
				if (array[left + 1] < array[left]) {
					return false;
				}
				left++;
			}
			elementsToSort--;
		}
		return true;
	}

	public static void main(String args[]) {
		try (Scanner scan = new Scanner(System.in)) {
			System.out.print("Enter the size of array: ");
			int size = scan.nextInt();
			int[] array = new int[size];
			System.out.println("Enter the array :-");
			add(array, scan);

			System.out.print("\nEnter the element to find using Linear Search: ");
			int element = scan.nextInt();
			LinearSearch li = new LinearSearch();
			if (li.search(array, element)) {
				System.out.println("Element has been found.");
			} else {
				System.out.println("Element Not Found!");
			}

			SelectionSort sel = new SelectionSort();
			sel.sort(array);

			System.out.print("\nEnter the element to find using Binary Search: ");
			element = scan.nextInt();
			BinarySearch bSearch = new BinarySearch();
			if (bSearch.search(array, element)) {
				System.out.println("Element has been found.");
			} else {
				System.out.println("Element Not Found!");
			}

			System.out.println("\nArray sorted for Binary Search = " + Arrays.toString(array));
			BubbleSort bSort = new BubbleSort();
			bSort.sort(array);
			System.out.println("Array sorted in Descending order using Bubble Sort = " + Arrays.toString(array));

			System.out.println("\nArray before Selection Sort = " + Arrays.toString(array));
			sel.sort(array);
			System.out.println("Array sorted in Ascending order using Selection Sort = " + Arrays.toString(array));

			System.out.println("Is Array sorted? = " + isArraySorted(array));

			System.out.println("\nArray before Insertion Sort = " + Arrays.toString(array));
			InsertionSort iSort = new InsertionSort();
			iSort.sort(array);
			System.out.println("Array sorted in Descending order using Insertion Sort = " + Arrays.toString(array));

			System.out.println("Is Array sorted? = " + isArraySorted(array));
		}
	}
}
