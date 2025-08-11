package com.cdac.acts.validations;

@SuppressWarnings("serial")
public class BookQuantityExceeded extends RuntimeException
{
	public BookQuantityExceeded(String message)
	{
		super(message);
	}
}
