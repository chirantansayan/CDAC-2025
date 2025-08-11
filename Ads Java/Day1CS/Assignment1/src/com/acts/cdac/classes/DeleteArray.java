package com.acts.cdac.classes;

import java.util.Arrays;

public class DeleteArray {
	public static int deleteFromPosition(int[] arr, int n, int pos) {
		for (int i = pos; i < n - 1; i++) {
			arr[i] = arr[i + 1];
		}
		return n - 1;
	}

	public static void main(String[] args) {
		int size = 5;
		int arr[] = { 1, 2, 3, 4, 5 };
		System.out.println("Before Deleting: " + Arrays.toString(arr));
		size = deleteFromPosition(arr, 5, 3);
		System.out.println("After Delete: ");
		for (int i = 0; i < size; i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
