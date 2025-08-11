package com.cdac.acts.sort;

public class SelectionSort
{
	public void sort(int[] array)
	{
		int elementPos = 0;
		while (elementPos < (array.length - 1))
		{
			int smallestElementPos = elementPos, i = elementPos + 1;
			while (i < array.length)
			{
				if (array[i] < array[smallestElementPos])
				{
					smallestElementPos = i;
				}
				i++;
			}
			if (elementPos != smallestElementPos)
			{
				array[elementPos] = array[elementPos] ^ array[smallestElementPos];
				array[smallestElementPos] = array[elementPos] ^ array[smallestElementPos];
				array[elementPos] = array[elementPos] ^ array[smallestElementPos];
			}
			elementPos++;
		}
	}
}
