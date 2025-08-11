package com.cdac.acts.sorts;

public class MergeSort
{
	public void merge(int[] array, int startPos1, int endPos1, int startPos2, int endPos2)
	{
		int[] mergedArray = new int[endPos2 - startPos1 + 1];
		int i1 = startPos1, i2 = startPos2, r = 0;
		while((i1 <= endPos1) && (i2 <= endPos2))
		{
			if(array[i1] > array[i2])
			{
				mergedArray[r] = array[i1];
				i1++;
			}
			else
			{
				mergedArray[r] = array[i2];
				i2++;
			}
			r++;
		}
		while(i1 <= endPos1)
		{
			mergedArray[r] = array[i1];
			i1++;
			r++;
		}
		while(i2 <= endPos2)
		{
			mergedArray[r] = array[i2];
			i2++;
			r++;
		}
		
		int i = 0;
		while(i < mergedArray.length)
		{
			array[startPos1 + i] = mergedArray[i];
			i++;
		}
	}
	public void sort(int[] array, int startPos, int endPos)
	{
		if((endPos - startPos + 1) <= 1)
		{
			return;
		}
		int middlePos = startPos + (endPos - startPos)/2;
		sort(array, startPos, middlePos);
		sort(array, middlePos + 1, endPos);
		merge(array, startPos, middlePos, middlePos + 1, endPos);
	}
}
