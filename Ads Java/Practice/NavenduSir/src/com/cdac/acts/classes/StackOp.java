package com.cdac.acts.classes;

import com.cdac.acts.interfaces.Stack;

public class StackOp implements Stack
{
	private char[] arr = new char[10];
	private int top = -1;

	@Override
	public void push(char element)
	{
		if(!isFull())
		{
			if (element == '{' || element == '[' || element == '(')
			{
				arr[++top] = element;
			}
		}
		else
		{
			throw new RuntimeException("Error: Stack is Full!");
		}
	}

	@Override
	public void pop(char element)
	{
		if(!isEmpty())
		{
			if(arr[top] == '(')
			{
				if(element == ')')
				{
					top--;
				}
			}
			else if(arr[top] == '[')
			{
				if(element == ']')
				{
					top--;
				}
			}
			else if(arr[top] == '{')
			{
				if(element == '}')
				{
					top--;
				}
			}
		}
		else
		{
			throw new RuntimeException("Error: Stack is Empty!");
		}
	}

	@Override
	public boolean isEmpty()
	{
		if (top == -1)
		{
			return true;
		}
		return false;
	}

	@Override
	public boolean isFull()
	{
		if (top == 9)
		{
			return true;
		}
		return false;
	}
}
