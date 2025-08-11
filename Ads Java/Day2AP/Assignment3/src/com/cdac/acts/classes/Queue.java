package com.cdac.acts.classes;

import com.cdac.acts.interfaces.MyQueue;

public class Queue implements MyQueue
{
	private static final int size = 5;
	private int front;
	private int rear;
	private int[] array = new int[size];
	
	public Queue()
	{
		front = -1;
		rear = -1;
	}
	
	@Override
	public void offer(int number)
	{
		if(rear == size-1)
		{
			throw new RuntimeException("Error: Queue is Full!");
		}
		else
		{
			array[++rear] = number;
		}
	}
	@Override
	public int poll()
	{
		if(!isEmpty())
		{
			return array[++front];
		}
		else
		{
			throw new RuntimeException("Error: Queue is Empty!");
		}
	}
	@Override
	public int peek()
	{
		if(!isEmpty())
		{
			int temp = front + 1;
			return array[temp];
		}
		else
		{
			throw new RuntimeException("Error: Queue is Empty!");
		}
	}
	@Override
	public boolean isEmpty()
	{
		if(front == rear)
		{
			front = -1;
			rear = front;
			return true;
		}
		else
		{
			return false;
		}
	}
}
