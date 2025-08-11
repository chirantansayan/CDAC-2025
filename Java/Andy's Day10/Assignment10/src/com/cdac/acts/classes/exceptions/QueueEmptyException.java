package com.cdac.acts.classes.exceptions;

@SuppressWarnings("serial")
public class QueueEmptyException extends RuntimeException
{
	public QueueEmptyException(String message)
	{
		super(message);
	}
}
