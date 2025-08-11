package com.cdac.acts.classes;

import com.cdac.acts.interfaces.Stack;

public class ArrayStack implements Stack
{
	private static int pos = -1;
	private static final int size = 5;
	private static int[] arr = new int[size];
	
	@Override
	public void push(int number)
	{
		if(!isFull())
		{
			arr[++pos] = number;
		}
		else
		{
			throw new RuntimeException("Error: Sorry, the stack is FULL!");
		}
	}
	@Override
	public int pop()
	{
		if(!isEmpty())
		{
			return arr[pos--];
		}
		else
		{
			throw new RuntimeException("Error: Sorry, the stack is EMPTY!");
		}
	}
	@Override
	public int peek()
	{
		if(!isEmpty())
		{
			return arr[pos];
		}
		else
		{
			throw new RuntimeException("Error: Sorry, the stack is EMPTY!");
		}
	}
	@Override
	public boolean isFull()
	{
		if(pos == size-1)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
	@Override
	public boolean isEmpty()
	{
		if(pos == -1)
		{
			return true;
		}
		else
		{
			return false;
		}
	}
}
