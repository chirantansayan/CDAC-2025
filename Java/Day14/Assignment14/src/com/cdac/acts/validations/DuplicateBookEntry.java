package com.cdac.acts.validations;

@SuppressWarnings("serial")
public class DuplicateBookEntry extends RuntimeException
{
	public DuplicateBookEntry(String message)
	{
		super(message);
	}
}
