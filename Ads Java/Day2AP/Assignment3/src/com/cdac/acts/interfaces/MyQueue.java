package com.cdac.acts.interfaces;

public interface MyQueue
{
	void offer(int number);
	int poll();
	int peek();
	boolean isEmpty();
}
