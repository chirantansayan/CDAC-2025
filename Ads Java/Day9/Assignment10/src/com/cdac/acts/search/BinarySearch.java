package com.cdac.acts.search;

public class BinarySearch {
	public boolean search(int[] arr, int element) {
		int low = 0, high = arr.length - 1;
		while (low <= high) {
			int mid = low + (high - low) / 2;

			if (element == arr[mid]) {
				return true;
			}
			if (element < arr[mid]) {
				high = mid - 1;
			} else {
				low = mid + 1;
			}
		}
		return false;
	}
}
