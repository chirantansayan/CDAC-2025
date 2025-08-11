package com.cdac.acts.pojos;

import java.util.Scanner;

public class MyArray
{
	private int size;
	private int[] array;
	
	public MyArray()
	{
		size = 0;
		array = null;
	}
	public MyArray(int size)
	{
		this.size = size;
		array = new int[size];
	}
	
	public int[] getArray()
	{
		return array;
	}
	public int getSize()
	{
		return size;
	}
	
	public void add(Scanner scan)
	{
		for(int i=0; i<size; i++)
		{
			array[i] = scan.nextInt();
		}
	}
}
