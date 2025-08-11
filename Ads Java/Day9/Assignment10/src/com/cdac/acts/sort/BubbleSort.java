package com.cdac.acts.sort;

public class BubbleSort
{
	public void sort(int[] array)
	{
		long start = System.nanoTime();
		
		int elementsToSort = array.length;
		while(elementsToSort > 1)
		{
			int left = 0, swapCount = 0;
			while(left < elementsToSort-1)
			{
				if(array[left + 1] > array[left])
				{
					swapCount++;
					array[left + 1] = array[left + 1] ^ array[left];
					array[left] = array[left + 1] ^ array[left];
					array[left + 1] = array[left + 1] ^ array[left];
				}
				left++;
			}
			if(swapCount == 0)
			{
				break;
			}
			elementsToSort--;
		}
		
		long end = System.nanoTime();
		long time = end - start;
		System.out.println("Execution time = " + time + " ns");
	}
}
