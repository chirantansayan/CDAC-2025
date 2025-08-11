package com.cdac.acts.sort;

public class InsertionSort {
	public void sort(int[] arr) {
		int sortedSize = 1;
		while (sortedSize < arr.length) {
			int elementToInsert = arr[sortedSize];
			int i = sortedSize - 1;
			while (i >= 0) {
				if (elementToInsert > arr[i])
					arr[i + 1] = arr[i];
				else
					break;
				i = i - 1;
			}
			arr[i + 1] = elementToInsert;
			sortedSize = sortedSize + 1;
		}
	}
}
